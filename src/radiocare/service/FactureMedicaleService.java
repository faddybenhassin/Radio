package radiocare.service;

import radiocare.dao.FactureMedicaleDAO;
import radiocare.dao.RendezVousDAO;
import radiocare.exception.ValidationException;
import radiocare.model.FactureMedicale;
import radiocare.model.RendezVous;
import radiocare.model.enums.StatutPaiement;

import java.util.List;

public class FactureMedicaleService {

    private final FactureMedicaleDAO dao;
    private final RendezVousDAO rdvDao;
    private final SuiviComptableService suivi;

    public FactureMedicaleService(FactureMedicaleDAO dao, RendezVousDAO rdvDao, SuiviComptableService suivi) {
        this.dao = dao;
        this.rdvDao = rdvDao;
        this.suivi = suivi;
    }

    private void validerEtCalculer(FactureMedicale f) {
        if (f == null) {
            throw new ValidationException("Facture obligatoire.");
        }

        RendezVous rdv = f.getIdRdv() == null ? null : rdvDao.findById(f.getIdRdv());
        if (rdv == null) {
            throw new ValidationException("Rendez-vous introuvable : " + f.getIdRdv());
        }

        if (f.getIdPatient() == null || f.getIdPatient().isBlank()) {
            f.setIdPatient(rdv.getIdPatient());
        } else if (!f.getIdPatient().equals(rdv.getIdPatient())) {
            throw new ValidationException("Le patient " + f.getIdPatient() + " ne correspond pas au patient du RDV ("
                    + rdv.getIdPatient() + ").");
        }

        double ttc = SuiviComptableService.arrondir(f.getMontantHt() * (1 + f.getTauxTva()));
        f.setMontantTtc(ttc);
        f.setPartPatient(SuiviComptableService.arrondir(ttc - f.getPartAssurance()));

        String erreur = f.valider();
        if (erreur != null) {
            throw new ValidationException(erreur);
        }

        // one invoice per RDV
        for (FactureMedicale autre : dao.findAll()) {
            if (f.getIdRdv().equals(autre.getIdRdv()) && !autre.getNumFacture().equals(f.getNumFacture())) {
                throw new ValidationException("Le RDV " + f.getIdRdv() + " a deja la facture " + autre.getNumFacture());
            }
        }
        if (f.getPartAssurance() > ttc) {
            throw new ValidationException("La part assurance (" + f.getPartAssurance()
                    + ") depasse le montant TTC (" + ttc + ").");
        }
    }

    public void ajouter(FactureMedicale f) {
        if (f != null) {
            f.setStatutPaiement(StatutPaiement.EN_ATTENTE); // a new invoice is not paid yet
        }
        validerEtCalculer(f);
        if (dao.existsById(f.getNumFacture())) {
            throw new ValidationException("Facture deja existante : " + f.getNumFacture());
        }
        dao.save(f);
        suivi.synchroniserSoldePatient(f.getIdPatient()); // nouvelle dette
    }

    public void modifier(FactureMedicale f) {
        validerEtCalculer(f);
        FactureMedicale existante = dao.findById(f.getNumFacture());
        if (existante == null) {
            throw new ValidationException("Facture introuvable : " + f.getNumFacture());
        }
        double paye = suivi.montantPaye(f.getNumFacture());
        if (paye > f.getPartPatient() + SuiviComptableService.EPSILON) {
            throw new ValidationException("Modification impossible : paiements ("
                    + String.format("%.2f DT", paye) + ") superieurs a la part patient ("
                    + String.format("%.2f DT", f.getPartPatient()) + ").");
        }

        dao.update(f);
        suivi.synchroniser(f.getNumFacture(), f.getIdPatient());
    }

    public void supprimer(String numFacture) {
        String err = FactureMedicale.validerNumFacture(numFacture);
        if (err != null) {
            throw new ValidationException(err);
        }
        FactureMedicale existante = dao.findById(numFacture);
        if (existante == null) {
            throw new ValidationException("Facture introuvable : " + numFacture);
        }
        if (suivi.aDesPaiements(numFacture)) {
            throw new ValidationException("Suppression impossible : facture liee a un paiement.");
        }
        dao.delete(numFacture);
        suivi.synchroniserSoldePatient(existante.getIdPatient());
    }

    public FactureMedicale trouverParId(String numFacture) {
        String err = FactureMedicale.validerNumFacture(numFacture);
        if (err != null) {
            throw new ValidationException(err);
        }
        return dao.findById(numFacture);
    }

    public List<FactureMedicale> listerTous() {
        return dao.findAll();
    }

    // TODO (F1/F5): bilan financier individuel du patient et repartition tiers payant
}
