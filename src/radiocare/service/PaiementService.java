package radiocare.service;

import radiocare.dao.FactureMedicaleDAO;
import radiocare.dao.PaiementDAO;
import radiocare.exception.ValidationException;
import radiocare.model.Paiement;

import java.util.List;

public class PaiementService {

    private final PaiementDAO dao;
    private final FactureMedicaleDAO factureDao;

    public PaiementService(PaiementDAO dao, FactureMedicaleDAO factureDao) {
        this.dao = dao;
        this.factureDao = factureDao;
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

    public void ajouter(Paiement p) {
        valider(p);
        if (dao.existsById(p.getIdPaiement())) {
            throw new ValidationException("Paiement deja existant : " + p.getIdPaiement());
        }
        // TODO (F5): mettre a jour le statut de la facture (REGLEE si tout est paye) et le solde du patient
        dao.save(p);
    }

    public void modifier(Paiement p) {
        valider(p);
        if (!dao.existsById(p.getIdPaiement())) {
            throw new ValidationException("Paiement introuvable : " + p.getIdPaiement());
        }
        // TODO (F5): recalculer le statut de la facture et le solde du patient
        dao.update(p);
    }

    public void supprimer(String id) {
        String err = Paiement.validerIdPaiement(id);
        if (err != null) {
            throw new ValidationException(err);
        }
        if (!dao.existsById(id)) {
            throw new ValidationException("Paiement introuvable : " + id);
        }
        // TODO (F5): recalculer le statut de la facture et le solde du patient
        dao.delete(id);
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
