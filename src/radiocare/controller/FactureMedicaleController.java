package radiocare.controller;

import radiocare.exception.PersistenceException;
import radiocare.exception.ValidationException;
import radiocare.model.FactureMedicale;
import radiocare.service.FactureMedicaleService;
import radiocare.view.FactureMedicale.*;
import radiocare.view.MenuView;

import java.util.List;

public class FactureMedicaleController implements Controllable {

    private static final String TITRE = "==== FACTURE MEDICALE ====";
    private static final List<String> MENU = List.of(
            "Ajouter", "Modifier", "Supprimer", "Rechercher", "Lister");

    private final FactureMedicaleService service;
    private final MenuView view;
    private final AjouterFactureMedicaleView ajouterFactureView;
    private final ModifierFactureMedicaleView modifierFactureView;
    private final SupprimerFactureMedicaleView supprimerFactureView;
    private final RechercherFactureMedicaleView rechercherFactureView;
    private final ListerFacturesMedicalesView listerFacturesView;

    public FactureMedicaleController(FactureMedicaleService service, MenuView view,
                                     AjouterFactureMedicaleView ajouterFactureView,
                                     ModifierFactureMedicaleView modifierFactureView,
                                     SupprimerFactureMedicaleView supprimerFactureView,
                                     RechercherFactureMedicaleView rechercherFactureView,
                                     ListerFacturesMedicalesView listerFacturesView) {
        this.service = service;
        this.view = view;
        this.ajouterFactureView = ajouterFactureView;
        this.modifierFactureView = modifierFactureView;
        this.supprimerFactureView = supprimerFactureView;
        this.rechercherFactureView = rechercherFactureView;
        this.listerFacturesView = listerFacturesView;
    }

    @Override
    public String getLibelle() {
        return "Factures medicales";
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
                    FactureMedicale f = ajouterFactureView.lireFacture();
                    try {
                        ajouter(f);
                        view.afficherMessageSucces("Facture ajoutee avec succes : " + f);
                    } catch (ValidationException | PersistenceException e) {
                        view.afficherMessageEchec(e.getMessage());
                    }
                    break;
                case 2:
                    view.afficherTitre(MENU.get(choix - 1));
                    try {
                        String numFacture = modifierFactureView.lireNumFacture();
                        FactureMedicale original = trouverParId(numFacture);
                        if (original == null) {
                            view.afficherMessageEchec("facture introuvable de numero " + numFacture);
                            break;
                        }
                        FactureMedicale modifiee = modifierFactureView.modifierFacture(original);
                        if (original.estIdentique(modifiee)) {
                            view.afficherMessageInfo("Aucune modification effectuee.");
                            break;
                        }
                        modifier(modifiee);
                        view.afficherMessageSucces("Facture modifiee avec succes");
                    } catch (ValidationException | PersistenceException e) {
                        view.afficherMessageEchec(e.getMessage());
                    }
                    break;
                case 3:
                    view.afficherTitre(MENU.get(choix - 1));
                    try {
                        String numFacture = supprimerFactureView.lireNumFacture();
                        if (!supprimerFactureView.confirmerSuppression(numFacture)) {
                            view.afficherMessageEchec("Suppression annulee.");
                            break;
                        }
                        supprimer(numFacture);
                        view.afficherMessageSucces("Facture supprimee avec succes : " + numFacture);
                    } catch (ValidationException | PersistenceException e) {
                        view.afficherMessageEchec(e.getMessage());
                    }
                    break;
                case 4:
                    view.afficherTitre(MENU.get(choix - 1));
                    try {
                        String numFacture = rechercherFactureView.lireNumFacture();
                        FactureMedicale trouvee = trouverParId(numFacture);
                        if (trouvee == null) {
                            view.afficherMessageEchec("facture introuvable de numero " + numFacture);
                            break;
                        }
                        rechercherFactureView.afficherFacture(trouvee);
                    } catch (ValidationException | PersistenceException e) {
                        view.afficherMessageEchec(e.getMessage());
                    }
                    break;
                case 5:
                    view.afficherTitre(MENU.get(choix - 1));
                    try {
                        List<FactureMedicale> factures = listerTous();
                        if (factures.isEmpty()) {
                            view.afficherMessageEchec("aucune facture a afficher");
                        } else {
                            listerFacturesView.afficherFactures(factures);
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

    public void ajouter(FactureMedicale f)                { service.ajouter(f); }
    public void modifier(FactureMedicale f)               { service.modifier(f); }
    public void supprimer(String numFacture)              { service.supprimer(numFacture); }
    public FactureMedicale trouverParId(String numFacture){ return service.trouverParId(numFacture); }
    public List<FactureMedicale> listerTous()             { return service.listerTous(); }
}
