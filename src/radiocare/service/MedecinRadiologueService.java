package radiocare.service;

import radiocare.dao.MedecinRadiologueDAO;
import radiocare.dao.RendezVousDAO;
import radiocare.exception.ValidationException;
import radiocare.model.Creneau;
import radiocare.model.MedecinRadiologue;
import radiocare.model.RendezVous;

import java.util.ArrayList;
import java.util.List;

public class MedecinRadiologueService {

    private final MedecinRadiologueDAO dao;
    private final RendezVousDAO rdvDao;

    public MedecinRadiologueService(MedecinRadiologueDAO dao, RendezVousDAO rdvDao) {
        this.dao = dao;
        this.rdvDao = rdvDao;
    }

    private void valider(MedecinRadiologue m) {
        if (m == null) {
            throw new ValidationException("Medecin obligatoire.");
        }
        if (m.getDispoPlanning() == null) {
            m.setDispoPlanning(new ArrayList<>());
        }
        String erreur = m.valider();
        if (erreur != null) {
            throw new ValidationException(erreur);
        }
    }

    // a CIN belongs to one medecin only
    private void verifierCinUnique(MedecinRadiologue m) {
        for (MedecinRadiologue autre : dao.findAll()) {
            if (autre.getCin().equals(m.getCin()) && !autre.getIdMedecin().equals(m.getIdMedecin())) {
                throw new ValidationException("CIN deja utilise par le medecin " + autre.getIdMedecin());
            }
        }
    }

    public void ajouter(MedecinRadiologue m) {
        valider(m);
        if (dao.existsById(m.getIdMedecin())) {
            throw new ValidationException("Medecin deja existant : " + m.getIdMedecin());
        }
        verifierCinUnique(m);
        dao.save(m);
    }

    public void modifier(MedecinRadiologue m) {
        valider(m);
        if (!dao.existsById(m.getIdMedecin())) {
            throw new ValidationException("Medecin introuvable : " + m.getIdMedecin());
        }
        verifierCinUnique(m);
        dao.update(m);
    }

    public void supprimer(String id) {
        if (id == null || id.isBlank()) {
            throw new ValidationException("ID medecin obligatoire.");
        }
        if (!dao.existsById(id)) {
            throw new ValidationException("Medecin introuvable : " + id);
        }
        for (RendezVous r : rdvDao.findAll()) {
            if (id.equals(r.getIdMedecin())) {
                throw new ValidationException("Suppression impossible : medecin utilise par le RDV " + r.getIdRdv());
            }
        }
        dao.delete(id);
    }

    public MedecinRadiologue trouverParId(String id) {
        if (id == null || id.isBlank()) {
            throw new ValidationException("ID medecin obligatoire.");
        }
        return dao.findById(id);
    }

    public List<MedecinRadiologue> listerTous() {
        return dao.findAll();
    }

    public void ajouterCreneau(String idMedecin, Creneau c) {
        MedecinRadiologue m = trouverParId(idMedecin);
        if (m == null) {
            throw new ValidationException("Medecin introuvable : " + idMedecin);
        }
        MedecinRadiologue copie = new MedecinRadiologue(m);
        if (copie.getDispoPlanning() == null) {
            copie.setDispoPlanning(new ArrayList<>());
        }
        copie.getDispoPlanning().add(c);
        modifier(copie);
    }

    public void supprimerCreneau(String idMedecin, int index) {
        MedecinRadiologue m = trouverParId(idMedecin);
        if (m == null) {
            throw new ValidationException("Medecin introuvable : " + idMedecin);
        }
        MedecinRadiologue copie = new MedecinRadiologue(m);
        List<Creneau> planning = copie.getDispoPlanning();
        if (planning == null || planning.isEmpty()) {
            throw new ValidationException("Aucun creneau a supprimer.");
        }
        if (index < 0 || index >= planning.size()) {
            throw new ValidationException("Creneau introuvable.");
        }
        planning.remove(index);
        modifier(copie);
    }

    // TODO (F3): calcul des honoraires mensuels (pourcentage sur les actes realises)
}
