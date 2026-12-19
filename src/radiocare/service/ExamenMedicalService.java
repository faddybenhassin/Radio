package radiocare.service;

import radiocare.dao.ExamenMedicalDAO;
import radiocare.dao.RendezVousDAO;
import radiocare.exception.ValidationException;
import radiocare.model.ExamenMedical;
import radiocare.model.RendezVous;

import java.util.List;

public class ExamenMedicalService {

    private final ExamenMedicalDAO dao;
    private final RendezVousDAO rdvDao;

    public ExamenMedicalService(ExamenMedicalDAO dao, RendezVousDAO rdvDao) {
        this.dao = dao;
        this.rdvDao = rdvDao;
    }

    private void valider(ExamenMedical e) {
        if (e == null) {
            throw new ValidationException("Examen obligatoire.");
        }
        String erreur = e.valider();
        if (erreur != null) {
            throw new ValidationException(erreur);
        }
        // one code acte = one examen
        for (ExamenMedical autre : dao.findAll()) {
            if (autre.getCodeActe().equalsIgnoreCase(e.getCodeActe()) && !autre.getIdExamen().equals(e.getIdExamen())) {
                throw new ValidationException("Code acte deja utilise par l'examen " + autre.getIdExamen());
            }
        }
    }

    public void ajouter(ExamenMedical e) {
        valider(e);
        if (dao.existsById(e.getIdExamen())) {
            throw new ValidationException("Examen deja existant : " + e.getIdExamen());
        }
        dao.save(e);
    }

    public void modifier(ExamenMedical e) {
        valider(e);
        if (!dao.existsById(e.getIdExamen())) {
            throw new ValidationException("Examen introuvable : " + e.getIdExamen());
        }
        dao.update(e);
    }

    public void supprimer(String id) {
        String err = ExamenMedical.validerIdExamen(id);
        if (err != null) {
            throw new ValidationException(err);
        }
        if (!dao.existsById(id)) {
            throw new ValidationException("Examen introuvable : " + id);
        }
        for (RendezVous r : rdvDao.findAll()) {
            if (id.equals(r.getIdExam())) {
                throw new ValidationException("Suppression impossible : examen utilise par le RDV " + r.getIdRdv());
            }
        }
        dao.delete(id);
    }

    public ExamenMedical trouverParId(String id) {
        String err = ExamenMedical.validerIdExamen(id);
        if (err != null) {
            throw new ValidationException(err);
        }
        return dao.findById(id);
    }

    public List<ExamenMedical> listerTous() {
        return dao.findAll();
    }
}
