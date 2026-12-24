package radiocare.service;

import radiocare.dao.FactureMedicaleDAO;
import radiocare.dao.PaiementDAO;
import radiocare.dao.PatientDAO;
import radiocare.model.FactureMedicale;
import radiocare.model.Paiement;
import radiocare.model.Patient;
import radiocare.model.enums.StatutPaiement;

import java.util.HashMap;
import java.util.Map;


public class SuiviComptableService {

    public static final double EPSILON = 0.005;

    private final PaiementDAO paiementDao;
    private final FactureMedicaleDAO factureDao;
    private final PatientDAO patientDao;

    public SuiviComptableService(PaiementDAO paiementDao, FactureMedicaleDAO factureDao, PatientDAO patientDao) {
        this.paiementDao = paiementDao;
        this.factureDao = factureDao;
        this.patientDao = patientDao;
    }

    public static double arrondir(double montant) {
        return Math.round(montant * 100.0) / 100.0;
    }

    private Map<String, Double> totauxPaiementsParFacture() {
        Map<String, Double> totaux = new HashMap<>();
        for (Paiement p : paiementDao.findAll()) {
            String num = p.getNumFacture();
            if (num != null) {
                totaux.put(num, arrondir(totaux.getOrDefault(num, 0.0) + p.getMontantRecu()));
            }
        }
        return totaux;
    }


    public double montantPaye(String numFacture) {
        return numFacture == null ? 0.0 : totauxPaiementsParFacture().getOrDefault(numFacture, 0.0);
    }


    public boolean aDesPaiements(String numFacture) {
        return numFacture != null && totauxPaiementsParFacture().containsKey(numFacture);
    }


    public double resteAPayer(FactureMedicale f) {
        if (f == null) return 0.0;
        return arrondir(Math.max(0.0, f.getPartPatient() - montantPaye(f.getNumFacture())));
    }


    public void synchroniserStatutFacture(String numFacture) {
        if (numFacture == null) return;
        FactureMedicale f = factureDao.findById(numFacture);
        if (f == null) return;

        StatutPaiement actuel = f.getStatutPaiement();
        StatutPaiement nouveau;
        if (resteAPayer(f) <= EPSILON) {
            nouveau = StatutPaiement.REGLEE;
        } else if (actuel == StatutPaiement.RETARD) {
            nouveau = StatutPaiement.RETARD;
        } else {
            nouveau = StatutPaiement.EN_ATTENTE;
        }

        if (nouveau != actuel) {
            f.setStatutPaiement(nouveau);
            factureDao.update(f);
        }
    }


    public void synchroniserSoldePatient(String cin) {
        if (cin == null) return;
        Patient patient = patientDao.findById(cin);
        if (patient == null) return;

        Map<String, Double> payes = totauxPaiementsParFacture();
        double solde = 0.0;
        for (FactureMedicale f : factureDao.findAll()) {
            if (cin.equals(f.getIdPatient())) {
                double totalPaye = payes.getOrDefault(f.getNumFacture(), 0.0);
                double reste = f.getPartPatient() - totalPaye;
                solde += reste <= EPSILON ? 0.0 : reste;
            }
        }

        double nouveauSolde = arrondir(solde);
        if (Double.compare(patient.getSoldeCompte(), nouveauSolde) != 0) {
            patient.setSoldeCompte(nouveauSolde);
            patientDao.update(patient);
        }
    }


    public void synchroniser(String numFacture, String cin) {
        synchroniserStatutFacture(numFacture);
        synchroniserSoldePatient(cin);
    }


    public void resynchroniserTout() {
        for (FactureMedicale f : factureDao.findAll()) {
            synchroniserStatutFacture(f.getNumFacture());
        }
        for (Patient p : patientDao.findAll()) {
            synchroniserSoldePatient(p.getCinMatricule());
        }
    }
}
