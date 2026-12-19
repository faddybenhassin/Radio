package radiocare.controller;

import radiocare.exception.PersistenceException;
import radiocare.exception.ValidationException;
import radiocare.model.CompteRenduMedical;
import radiocare.service.CompteRenduMedicalService;
import radiocare.view.CompteRenduMedical.*;
import radiocare.view.MenuView;

import java.util.List;

public class CompteRenduMedicalController implements Controllable {

    private static final String TITRE = "==== COMPTE RENDU MEDICAL ====";
    private static final List<String> MENU = List.of(
            "Ajouter", "Modifier", "Supprimer", "Rechercher", "Lister");

    private final CompteRenduMedicalService service;
    private final MenuView view;
    private final AjouterCompteRenduMedicalView ajouterCompteRenduView;
    private final ModifierCompteRenduMedicalView modifierCompteRenduView;
    private final SupprimerCompteRenduMedicalView supprimerCompteRenduView;
    private final RechercherCompteRenduMedicalView rechercherCompteRenduView;
    private final ListerComptesRendusMedicauxView listerComptesRendusView;

    public CompteRenduMedicalController(CompteRenduMedicalService service, MenuView view,
                                        AjouterCompteRenduMedicalView ajouterCompteRenduView,
                                        ModifierCompteRenduMedicalView modifierCompteRenduView,
                                        SupprimerCompteRenduMedicalView supprimerCompteRenduView,
                                        RechercherCompteRenduMedicalView rechercherCompteRenduView,
                                        ListerComptesRendusMedicauxView listerComptesRendusView) {
        this.service = service;
        this.view = view;
        this.ajouterCompteRenduView = ajouterCompteRenduView;
        this.modifierCompteRenduView = modifierCompteRenduView;
        this.supprimerCompteRenduView = supprimerCompteRenduView;
        this.rechercherCompteRenduView = rechercherCompteRenduView;
        this.listerComptesRendusView = listerComptesRendusView;
    }

    @Override
    public String getLibelle() {
        return "Comptes rendus medicaux";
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
                    CompteRenduMedical c = ajouterCompteRenduView.lireCompteRendu();
                    try {
                        ajouter(c);
                        view.afficherMessageSucces("Compte rendu ajoute avec succes : " + c);
                    } catch (ValidationException | PersistenceException e) {
                        view.afficherMessageEchec(e.getMessage());
                    }
                    break;
                case 2:
                    view.afficherTitre(MENU.get(choix - 1));
                    try {
                        String id = modifierCompteRenduView.lireId();
                        CompteRenduMedical original = trouverParId(id);
                        if (original == null) {
                            view.afficherMessageEchec("compte rendu introuvable d'id " + id);
                            break;
                        }
                        CompteRenduMedical modifie = modifierCompteRenduView.modifierCompteRendu(original);
                        if (original.estIdentique(modifie)) {
                            view.afficherMessageInfo("Aucune modification effectuee.");
                            break;
                        }
                        modifier(modifie);
                        view.afficherMessageSucces("Compte rendu modifie avec succes");
                    } catch (ValidationException | PersistenceException e) {
                        view.afficherMessageEchec(e.getMessage());
                    }
                    break;
                case 3:
                    view.afficherTitre(MENU.get(choix - 1));
                    try {
                        String id = supprimerCompteRenduView.lireId();
                        if (!supprimerCompteRenduView.confirmerSuppression(id)) {
                            view.afficherMessageEchec("Suppression annulee.");
                            break;
                        }
                        supprimer(id);
                        view.afficherMessageSucces("Compte rendu supprime avec succes : " + id);
                    } catch (ValidationException | PersistenceException e) {
                        view.afficherMessageEchec(e.getMessage());
                    }
                    break;
                case 4:
                    view.afficherTitre(MENU.get(choix - 1));
                    try {
                        String id = rechercherCompteRenduView.lireId();
                        CompteRenduMedical trouve = trouverParId(id);
                        if (trouve == null) {
                            view.afficherMessageEchec("compte rendu introuvable d'id " + id);
                            break;
                        }
                        rechercherCompteRenduView.afficherCompteRendu(trouve);
                    } catch (ValidationException | PersistenceException e) {
                        view.afficherMessageEchec(e.getMessage());
                    }
                    break;
                case 5:
                    view.afficherTitre(MENU.get(choix - 1));
                    try {
                        List<CompteRenduMedical> comptesRendus = listerTous();
                        if (comptesRendus.isEmpty()) {
                            view.afficherMessageEchec("aucun compte rendu a afficher");
                        } else {
                            listerComptesRendusView.afficherComptesRendus(comptesRendus);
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

    public void ajouter(CompteRenduMedical c)             { service.ajouter(c); }
    public void modifier(CompteRenduMedical c)            { service.modifier(c); }
    public void supprimer(String id)                      { service.supprimer(id); }
    public CompteRenduMedical trouverParId(String id)     { return service.trouverParId(id); }
    public List<CompteRenduMedical> listerTous()          { return service.listerTous(); }
}
