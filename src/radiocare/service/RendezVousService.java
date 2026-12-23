package radiocare.service;

import radiocare.dao.*;
import radiocare.exception.ValidationException;
import radiocare.model.*;
import radiocare.model.enums.StatutEquipement;
import radiocare.model.enums.StatutRendezVous;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;

public class RendezVousService {

    private static final DateTimeFormatter FORMAT_HEURE = DateTimeFormatter.ofPattern("HH:mm");
    private final RendezVousDAO dao;
    private final PatientDAO patientDao;
    private final MedecinRadiologueDAO medecinDao;
    private final ManipulateurRadioDAO manipDao;
    private final SalleRadiologieDAO salleDao;
    private final ExamenMedicalDAO examenDao;
    private final CompteRenduMedicalDAO compteRenduDao;
    private final FactureMedicaleDAO factureDao;
    private final EquipementImagerieDAO equipementDao;
    private final MoteurConflitsService moteurConflitsService;

    public RendezVousService(RendezVousDAO dao, PatientDAO patientDao, MedecinRadiologueDAO medecinDao,
                             ManipulateurRadioDAO manipDao, SalleRadiologieDAO salleDao, ExamenMedicalDAO examenDao,
                             CompteRenduMedicalDAO compteRenduDao, FactureMedicaleDAO factureDao, EquipementImagerieDAO equipementDao, MoteurConflitsService moteurConflitsService) {
        this.dao = dao;
        this.patientDao = patientDao;
        this.medecinDao = medecinDao;
        this.manipDao = manipDao;
        this.salleDao = salleDao;
        this.examenDao = examenDao;
        this.compteRenduDao = compteRenduDao;
        this.factureDao = factureDao;
        this.equipementDao = equipementDao;
        this.moteurConflitsService = moteurConflitsService;
    }

    private void valider(RendezVous r) {
        if (r == null) {
            throw new ValidationException("Rendez-vous obligatoire.");
        }
        String erreur = r.valider();
        if (erreur != null) {
            throw new ValidationException(erreur);
        }
        if (!patientDao.existsById(r.getIdPatient())) {
            throw new ValidationException("Patient introuvable : " + r.getIdPatient());
        }
        if (!medecinDao.existsById(r.getIdMedecin())) {
            throw new ValidationException("Medecin introuvable : " + r.getIdMedecin());
        }
        if (!manipDao.existsById(r.getIdManip())) {
            throw new ValidationException("Manipulateur introuvable : " + r.getIdManip());
        }
        if (!salleDao.existsById(r.getIdSalle())) {
            throw new ValidationException("Salle introuvable : " + r.getIdSalle());
        }
        ExamenMedical examen = examenDao.findById(r.getIdExam());
        if (examen == null) {
            throw new ValidationException("Examen introuvable : " + r.getIdExam());
        }
        // 0 means "use the examen's estimated duration"
        if (r.getDureeMinutes() == 0) {
            r.setDureeMinutes(examen.getDureeEstimeeMinutes());
        }
    }

    public void ajouter(RendezVous r) {
        if (r != null) {
            r.setStatut(StatutRendezVous.PLANIFIE); // every new RDV starts as planned
        }
        valider(r);
        if (dao.existsById(r.getIdRdv())) {
            throw new ValidationException("Rendez-vous deja existant : " + r.getIdRdv());
        }
        moteurConflitsService.verifierConflits(r);
        dao.save(r);
    }

    public void modifier(RendezVous r) {
        valider(r);
        if (!dao.existsById(r.getIdRdv())) {
            throw new ValidationException("Rendez-vous introuvable : " + r.getIdRdv());
        }
        moteurConflitsService.verifierConflits(r);
        // if rdv goes from not REALISE to REALISE we change the equipments data
        StatutRendezVous oldStatus = dao.findById(r.getIdRdv()).getStatut();
        StatutRendezVous newStatus = r.getStatut();
        boolean passeARealise =
                oldStatus != StatutRendezVous.REALISE
                        && newStatus == StatutRendezVous.REALISE;

        if(passeARealise){
            SalleRadiologie salle = salleDao.findById(r.getIdSalle());
            if(salle != null && salle.getEquipementAttribueId() != null){
                EquipementImagerie equipement =  equipementDao.findById(salle.getEquipementAttribueId());
                if(equipement != null){
                    double heures = r.getDureeMinutes() / 60.0;
                    equipement.setHeuresCumules(equipement.getHeuresCumules() + heures);
                    equipement.setHeuresRestantMaintenance(Math.max(0, equipement.getHeuresRestantMaintenance() - heures));

                    if(equipement.getHeuresRestantMaintenance() == 0){
                        equipement.setStatut(StatutEquipement.EN_MAINTENANCE);
                    }
                    equipementDao.update(equipement);
                }
            }
        }
        dao.update(r);
    }

    public void supprimer(String id) {
        String err = RendezVous.validerIdRdv(id);
        if (err != null) {
            throw new ValidationException(err);
        }
        if (!dao.existsById(id)) {
            throw new ValidationException("Rendez-vous introuvable : " + id);
        }
        for (CompteRenduMedical c : compteRenduDao.findAll()) {
            if (id.equals(c.getIdRdv())) {
                throw new ValidationException("Suppression impossible : RDV lie au compte rendu " + c.getIdCompteRendu());
            }
        }
        for (FactureMedicale f : factureDao.findAll()) {
            if (id.equals(f.getIdRdv())) {
                throw new ValidationException("Suppression impossible : RDV lie a la facture " + f.getNumFacture());
            }
        }
        dao.delete(id);
    }

    public RendezVous trouverParId(String id) {
        String err = RendezVous.validerIdRdv(id);
        if (err != null) {
            throw new ValidationException(err);
        }
        return dao.findById(id);
    }

    public List<RendezVous> listerTous() {
        return dao.findAll();
    }

    public List<LignePlanning> listerPlanningHebdomadaire(LocalDate dateReference) {
        LocalDate reference = (dateReference == null) ? LocalDate.now() : dateReference;
        LocalDate debutSemaine = reference.minusDays(reference.getDayOfWeek().getValue() - 1);
        LocalDate finSemaine = debutSemaine.plusDays(6);

        List<RendezVous> rdvsSemaine = dao.findAll().stream()
                .filter(rdv -> rdv.getDate() != null
                        && !rdv.getDate().isBefore(debutSemaine)
                        && !rdv.getDate().isAfter(finSemaine)
                        && rdv.getStatut() != StatutRendezVous.ANNULE)
                .sorted(Comparator.comparing(RendezVous::getDate)
                        .thenComparing(RendezVous::getHeureDebut))
                .toList();

        List<LignePlanning> lignesPlanning = new ArrayList<>();
        for (RendezVous rdv : rdvsSemaine) {
            LocalTime debut = rdv.getHeureDebut();
            LocalTime fin = debut.plusMinutes(rdv.getDureeMinutes());
            String creneau = debut.format(FORMAT_HEURE) + "-" + fin.format(FORMAT_HEURE);

            Patient patient = patientDao.findById(rdv.getIdPatient());
            String nomPatient = patient.getPrenom() + " " + patient.getNom();

            ExamenMedical examen = examenDao.findById(rdv.getIdExam());
            String libelleExamen = examen.getLibelle().getLabel();

            SalleRadiologie salle = salleDao.findById(rdv.getIdSalle());
            String nomSalle = salle.getNom();

            EquipementImagerie equipement = salle.getEquipementAttribueId() != null
                    ? equipementDao.findById(salle.getEquipementAttribueId()) : null;
            String libelleEquipement = (equipement != null)
                    ? equipement.getType() + " " + equipement.getMarque() : "aucun";

            MedecinRadiologue medecin = medecinDao.findById(rdv.getIdMedecin());
            String nomMedecin = medecin.getPrenom() + " " + medecin.getNom();

            ManipulateurRadio manip = manipDao.findById(rdv.getIdManip());
            String nomManipulateur = manip.getPrenom() + " " + manip.getNom();

            lignesPlanning.add(new LignePlanning(
                    creneau, nomPatient, libelleExamen, nomSalle,
                    libelleEquipement, nomMedecin, nomManipulateur));
        }
        return lignesPlanning;
    }
}
