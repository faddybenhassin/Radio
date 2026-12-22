package radiocare.service;

import radiocare.dao.CompteRenduMedicalDAO;
import radiocare.dao.RendezVousDAO;
import radiocare.exception.ValidationException;
import radiocare.model.CompteRenduMedical;

import java.util.List;

public class CompteRenduMedicalService {

    private final CompteRenduMedicalDAO dao;
    private final RendezVousDAO rdvDao;

    public CompteRenduMedicalService(CompteRenduMedicalDAO dao, RendezVousDAO rdvDao) {
        this.dao = dao;
        this.rdvDao = rdvDao;
    }

    private void valider(CompteRenduMedical c) {
        if (c == null) {
            throw new ValidationException("Compte rendu obligatoire.");
        }
        c.setRefOrdonnanceTextuelle(CompteRenduMedical.normaliserRefOrdonnanceTextuelle(c.getRefOrdonnanceTextuelle()));
        c.setTranscriptionDiagnosticTextuel(CompteRenduMedical.normaliserTranscriptionDiagnosticTextuel(c.getTranscriptionDiagnosticTextuel()));
        String erreur = c.valider();
        if (erreur != null) {
            throw new ValidationException(erreur);
        }
        if (!rdvDao.existsById(c.getIdRdv())) {
            throw new ValidationException("Rendez-vous introuvable : " + c.getIdRdv());
        }
    }

    public void ajouter(CompteRenduMedical c) {
        valider(c);
        if (dao.existsById(c.getIdCompteRendu())) {
            throw new ValidationException("Compte rendu deja existant : " + c.getIdCompteRendu());
        }
        dao.save(c);
    }

    public void modifier(CompteRenduMedical c) {
        valider(c);
        if (!dao.existsById(c.getIdCompteRendu())) {
            throw new ValidationException("Compte rendu introuvable : " + c.getIdCompteRendu());
        }
        dao.update(c);
    }

    public void supprimer(String id) {
        String err = CompteRenduMedical.validerIdCompteRendu(id);
        if (err != null) {
            throw new ValidationException(err);
        }
        if (!dao.existsById(id)) {
            throw new ValidationException("Compte rendu introuvable : " + id);
        }
        dao.delete(id);
    }

    public CompteRenduMedical trouverParId(String id) {
        String err = CompteRenduMedical.validerIdCompteRendu(id);
        if (err != null) {
            throw new ValidationException(err);
        }
        return dao.findById(id);
    }

    public List<CompteRenduMedical> listerTous() {
        return dao.findAll();
    }
}
