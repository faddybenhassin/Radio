package radiocare.service;

import radiocare.dao.FactureMedicaleDAO;
import radiocare.dao.PaiementDAO;
import radiocare.exception.ValidationException;
import radiocare.model.FactureMedicale;
import radiocare.model.Paiement;

import java.util.List;

public class PaiementService {

    private final PaiementDAO dao;
    private final FactureMedicaleDAO factureDao;
    private final SuiviComptableService suivi;

    public PaiementService(PaiementDAO dao, FactureMedicaleDAO factureDao, SuiviComptableService suivi) {
        this.dao = dao;
        this.factureDao = factureDao;
        this.suivi = suivi;
    }

    private void valider(Paiement p) {
        if (p == null) {
            throw new ValidationException("Paiement obligatoire.");
        }
        p.setReferenceTextuellePreuve(Paiement.normaliserReferenceTextuellePreuve(p.getReferenceTextuellePreuve()));
        String erreur = p.valider();
        if (erreur != null) {
            throw new ValidationException(erreur);
        }
        if (!factureDao.existsById(p.getNumFacture())) {
            throw new ValidationException("Facture introuvable : " + p.getNumFacture());
        }
    }

    private void verifierPlafond(Paiement p, String idPaiementAExclure) {
        FactureMedicale f = factureDao.findById(p.getNumFacture());
        double dejaPaye = suivi.montantPaye(p.getNumFacture());
        if (idPaiementAExclure != null) {
            Paiement exclu = dao.findById(idPaiementAExclure);
            if (exclu != null && p.getNumFacture().equals(exclu.getNumFacture())) {
                dejaPaye -= exclu.getMontantRecu();
            }
        }
        double reste = SuiviComptableService.arrondir(f.getPartPatient() - dejaPaye);
        if (p.getMontantRecu() > reste + SuiviComptableService.EPSILON) {
            throw new ValidationException("Montant recu (" + String.format("%.2f DT", p.getMontantRecu())
                    + ") depasse le reste a payer de la facture " + p.getNumFacture()
                    + " (" + String.format("%.2f DT", Math.max(0.0, reste)) + ").");
        }
    }

    public void ajouter(Paiement p) {
        valider(p);
        if (dao.existsById(p.getIdPaiement())) {
            throw new ValidationException("Paiement deja existant : " + p.getIdPaiement());
        }
        verifierPlafond(p, null);
        String cin = factureDao.findById(p.getNumFacture()).getIdPatient();

        dao.save(p);
        suivi.synchroniser(p.getNumFacture(), cin);
    }

    public void modifier(Paiement p) {
        valider(p);
        Paiement original = dao.findById(p.getIdPaiement());
        if (original == null) {
            throw new ValidationException("Paiement introuvable : " + p.getIdPaiement());
        }
        verifierPlafond(p, p.getIdPaiement());

        String ancienNumFacture = original.getNumFacture();
        FactureMedicale ancienneFacture = factureDao.findById(ancienNumFacture);
        String ancienCin = ancienneFacture == null ? null : ancienneFacture.getIdPatient();
        String cin = factureDao.findById(p.getNumFacture()).getIdPatient();

        dao.update(p);
        suivi.synchroniser(p.getNumFacture(), cin);
        if (!p.getNumFacture().equals(ancienNumFacture)) {
            suivi.synchroniser(ancienNumFacture, ancienCin);
        }
    }

    public void supprimer(String id) {
        String err = Paiement.validerIdPaiement(id);
        if (err != null) {
            throw new ValidationException(err);
        }
        Paiement original = dao.findById(id);
        if (original == null) {
            throw new ValidationException("Paiement introuvable : " + id);
        }
        String numFacture = original.getNumFacture();
        FactureMedicale f = factureDao.findById(numFacture);
        String cin = f == null ? null : f.getIdPatient();

        dao.delete(id);
        suivi.synchroniser(numFacture, cin);
    }

    public Paiement trouverParId(String id) {
        String err = Paiement.validerIdPaiement(id);
        if (err != null) {
            throw new ValidationException(err);
        }
        return dao.findById(id);
    }

    public List<Paiement> listerTous() {
        return dao.findAll();
    }
}
