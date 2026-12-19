package radiocare.controller;

import radiocare.exception.PersistenceException;
import radiocare.exception.ValidationException;
import radiocare.model.SalleRadiologie;
import radiocare.service.SalleRadiologieService;
import radiocare.view.MenuView;
import radiocare.view.SalleRadiologie.*;

import java.util.List;

public class SalleRadiologieController implements Controllable {

    private static final String TITRE = "==== SALLE RADIOLOGIE ====";
    private static final List<String> MENU = List.of(
            "Ajouter", "Modifier", "Supprimer", "Rechercher", "Lister");

    private final SalleRadiologieService service;
    private final MenuView view;
    private final AjouterSalleRadiologieView ajouterSalleView;
    private final ModifierSalleRadiologieView modifierSalleView;
    private final SupprimerSalleRadiologieView supprimerSalleView;
    private final RechercherSalleRadiologieView rechercherSalleView;
    private final ListerSallesRadiologieView listerSallesView;

    public SalleRadiologieController(SalleRadiologieService service, MenuView view,
                                     AjouterSalleRadiologieView ajouterSalleView,
                                     ModifierSalleRadiologieView modifierSalleView,
                                     SupprimerSalleRadiologieView supprimerSalleView,
                                     RechercherSalleRadiologieView rechercherSalleView,
                                     ListerSallesRadiologieView listerSallesView) {
        this.service = service;
        this.view = view;
        this.ajouterSalleView = ajouterSalleView;
        this.modifierSalleView = modifierSalleView;
        this.supprimerSalleView = supprimerSalleView;
        this.rechercherSalleView = rechercherSalleView;
        this.listerSallesView = listerSallesView;
    }

    @Override
    public String getLibelle() {
        return "Salles de radiologie";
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
                    SalleRadiologie s = ajouterSalleView.lireSalle();
                    try {
                        ajouter(s);
                        view.afficherMessageSucces("Salle ajoutee avec succes : " + s);
                    } catch (ValidationException | PersistenceException e) {
                        view.afficherMessageEchec(e.getMessage());
                    }
                    break;
                case 2:
                    view.afficherTitre(MENU.get(choix - 1));
                    try {
                        String id = modifierSalleView.lireId();
                        SalleRadiologie original = trouverParId(id);
                        if (original == null) {
                            view.afficherMessageEchec("salle introuvable d'id " + id);
                            break;
                        }
                        SalleRadiologie modifiee = modifierSalleView.modifierSalle(original);
                        if (original.estIdentique(modifiee)) {
                            view.afficherMessageInfo("Aucune modification effectuee.");
                            break;
                        }
                        modifier(modifiee);
                        view.afficherMessageSucces("Salle modifiee avec succes");
                    } catch (ValidationException | PersistenceException e) {
                        view.afficherMessageEchec(e.getMessage());
                    }
                    break;
                case 3:
                    view.afficherTitre(MENU.get(choix - 1));
                    try {
                        String id = supprimerSalleView.lireId();
                        if (!supprimerSalleView.confirmerSuppression(id)) {
                            view.afficherMessageEchec("Suppression annulee.");
                            break;
                        }
                        supprimer(id);
                        view.afficherMessageSucces("Salle supprimee avec succes : " + id);
                    } catch (ValidationException | PersistenceException e) {
                        view.afficherMessageEchec(e.getMessage());
                    }
                    break;
                case 4:
                    view.afficherTitre(MENU.get(choix - 1));
                    try {
                        String id = rechercherSalleView.lireId();
                        SalleRadiologie trouvee = trouverParId(id);
                        if (trouvee == null) {
                            view.afficherMessageEchec("salle introuvable d'id " + id);
                            break;
                        }
                        rechercherSalleView.afficherSalle(trouvee);
                    } catch (ValidationException | PersistenceException e) {
                        view.afficherMessageEchec(e.getMessage());
                    }
                    break;
                case 5:
                    view.afficherTitre(MENU.get(choix - 1));
                    try {
                        List<SalleRadiologie> salles = listerTous();
                        if (salles.isEmpty()) {
                            view.afficherMessageEchec("aucune salle a afficher");
                        } else {
                            listerSallesView.afficherSalles(salles);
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

    public void ajouter(SalleRadiologie s)                { service.ajouter(s); }
    public void modifier(SalleRadiologie s)               { service.modifier(s); }
    public void supprimer(String id)                      { service.supprimer(id); }
    public SalleRadiologie trouverParId(String id)        { return service.trouverParId(id); }
    public List<SalleRadiologie> listerTous()             { return service.listerTous(); }
}
