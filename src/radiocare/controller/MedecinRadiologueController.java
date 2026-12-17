package radiocare.controller;

import radiocare.exception.PersistenceException;
import radiocare.exception.ValidationException;
import radiocare.model.Creneau;
import radiocare.model.MedecinRadiologue;
import radiocare.service.MedecinRadiologueService;
import radiocare.view.MedecinRadiologue.*;
import radiocare.view.MenuView;

import java.util.ArrayList;
import java.util.List;

public class MedecinRadiologueController implements Controllable {

    private static final String TITRE = "==== MEDECIN RADIOLOGUE ====";
    private static final List<String> MENU = List.of(
            "Ajouter", "Modifier", "Supprimer", "Rechercher", "Lister", "Gerer disponibilites");

    private final MedecinRadiologueService service;
    private final MenuView view;
    private final AjouterMedecinRadiologueView ajouterMedecinView;
    private final ModifierMedecinRadiologueView modifierMedecinView;
    private final SupprimerMedecinRadiologueView supprimerMedecinView;
    private final RechercherMedecinRadiologueView rechercherMedecinView;
    private final ListerMedecinsRadiologueView listerMedecinsView;
    private final GererPlanningMedecinRadiologueView gererPlanningView;

    public MedecinRadiologueController(MedecinRadiologueService service, MenuView view,
                                       AjouterMedecinRadiologueView ajouterMedecinView,
                                       ModifierMedecinRadiologueView modifierMedecinView,
                                       SupprimerMedecinRadiologueView supprimerMedecinView,
                                       RechercherMedecinRadiologueView rechercherMedecinView,
                                       ListerMedecinsRadiologueView listerMedecinsView,
                                       GererPlanningMedecinRadiologueView gererPlanningView) {
        this.service = service;
        this.view = view;
        this.ajouterMedecinView = ajouterMedecinView;
        this.modifierMedecinView = modifierMedecinView;
        this.supprimerMedecinView = supprimerMedecinView;
        this.rechercherMedecinView = rechercherMedecinView;
        this.listerMedecinsView = listerMedecinsView;
        this.gererPlanningView = gererPlanningView;
    }

    @Override
    public String getLibelle() {
        return "Medecins radiologues";
    }

    @Override
    public void demarrer() {
        view.afficherMenu(TITRE, MENU, "Retour");
        int choix = view.lireChoix();
        switch (choix) {
            case 0:
                break;
            case 1:
                view.afficherTitre(MENU.getFirst());
                MedecinRadiologue m = ajouterMedecinView.lireMedecin();
                try {
                    ajouter(m);
                    view.afficherMessageSucces("Medecin ajoute avec succes : " + m);
                } catch (ValidationException | PersistenceException e) {
                    view.afficherMessageEchec(e.getMessage());
                }
                break;
            case 2:
                view.afficherTitre(MENU.get(choix - 1));
                try {
                    String id = modifierMedecinView.lireId();
                    MedecinRadiologue original = trouverParId(id);
                    if (original == null) {
                        view.afficherMessageEchec("medecin introuvable d'id " + id);
                        break;
                    }
                    MedecinRadiologue modifie = modifierMedecinView.modifierMedecin(original);
                    if (original.estIdentique(modifie)) {
                        view.afficherMessageInfo("Aucune modification effectuee.");
                        break;
                    }
                    modifier(modifie);
                    view.afficherMessageSucces("Medecin modifie avec succes");
                } catch (ValidationException | PersistenceException e) {
                    view.afficherMessageEchec(e.getMessage());
                }
                break;
            case 3:
                view.afficherTitre(MENU.get(choix - 1));
                try {
                    String id = supprimerMedecinView.lireId();
                    if (!supprimerMedecinView.confirmerSuppression(id)) {
                        view.afficherMessageEchec("Suppression annulee.");
                        break;
                    }
                    supprimer(id);
                    view.afficherMessageSucces("Medecin supprime avec succes : " + id);
                } catch (ValidationException | PersistenceException e) {
                    view.afficherMessageEchec(e.getMessage());
                }
                break;
            case 4:
                view.afficherTitre(MENU.get(choix - 1));
                try {
                    String id = rechercherMedecinView.lireId();
                    MedecinRadiologue trouve = trouverParId(id);
                    if (trouve == null) {
                        view.afficherMessageEchec("medecin introuvable d'id " + id);
                        break;
                    }
                    rechercherMedecinView.afficherMedecin(trouve);
                } catch (ValidationException | PersistenceException e) {
                    view.afficherMessageEchec(e.getMessage());
                }
                break;
            case 5:
                view.afficherTitre(MENU.get(choix - 1));
                try {
                    List<MedecinRadiologue> medecins = listerTous();
                    if (medecins.isEmpty()) {
                        view.afficherMessageEchec("aucun medecin a afficher");
                    } else {
                        listerMedecinsView.afficherMedecins(medecins);
                    }
                } catch (ValidationException | PersistenceException e) {
                    view.afficherMessageEchec(e.getMessage());
                }
                break;
            case 6:
                view.afficherTitre(MENU.get(choix - 1));
                gererPlanning();
                break;
            default:
                view.afficherMessageEchec("Choix invalid");
                break;
        }
    }

    private void gererPlanning() {
        try {
            String id = gererPlanningView.lireId();
            MedecinRadiologue original = trouverParId(id);
            if (original == null) {
                view.afficherMessageEchec("medecin introuvable d'id " + id);
                return;
            }

            MedecinRadiologue m = new MedecinRadiologue(original);
            if (m.getDispoPlanning() == null) {
                m.setDispoPlanning(new ArrayList<>());
            }

            boolean retour = false;
            while (!retour) {
                gererPlanningView.afficherPlanning(m);
                int choix = gererPlanningView.lireChoixSousMenu();
                switch (choix) {
                    case 0:
                        retour = true;
                        break;
                    case 1:
                        try {
                            Creneau c = gererPlanningView.lireCreneau();
                            m.getDispoPlanning().add(c);
                            modifier(m);
                            view.afficherMessageSucces("Creneau ajoute.");
                        } catch (ValidationException | PersistenceException e) {
                            // rollback in-memory add on failure
                            List<Creneau> planning = m.getDispoPlanning();
                            if (!planning.isEmpty()) {
                                planning.remove(planning.size() - 1);
                            }
                            // reload from source to keep local copy consistent
                            MedecinRadiologue recharge = trouverParId(id);
                            if (recharge != null) {
                                m.setDispoPlanning(recharge.getDispoPlanning() == null
                                        ? new ArrayList<>() : new ArrayList<>(recharge.getDispoPlanning()));
                            }
                            view.afficherMessageEchec(e.getMessage());
                        }
                        break;
                    case 2:
                        List<Creneau> planning = m.getDispoPlanning();
                        if (planning.isEmpty()) {
                            view.afficherMessageEchec("Aucun creneau a supprimer.");
                            break;
                        }
                        int index = gererPlanningView.lireIndexSuppression(planning.size());
                        if (index < 1 || index > planning.size()) {
                            view.afficherMessageEchec("Choix invalide.");
                            break;
                        }
                        Creneau retire = planning.remove(index - 1);
                        try {
                            modifier(m);
                            view.afficherMessageSucces("Creneau supprime : " + retire);
                        } catch (ValidationException | PersistenceException e) {
                            planning.add(index - 1, retire);
                            view.afficherMessageEchec(e.getMessage());
                        }
                        break;
                    default:
                        view.afficherMessageEchec("Choix invalide.");
                        break;
                }
            }
        } catch (ValidationException | PersistenceException e) {
            view.afficherMessageEchec(e.getMessage());
        }
    }

    public void ajouter(MedecinRadiologue m)              { service.ajouter(m); }
    public void modifier(MedecinRadiologue m)             { service.modifier(m); }
    public void supprimer(String id)                      { service.supprimer(id); }
    public MedecinRadiologue trouverParId(String id)      { return service.trouverParId(id); }
    public List<MedecinRadiologue> listerTous()           { return service.listerTous(); }
}
