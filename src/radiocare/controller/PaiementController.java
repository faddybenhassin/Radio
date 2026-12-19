package radiocare.controller;

import radiocare.exception.PersistenceException;
import radiocare.exception.ValidationException;
import radiocare.model.Paiement;
import radiocare.service.PaiementService;
import radiocare.view.MenuView;
import radiocare.view.Paiement.*;

import java.util.List;

public class PaiementController implements Controllable {

    private static final String TITRE = "==== PAIEMENT ====";
    private static final List<String> MENU = List.of(
            "Ajouter", "Modifier", "Supprimer", "Rechercher", "Lister");

    private final PaiementService service;
    private final MenuView view;
    private final AjouterPaiementView ajouterPaiementView;
    private final ModifierPaiementView modifierPaiementView;
    private final SupprimerPaiementView supprimerPaiementView;
    private final RechercherPaiementView rechercherPaiementView;
    private final ListerPaiementsView listerPaiementsView;

    public PaiementController(PaiementService service, MenuView view,
                              AjouterPaiementView ajouterPaiementView,
                              ModifierPaiementView modifierPaiementView,
                              SupprimerPaiementView supprimerPaiementView,
                              RechercherPaiementView rechercherPaiementView,
                              ListerPaiementsView listerPaiementsView) {
        this.service = service;
        this.view = view;
        this.ajouterPaiementView = ajouterPaiementView;
        this.modifierPaiementView = modifierPaiementView;
        this.supprimerPaiementView = supprimerPaiementView;
        this.rechercherPaiementView = rechercherPaiementView;
        this.listerPaiementsView = listerPaiementsView;
    }

    @Override
    public String getLibelle() {
        return "Paiements";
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
                    Paiement p = ajouterPaiementView.lirePaiement();
                    try {
                        ajouter(p);
                        view.afficherMessageSucces("Paiement ajoute avec succes : " + p);
                    } catch (ValidationException | PersistenceException e) {
                        view.afficherMessageEchec(e.getMessage());
                    }
                    break;
                case 2:
                    view.afficherTitre(MENU.get(choix - 1));
                    try {
                        String id = modifierPaiementView.lireId();
                        Paiement original = trouverParId(id);
                        if (original == null) {
                            view.afficherMessageEchec("paiement introuvable d'id " + id);
                            break;
                        }
                        Paiement modifie = modifierPaiementView.modifierPaiement(original);
                        if (original.estIdentique(modifie)) {
                            view.afficherMessageInfo("Aucune modification effectuee.");
                            break;
                        }
                        modifier(modifie);
                        view.afficherMessageSucces("Paiement modifie avec succes");
                    } catch (ValidationException | PersistenceException e) {
                        view.afficherMessageEchec(e.getMessage());
                    }
                    break;
                case 3:
                    view.afficherTitre(MENU.get(choix - 1));
                    try {
                        String id = supprimerPaiementView.lireId();
                        if (!supprimerPaiementView.confirmerSuppression(id)) {
                            view.afficherMessageEchec("Suppression annulee.");
                            break;
                        }
                        supprimer(id);
                        view.afficherMessageSucces("Paiement supprime avec succes : " + id);
                    } catch (ValidationException | PersistenceException e) {
                        view.afficherMessageEchec(e.getMessage());
                    }
                    break;
                case 4:
                    view.afficherTitre(MENU.get(choix - 1));
                    try {
                        String id = rechercherPaiementView.lireId();
                        Paiement trouve = trouverParId(id);
                        if (trouve == null) {
                            view.afficherMessageEchec("paiement introuvable d'id " + id);
                            break;
                        }
                        rechercherPaiementView.afficherPaiement(trouve);
                    } catch (ValidationException | PersistenceException e) {
                        view.afficherMessageEchec(e.getMessage());
                    }
                    break;
                case 5:
                    view.afficherTitre(MENU.get(choix - 1));
                    try {
                        List<Paiement> paiements = listerTous();
                        if (paiements.isEmpty()) {
                            view.afficherMessageEchec("aucun paiement a afficher");
                        } else {
                            listerPaiementsView.afficherPaiements(paiements);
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

    public void ajouter(Paiement p)                       { service.ajouter(p); }
    public void modifier(Paiement p)                      { service.modifier(p); }
    public void supprimer(String id)                      { service.supprimer(id); }
    public Paiement trouverParId(String id)               { return service.trouverParId(id); }
    public List<Paiement> listerTous()                    { return service.listerTous(); }
}
