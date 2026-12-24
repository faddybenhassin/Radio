package radiocare.service;


import radiocare.dao.ExamenMedicalDAO;
import radiocare.dao.FactureMedicaleDAO;
import radiocare.dao.PatientDAO;
import radiocare.dao.RendezVousDAO;
import radiocare.exception.ValidationException;
import radiocare.model.ExamenMedical;
import radiocare.model.FactureMedicale;
import radiocare.model.FichePatient;
import radiocare.model.LigneHistorique;
import radiocare.model.Patient;
import radiocare.model.RendezVous;
import radiocare.model.enums.StatutRendezVous;

import java.util.ArrayList;
import java.util.List;

public class PatientService {

    private final PatientDAO dao;
    private final RendezVousDAO rdvDao;
    private final ExamenMedicalDAO examenDao;
    private final FactureMedicaleDAO factureDao;

    public PatientService(PatientDAO dao, RendezVousDAO rdvDao, ExamenMedicalDAO examenDao,
                          FactureMedicaleDAO factureDao) {
        this.dao = dao;
        this.rdvDao = rdvDao;
        this.examenDao = examenDao;
        this.factureDao = factureDao;
    }

    private void valider(Patient p) {
        if (p == null) {
            throw new ValidationException("Patient obligatoire.");
        }
        String erreur = p.valider();
        if (erreur != null) {
            throw new ValidationException(erreur);
        }
    }


    public void ajouter(Patient patient){
        valider(patient);
        if(dao.existsById(patient.getCinMatricule())){
            throw new ValidationException("Patient deja existant : " + patient.getCinMatricule());
        }
        dao.save(patient);
    }
    public void modifier(Patient patient) {
        valider(patient);

        Patient existant = dao.findById(patient.getCinMatricule());
        if (existant == null) {
            throw new ValidationException("Patient introuvable : " + patient.getCinMatricule());
        }

        // PatientController might already handle this but we keep it for good measure
        patient.setSoldeCompte(existant.getSoldeCompte());
        patient.setHistoriqueExamensIds(
                existant.getHistoriqueExamensIds() == null
                        ? new ArrayList<>()
                        : new ArrayList<>(existant.getHistoriqueExamensIds())
        );

        dao.update(patient);
    }
    public void supprimer(String cin) {
        if (cin == null || cin.isBlank()) {
            throw new ValidationException("CIN obligatoire");
        }
        Patient patient = dao.findById(cin);
        if (patient == null) {
            throw new ValidationException("Patient introuvable : " + cin);
        }
        if (patient.getSoldeCompte() != 0) {
            throw new ValidationException("Suppression impossible : solde non nul (" + patient.getSoldeCompte() + ")");
        }
        if (patient.getHistoriqueExamensIds() != null && !patient.getHistoriqueExamensIds().isEmpty()) {
            throw new ValidationException("Suppression impossible : patient a un historique d'examens.");
        }
        for (RendezVous r : rdvDao.findAll()) {
            if (cin.equals(r.getIdPatient())) {
                throw new ValidationException("Suppression impossible : patient lie au RDV " + r.getIdRdv());
            }
        }
        for (FactureMedicale f : factureDao.findAll()) {
            if (cin.equals(f.getIdPatient())) {
                throw new ValidationException("Suppression impossible : patient lie a la facture " + f.getNumFacture());
            }
        }
        dao.delete(cin);
    }
    public Patient trouverParCin(String cin) {
        if (cin == null || cin.isBlank()) {
            throw new ValidationException("CIN obligatoire");
        }

        return dao.findById(cin);
    }
    public List<Patient> listerTous(){
        return dao.findAll();
    }

    public FichePatient createFiche(String cin){
        if (cin == null || cin.isBlank()) {
            throw new ValidationException("CIN obligatoire");
        }
        Patient patient = dao.findById(cin);
        if (patient == null) {
            throw new ValidationException("Patient introuvable : " + cin);
        }

        List<LigneHistorique> historique = new ArrayList<>();
        for (RendezVous r : rdvDao.findAll()) {
            if (cin.equals(r.getIdPatient()) && r.getStatut() == StatutRendezVous.REALISE) {
                String idExam = r.getIdExam();
                ExamenMedical ex = idExam == null ? null : examenDao.findById(idExam);
                if (ex != null) {
                    historique.add(new LigneHistorique(r, ex));
                } else {
                    System.err.println("Examen introuvable pour le RDV " + r.getIdRdv());
                }
            }
        }

        double montantTotalActes = 0;
        double montantAssurance = 0;
        double partPatient = 0;

        for (FactureMedicale f : factureDao.findAll()) {
            if (cin.equals(f.getIdPatient())) {
                montantTotalActes += f.getMontantTtc();
                montantAssurance += f.getPartAssurance();
                partPatient += f.getPartPatient();
            }
        }

        double restePayee = SuiviComptableService.arrondir(patient.getSoldeCompte());
        double montantPayee = SuiviComptableService.arrondir(Math.max(0.0, partPatient - restePayee));

        return new FichePatient(patient, historique,
                SuiviComptableService.arrondir(montantTotalActes),
                SuiviComptableService.arrondir(montantAssurance), montantPayee, restePayee);
    }
}
