package radiocare.controller;

import radiocare.exception.PersistenceException;
import radiocare.exception.ValidationException;
import radiocare.model.ManipulateurRadio;
import radiocare.service.ManipulateurRadioService;
import radiocare.view.ManipulateurRadio.*;
import radiocare.view.MenuView;

import java.util.List;

public class ManipulateurRadioController implements Controllable {

    private static final String TITRE = "==== MANIPULATEUR RADIO ====";
    private static final List<String> MENU = List.of(
            "Ajouter", "Modifier", "Supprimer", "Rechercher", "Lister");

    private final ManipulateurRadioService service;
    private final MenuView view;
    private final AjouterManipulateurRadioView ajouterManipulateurView;
    private final ModifierManipulateurRadioView modifierManipulateurView;
    private final SupprimerManipulateurRadioView supprimerManipulateurView;
    private final RechercherManipulateurRadioView rechercherManipulateurView;
    private final ListerManipulateursRadioView listerManipulateursView;

    public ManipulateurRadioController(ManipulateurRadioService service, MenuView view,
                                       AjouterManipulateurRadioView ajouterManipulateurView,
                                       ModifierManipulateurRadioView modifierManipulateurView,
                                       SupprimerManipulateurRadioView supprimerManipulateurView,
                                       RechercherManipulateurRadioView rechercherManipulateurView,
                                       ListerManipulateursRadioView listerManipulateursView) {
        this.service = service;
        this.view = view;
        this.ajouterManipulateurView = ajouterManipulateurView;
        this.modifierManipulateurView = modifierManipulateurView;
        this.supprimerManipulateurView = supprimerManipulateurView;
        this.rechercherManipulateurView = rechercherManipulateurView;
        this.listerManipulateursView = listerManipulateursView;
    }

    @Override
    public String getLibelle() {
        return "Manipulateurs radio";
    }

    @Override
    public void demarrer() {
        int choix;
        do {
            view.afficherMenu(TITRE, MENU, "Retour");
            choix = view.lireChoix();
            switch (choix) {
                case 0:
                    break;
                case 1:
                    view.afficherTitre(MENU.getFirst());
                    ManipulateurRadio m = ajouterManipulateurView.lireManipulateur();
                    try {
                        ajouter(m);
                        view.afficherMessageSucces("Manipulateur ajoute avec succes : " + m);
                    } catch (ValidationException | PersistenceException e) {
                        view.afficherMessageEchec(e.getMessage());
                    }
                    break;
                case 2:
                    view.afficherTitre(MENU.get(choix - 1));
                    try {
                        String id = modifierManipulateurView.lireId();
                        ManipulateurRadio original = trouverParId(id);
                        if (original == null) {
                            view.afficherMessageEchec("manipulateur introuvable d'id " + id);
                            break;
                        }
                        ManipulateurRadio modifie = modifierManipulateurView.modifierManipulateur(original);
                        if (original.estIdentique(modifie)) {
                            view.afficherMessageInfo("Aucune modification effectuee.");
                            break;
                        }
                        modifier(modifie);
                        view.afficherMessageSucces("Manipulateur modifie avec succes");
                    } catch (ValidationException | PersistenceException e) {
                        view.afficherMessageEchec(e.getMessage());
                    }
                    break;
                case 3:
                    view.afficherTitre(MENU.get(choix - 1));
                    try {
                        String id = supprimerManipulateurView.lireId();
                        if (!supprimerManipulateurView.confirmerSuppression(id)) {
                            view.afficherMessageEchec("Suppression annulee.");
                            break;
                        }
                        supprimer(id);
                        view.afficherMessageSucces("Manipulateur supprime avec succes : " + id);
                    } catch (ValidationException | PersistenceException e) {
                        view.afficherMessageEchec(e.getMessage());
                    }
                    break;
                case 4:
                    view.afficherTitre(MENU.get(choix - 1));
                    try {
                        String id = rechercherManipulateurView.lireId();
                        ManipulateurRadio trouve = trouverParId(id);
                        if (trouve == null) {
                            view.afficherMessageEchec("manipulateur introuvable d'id " + id);
                            break;
                        }
                        rechercherManipulateurView.afficherManipulateur(trouve);
                    } catch (ValidationException | PersistenceException e) {
                        view.afficherMessageEchec(e.getMessage());
                    }
                    break;
                case 5:
                    view.afficherTitre(MENU.get(choix - 1));
                    try {
                        List<ManipulateurRadio> manipulateurs = listerTous();
                        if (manipulateurs.isEmpty()) {
                            view.afficherMessageEchec("aucun manipulateur a afficher");
                        } else {
                            listerManipulateursView.afficherManipulateurs(manipulateurs);
                        }
                    } catch (ValidationException | PersistenceException e) {
                        view.afficherMessageEchec(e.getMessage());
                    }
                    break;
                default:
                    view.afficherMessageEchec("Choix invalid");
                    break;
            }
        } while (choix != 0);
    }

    public void ajouter(ManipulateurRadio m)              { service.ajouter(m); }
    public void modifier(ManipulateurRadio m)             { service.modifier(m); }
    public void supprimer(String id)                      { service.supprimer(id); }
    public ManipulateurRadio trouverParId(String id)      { return service.trouverParId(id); }
    public List<ManipulateurRadio> listerTous()           { return service.listerTous(); }
}
