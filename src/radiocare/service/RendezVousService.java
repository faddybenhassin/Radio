package radiocare.service;

import radiocare.dao.*;
import radiocare.exception.ValidationException;
import radiocare.model.*;
import radiocare.model.enums.StatutEquipement;
import radiocare.model.enums.StatutRendezVous;

import java.util.List;

public class RendezVousService {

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
        moteurConflitsService.verifierConflits(r);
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
}
