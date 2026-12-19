package radiocare.service;

import radiocare.dao.EquipementImagerieDAO;
import radiocare.dao.RendezVousDAO;
import radiocare.dao.SalleRadiologieDAO;
import radiocare.exception.ValidationException;
import radiocare.model.EquipementImagerie;
import radiocare.model.RendezVous;
import radiocare.model.SalleRadiologie;

import java.util.List;

public class SalleRadiologieService {

    private final SalleRadiologieDAO dao;
    private final EquipementImagerieDAO equipementDao;
    private final RendezVousDAO rdvDao;

    public SalleRadiologieService(SalleRadiologieDAO dao, EquipementImagerieDAO equipementDao, RendezVousDAO rdvDao) {
        this.dao = dao;
        this.equipementDao = equipementDao;
        this.rdvDao = rdvDao;
    }

    private void valider(SalleRadiologie s) {
        if (s == null) {
            throw new ValidationException("Salle obligatoire.");
        }
        // a room may have no equipment yet: blank means "aucun"
        if (s.getEquipementAttribueId() != null && s.getEquipementAttribueId().isBlank()) {
            s.setEquipementAttribueId(null);
        }
        String erreur = s.valider();
        if (erreur != null) {
            throw new ValidationException(erreur);
        }

        String idEquipement = s.getEquipementAttribueId();
        if (idEquipement != null) {
            EquipementImagerie equipement = equipementDao.findById(idEquipement);
            if (equipement == null) {
                throw new ValidationException("Equipement introuvable : " + idEquipement);
            }
            if (equipement.getType() != s.getTypeSalle()) {
                throw new ValidationException("Equipement " + idEquipement + " (" + equipement.getType()
                        + ") incompatible avec une salle de type " + s.getTypeSalle());
            }
            for (SalleRadiologie autre : dao.findAll()) {
                if (idEquipement.equals(autre.getEquipementAttribueId()) && !autre.getIdSalle().equals(s.getIdSalle())) {
                    throw new ValidationException("Equipement " + idEquipement + " deja attribue a la salle " + autre.getIdSalle());
                }
            }
        }
    }

    public void ajouter(SalleRadiologie s) {
        valider(s);
        if (dao.existsById(s.getIdSalle())) {
            throw new ValidationException("Salle deja existante : " + s.getIdSalle());
        }
        dao.save(s);
    }

    public void modifier(SalleRadiologie s) {
        valider(s);
        if (!dao.existsById(s.getIdSalle())) {
            throw new ValidationException("Salle introuvable : " + s.getIdSalle());
        }
        dao.update(s);
    }

    public void supprimer(String id) {
        String err = SalleRadiologie.validerIdSalle(id);
        if (err != null) {
            throw new ValidationException(err);
        }
        if (!dao.existsById(id)) {
            throw new ValidationException("Salle introuvable : " + id);
        }
        for (RendezVous r : rdvDao.findAll()) {
            if (id.equals(r.getIdSalle())) {
                throw new ValidationException("Suppression impossible : salle utilisee par le RDV " + r.getIdRdv());
            }
        }
        dao.delete(id);
    }

    public SalleRadiologie trouverParId(String id) {
        String err = SalleRadiologie.validerIdSalle(id);
        if (err != null) {
            throw new ValidationException(err);
        }
        return dao.findById(id);
    }

    public List<SalleRadiologie> listerTous() {
        return dao.findAll();
    }
}
