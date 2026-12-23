package radiocare.controller;

import radiocare.exception.PersistenceException;
import radiocare.exception.ValidationException;
import radiocare.model.LignePlanning;
import radiocare.model.RendezVous;
import radiocare.service.RendezVousService;
import radiocare.view.MenuView;
import radiocare.view.RendezVous.*;

import java.time.LocalDate;
import java.util.List;

public class RendezVousController implements Controllable {

    private static final String TITRE = "==== RENDEZ-VOUS ====";
    private static final List<String> MENU = List.of(
            "Ajouter", "Modifier", "Supprimer", "Rechercher", "Lister", "Planning hebdomadaire");

    private final RendezVousService service;
    private final MenuView view;
    private final AjouterRendezVousView ajouterRendezVousView;
    private final ModifierRendezVousView modifierRendezVousView;
    private final SupprimerRendezVousView supprimerRendezVousView;
    private final RechercherRendezVousView rechercherRendezVousView;
    private final ListerRendezVousView listerRendezVousView;
    private final PlanningHebdomadaireView planningHebdomadaireView;

    public RendezVousController(RendezVousService service, MenuView view,
                                AjouterRendezVousView ajouterRendezVousView,
                                ModifierRendezVousView modifierRendezVousView,
                                SupprimerRendezVousView supprimerRendezVousView,
                                RechercherRendezVousView rechercherRendezVousView,
                                ListerRendezVousView listerRendezVousView,
                                PlanningHebdomadaireView planningHebdomadaireView) {
        this.service = service;
        this.view = view;
        this.ajouterRendezVousView = ajouterRendezVousView;
        this.modifierRendezVousView = modifierRendezVousView;
        this.supprimerRendezVousView = supprimerRendezVousView;
        this.rechercherRendezVousView = rechercherRendezVousView;
        this.listerRendezVousView = listerRendezVousView;
        this.planningHebdomadaireView = planningHebdomadaireView;
    }

    @Override
    public String getLibelle() {
        return "Rendez-vous";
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
                    RendezVous r = ajouterRendezVousView.lireRendezVous();
                    try {
                        ajouter(r);
                        view.afficherMessageSucces("Rendez-vous ajoute avec succes : " + r);
                    } catch (ValidationException | PersistenceException e) {
                        view.afficherMessageEchec(e.getMessage());
                    }
                    break;
                case 2:
                    view.afficherTitre(MENU.get(choix - 1));
                    try {
                        String id = modifierRendezVousView.lireId();
                        RendezVous original = trouverParId(id);
                        if (original == null) {
                            view.afficherMessageEchec("rendez-vous introuvable d'id " + id);
                            break;
                        }
                        RendezVous modifie = modifierRendezVousView.modifierRendezVous(original);
                        if (original.estIdentique(modifie)) {
                            view.afficherMessageInfo("Aucune modification effectuee.");
                            break;
                        }
                        modifier(modifie);
                        view.afficherMessageSucces("Rendez-vous modifie avec succes");
                    } catch (ValidationException | PersistenceException e) {
                        view.afficherMessageEchec(e.getMessage());
                    }
                    break;
                case 3:
                    view.afficherTitre(MENU.get(choix - 1));
                    try {
                        String id = supprimerRendezVousView.lireId();
                        if (!supprimerRendezVousView.confirmerSuppression(id)) {
                            view.afficherMessageEchec("Suppression annulee.");
                            break;
                        }
                        supprimer(id);
                        view.afficherMessageSucces("Rendez-vous supprime avec succes : " + id);
                    } catch (ValidationException | PersistenceException e) {
                        view.afficherMessageEchec(e.getMessage());
                    }
                    break;
                case 4:
                    view.afficherTitre(MENU.get(choix - 1));
                    try {
                        String id = rechercherRendezVousView.lireId();
                        RendezVous trouve = trouverParId(id);
                        if (trouve == null) {
                            view.afficherMessageEchec("rendez-vous introuvable d'id " + id);
                            break;
                        }
                        rechercherRendezVousView.afficherRendezVous(trouve);
                    } catch (ValidationException | PersistenceException e) {
                        view.afficherMessageEchec(e.getMessage());
                    }
                    break;
                case 5:
                    view.afficherTitre(MENU.get(choix - 1));
                    try {
                        List<RendezVous> rendezVous = listerTous();
                        if (rendezVous.isEmpty()) {
                            view.afficherMessageEchec("aucun rendez-vous a afficher");
                        } else {
                            listerRendezVousView.afficherRendezVous(rendezVous);
                        }
                    } catch (ValidationException | PersistenceException e) {
                        view.afficherMessageEchec(e.getMessage());
                    }
                    break;
                case 6:
                    view.afficherTitre(MENU.get(choix - 1));
                    try {
                        LocalDate dateReference = planningHebdomadaireView.lireDateReference();
                        List<LignePlanning> lignes = listerPlanningHebdomadaire(dateReference);
                        planningHebdomadaireView.afficherPlanning(dateReference, lignes);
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

    public void ajouter(RendezVous r)                     { service.ajouter(r); }
    public void modifier(RendezVous r)                    { service.modifier(r); }
    public void supprimer(String id)                      { service.supprimer(id); }
    public RendezVous trouverParId(String id)             { return service.trouverParId(id); }
    public List<RendezVous> listerTous()                  { return service.listerTous(); }
    public List<LignePlanning> listerPlanningHebdomadaire(LocalDate dateReference) {
        return service.listerPlanningHebdomadaire(dateReference);
    }
}
