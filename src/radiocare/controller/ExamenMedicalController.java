package radiocare.controller;

import radiocare.exception.PersistenceException;
import radiocare.exception.ValidationException;
import radiocare.model.ExamenMedical;
import radiocare.service.ExamenMedicalService;
import radiocare.view.ExamenMedical.*;
import radiocare.view.MenuView;

import java.util.List;

public class ExamenMedicalController implements Controllable {

    private static final String TITRE = "==== EXAMEN MEDICAL ====";
    private static final List<String> MENU = List.of(
            "Ajouter", "Modifier", "Supprimer", "Rechercher", "Lister");

    private final ExamenMedicalService service;
    private final MenuView view;
    private final AjouterExamenMedicalView ajouterExamenView;
    private final ModifierExamenMedicalView modifierExamenView;
    private final SupprimerExamenMedicalView supprimerExamenView;
    private final RechercherExamenMedicalView rechercherExamenView;
    private final ListerExamensMedicauxView listerExamensView;

    public ExamenMedicalController(ExamenMedicalService service, MenuView view,
                                   AjouterExamenMedicalView ajouterExamenView,
                                   ModifierExamenMedicalView modifierExamenView,
                                   SupprimerExamenMedicalView supprimerExamenView,
                                   RechercherExamenMedicalView rechercherExamenView,
                                   ListerExamensMedicauxView listerExamensView) {
        this.service = service;
        this.view = view;
        this.ajouterExamenView = ajouterExamenView;
        this.modifierExamenView = modifierExamenView;
        this.supprimerExamenView = supprimerExamenView;
        this.rechercherExamenView = rechercherExamenView;
        this.listerExamensView = listerExamensView;
    }

    @Override
    public String getLibelle() {
        return "Examens medicaux";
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
                    ExamenMedical e = ajouterExamenView.lireExamen();
                    try {
                        ajouter(e);
                        view.afficherMessageSucces("Examen ajoute avec succes : " + e);
                    } catch (ValidationException | PersistenceException ex) {
                        view.afficherMessageEchec(ex.getMessage());
                    }
                    break;
                case 2:
                    view.afficherTitre(MENU.get(choix - 1));
                    try {
                        String id = modifierExamenView.lireId();
                        ExamenMedical original = trouverParId(id);
                        if (original == null) {
                            view.afficherMessageEchec("examen introuvable d'id " + id);
                            break;
                        }
                        ExamenMedical modifie = modifierExamenView.modifierExamen(original);
                        if (original.estIdentique(modifie)) {
                            view.afficherMessageInfo("Aucune modification effectuee.");
                            break;
                        }
                        modifier(modifie);
                        view.afficherMessageSucces("Examen modifie avec succes");
                    } catch (ValidationException | PersistenceException ex) {
                        view.afficherMessageEchec(ex.getMessage());
                    }
                    break;
                case 3:
                    view.afficherTitre(MENU.get(choix - 1));
                    try {
                        String id = supprimerExamenView.lireId();
                        if (!supprimerExamenView.confirmerSuppression(id)) {
                            view.afficherMessageEchec("Suppression annulee.");
                            break;
                        }
                        supprimer(id);
                        view.afficherMessageSucces("Examen supprime avec succes : " + id);
                    } catch (ValidationException | PersistenceException ex) {
                        view.afficherMessageEchec(ex.getMessage());
                    }
                    break;
                case 4:
                    view.afficherTitre(MENU.get(choix - 1));
                    try {
                        String id = rechercherExamenView.lireId();
                        ExamenMedical trouve = trouverParId(id);
                        if (trouve == null) {
                            view.afficherMessageEchec("examen introuvable d'id " + id);
                            break;
                        }
                        rechercherExamenView.afficherExamen(trouve);
                    } catch (ValidationException | PersistenceException ex) {
                        view.afficherMessageEchec(ex.getMessage());
                    }
                    break;
                case 5:
                    view.afficherTitre(MENU.get(choix - 1));
                    try {
                        List<ExamenMedical> examens = listerTous();
                        if (examens.isEmpty()) {
                            view.afficherMessageEchec("aucun examen a afficher");
                        } else {
                            listerExamensView.afficherExamens(examens);
                        }
                    } catch (ValidationException | PersistenceException ex) {
                        view.afficherMessageEchec(ex.getMessage());
                    }
                    break;
                default:
                    view.afficherMessageEchec("Choix invalid");
                    break;
            }
        } while (choix != 0);
    }

    public void ajouter(ExamenMedical e)                  { service.ajouter(e); }
    public void modifier(ExamenMedical e)                 { service.modifier(e); }
    public void supprimer(String id)                      { service.supprimer(id); }
    public ExamenMedical trouverParId(String id)          { return service.trouverParId(id); }
    public List<ExamenMedical> listerTous()               { return service.listerTous(); }
}
