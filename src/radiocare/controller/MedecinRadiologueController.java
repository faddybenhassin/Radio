package radiocare.controller;

import radiocare.exception.PersistenceException;
import radiocare.exception.ValidationException;
import radiocare.model.Creneau;
import radiocare.model.MedecinRadiologue;
import radiocare.service.MedecinRadiologueService;
import radiocare.util.InputUtil;
import radiocare.view.MedecinRadiologue.*;
import radiocare.view.MenuView;

import java.util.List;

public class MedecinRadiologueController implements Controllable {

    private static final String TITRE = "==== MEDECIN RADIOLOGUE ====";
    private static final List<String> MENU = List.of(
            "Ajouter", "Modifier", "Supprimer", "Rechercher", "Lister", "Gerer disponibilites","Calcul d'horaire");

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
        int choix;
        do {
            view.afficherMenu(TITRE, MENU, "Retour");
            choix = view.lireChoix();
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
                case 7:
                    view.afficherTitre(MENU.get(choix-1));
                    try{

                        String id = rechercherMedecinView.lireId("Donner l'ID de medecin: ");
                        MedecinRadiologue trouve = trouverParId(id);
                        if (trouve == null) {
                            view.afficherMessageEchec("medecin introuvable d'id " + id);
                            break;
                        }
                        int year = InputUtil.lireInt("L'annee: ");
                        int month = InputUtil.lireInt("le mois: ");
                        view.afficherMessageInfo("Honoraire du mois: "+month+" et an: "+year
                                +" est :"+calculerHonoraire(id,year,month));

                    }catch(ValidationException | PersistenceException e) { //exception send when the year or month are invalid
                        view.afficherMessageEchec(e.getMessage());
                    }
                default:
                    view.afficherMessageEchec("Choix invalid");
                    break;
            }
        } while (choix != 0);
    }

    private void gererPlanning() {
        try {
            String id = gererPlanningView.lireId();
            MedecinRadiologue medecin = trouverParId(id);
            if (medecin == null) {
                view.afficherMessageEchec("medecin introuvable d'id " + id);
                return;
            }

            boolean retour = false;
            while (!retour) {
                medecin = trouverParId(id);
                if (medecin == null) {
                    view.afficherMessageEchec("medecin introuvable d'id " + id);
                    return;
                }
                gererPlanningView.afficherPlanning(medecin);
                int choix = gererPlanningView.lireChoixSousMenu();
                switch (choix) {
                    case 0:
                        retour = true;
                        break;
                    case 1:
                        try {
                            Creneau c = gererPlanningView.lireCreneau();
                            service.ajouterCreneau(id, c);
                            view.afficherMessageSucces("Creneau ajoute.");
                        } catch (ValidationException | PersistenceException e) {
                            view.afficherMessageEchec(e.getMessage());
                        }
                        break;
                    case 2:
                        List<Creneau> planning = medecin.getDispoPlanning();
                        if (planning == null || planning.isEmpty()) {
                            view.afficherMessageEchec("Aucun creneau a supprimer.");
                            break;
                        }
                        int index = gererPlanningView.lireIndexSuppression(planning.size());
                        if (index < 1 || index > planning.size()) {
                            view.afficherMessageEchec("Choix invalide.");
                            break;
                        }
                        try {
                            service.supprimerCreneau(id, index - 1);
                            view.afficherMessageSucces("Creneau supprime.");
                        } catch (ValidationException | PersistenceException e) {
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

    public void ajouter(MedecinRadiologue m)                        { service.ajouter(m); }
    public void modifier(MedecinRadiologue m)                       { service.modifier(m); }
    public void supprimer(String id)                                { service.supprimer(id); }
    public MedecinRadiologue trouverParId(String id)                { return service.trouverParId(id); }
    public List<MedecinRadiologue> listerTous()                     { return service.listerTous(); }
    public double calculerHonoraire(String id, int year, int month) { return service.calculerHonoraire(id,year,month);} //TODO
}
