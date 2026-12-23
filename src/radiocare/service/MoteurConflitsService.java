package radiocare.service;

import radiocare.dao.*;
import radiocare.exception.ValidationException;
import radiocare.model.*;
import radiocare.model.enums.Habilitation;
import radiocare.model.enums.StatutRendezVous;
import radiocare.model.enums.TypeConflit;
import radiocare.model.enums.TypeEquipement;


import java.time.LocalTime;
import java.util.Objects;

public class MoteurConflitsService {

    private static final double SEUIL_SOLDE_DEBITEUR = 1000.0;
    private final RendezVousDAO rdvDao;
    private final PatientDAO patientDao;
    private final MedecinRadiologueDAO medecinDao;
    private final ManipulateurRadioDAO manipDao;
    private final SalleRadiologieDAO salleDao;
    private final ExamenMedicalDAO examenDao;
    private final CompteRenduMedicalDAO compteRenduDao;
    private final FactureMedicaleDAO factureDao;
    private final EquipementImagerieDAO equipementDao;
    private final MoteurConflitsService moteurConflitsService;
    private final PatientService patientService;

    public MoteurConflitsService(RendezVousDAO rdvDao, PatientDAO patientDao, MedecinRadiologueDAO medecinDao,
                             ManipulateurRadioDAO manipDao, SalleRadiologieDAO salleDao, ExamenMedicalDAO examenDao,
                             CompteRenduMedicalDAO compteRenduDao, FactureMedicaleDAO factureDao, EquipementImagerieDAO equipementDao, MoteurConflitsService moteurConflitsService, PatientService patientService) {
        this.rdvDao = rdvDao;
        this.patientDao = patientDao;
        this.medecinDao = medecinDao;
        this.manipDao = manipDao;
        this.salleDao = salleDao;
        this.examenDao = examenDao;
        this.compteRenduDao = compteRenduDao;
        this.factureDao = factureDao;
        this.equipementDao = equipementDao;
        this.moteurConflitsService = moteurConflitsService;
        this.patientService = patientService;
    }
    private void conflit(TypeConflit type, String message) {
        throw new ValidationException(type + " : " + message);
    }
    private Habilitation habilitationRequise(TypeEquipement type) {
        if (type == null) return null;
        return switch (type) {
            case IRM -> Habilitation.IRM;
            case SCANNER_CT -> Habilitation.SCANNER;
            case TABLE_RX -> Habilitation.RAYONS_X;
            case ECHOGRAPHE -> null; // no habilitation for echo
        };
    }
    public void verifierConflits(RendezVous rdv) {
        if (rdv == null || rdv.getStatut() == StatutRendezVous.ANNULE) {
            return;
        }

        SalleRadiologie salleRdv = salleDao.findById(rdv.getIdSalle());
        String equipementRdvId = (salleRdv == null) ? null : salleRdv.getEquipementAttribueId();
        EquipementImagerie equipementRdv = equipementDao.findById(equipementRdvId);
        ManipulateurRadio manipulateurRadio = manipDao.findById(rdv.getIdManip());
        LocalTime debutRdv = rdv.getHeureDebut();
        LocalTime finRdv = debutRdv.plusMinutes(rdv.getDureeMinutes());

        for (RendezVous other : rdvDao.findAll()) {

            if (Objects.equals(other.getIdRdv(), rdv.getIdRdv())) {
                continue;
            }

            if (other.getStatut() == StatutRendezVous.ANNULE) {
                continue;
            }

            if (!Objects.equals(other.getDate(), rdv.getDate())
                    || other.getHeureDebut() == null
                    || other.getDureeMinutes() <= 0) {
                continue;
            }

            LocalTime debutOther = other.getHeureDebut();
            LocalTime finOther = debutOther.plusMinutes(other.getDureeMinutes());
            boolean chevauchement = debutRdv.isBefore(finOther) && debutOther.isBefore(finRdv);
            if (!chevauchement) {
                continue;
            }

            if (Objects.equals(other.getIdSalle(), rdv.getIdSalle())) {
                conflit(TypeConflit.DOUBLE_RESERVATION_SALLE_EQUIPEMENT,
                        "salle deja reservee (" + rdv.getIdSalle() + ") sur le creneau "
                                + debutOther + "-" + finOther + " (RDV " + other.getIdRdv() + ").");
            }

            SalleRadiologie salleOther = salleDao.findById(other.getIdSalle());
            String equipementOtherId = (salleOther == null) ? null : salleOther.getEquipementAttribueId();
            if (equipementRdvId != null && Objects.equals(equipementRdvId, equipementOtherId)) {
                conflit(TypeConflit.DOUBLE_RESERVATION_SALLE_EQUIPEMENT,
                        "equipement deja reserve (" + equipementRdvId + ") sur le creneau "
                                + debutOther + "-" + finOther + " (RDV " + other.getIdRdv() + ").");
            }

            if (Objects.equals(other.getIdMedecin(), rdv.getIdMedecin())) {
                conflit(TypeConflit.CHEVAUCHEMENT_AGENDA,
                        "medecin deja affecte (" + rdv.getIdMedecin() + ") sur le creneau "
                                + debutOther + "-" + finOther + " (RDV " + other.getIdRdv() + ").");
            }
            if (Objects.equals(other.getIdManip(), rdv.getIdManip())) {
                conflit(TypeConflit.CHEVAUCHEMENT_AGENDA,
                        "manipulateur deja affecte (" + rdv.getIdManip() + ") sur le creneau "
                                + debutOther + "-" + finOther + " (RDV " + other.getIdRdv() + ").");
            }
        }

        //conflit 3
        if (equipementRdv != null) {
            double dureeHeures = rdv.getDureeMinutes() / 60.0;
            double heuresRestantes = equipementRdv.getHeuresRestantMaintenance();
            if (dureeHeures > heuresRestantes) {
                conflit(TypeConflit.DEPASSEMENT_HEURES_MATERIEL,
                        "duree examen (" + rdv.getDureeMinutes() + " min) depasse les heures restantes avant maintenance de l'equipement "
                                + equipementRdv.getIdEquipement() + " (" + heuresRestantes + " h restantes).");
            }
        }
        //conflict 4
        if (equipementRdv != null) {
            Habilitation requise = habilitationRequise(equipementRdv.getType());
            ManipulateurRadio manip = manipDao.findById(rdv.getIdManip());

            if (requise != null && (manip == null || manip.getHabilitations() == null
                    || !manip.getHabilitations().contains(requise))) {
                conflit(TypeConflit.HABILITATION_INCOMPATIBLE,
                        "manipulateur " + rdv.getIdManip() + " ne possede pas l'habilitation " + requise
                                + " requise pour l'equipement " + equipementRdv.getIdEquipement()
                                + " (" + equipementRdv.getType() + ").");
            }
        }


        // conflit 5
        FichePatient fiche = patientService.createFiche(rdv.getIdPatient());
        double reste = fiche.restePayee();
        if (reste > SEUIL_SOLDE_DEBITEUR) {
            conflit(TypeConflit.BLOCAGE_PATIENT,
                    "solde debiteur trop eleve pour le patient " + rdv.getIdPatient()
                            + " (reste a payer: " + String.format("%.2f DT", reste)
                            + ", seuil: " + String.format("%.2f DT", SEUIL_SOLDE_DEBITEUR) + ").");
        }

        // TODO: plan how to do "contre-indication médicale majeure dans le dossier" when we dont have any field for it

    }
}
