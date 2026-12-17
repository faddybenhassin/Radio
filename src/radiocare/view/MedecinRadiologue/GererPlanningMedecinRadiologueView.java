package radiocare.view.MedecinRadiologue;

import radiocare.model.Creneau;
import radiocare.model.MedecinRadiologue;

import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.List;

import static radiocare.util.InputUtil.lireEnum;
import static radiocare.util.InputUtil.lireInt;
import static radiocare.util.InputUtil.lireString;
import static radiocare.util.InputUtil.lireTime;

public class GererPlanningMedecinRadiologueView {

    public String lireId() {
        return lireString("ID du medecin : ");
    }

    public void afficherPlanning(MedecinRadiologue m) {
        System.out.println("Planning de " + m.getNom() + " " + m.getPrenom() + " (" + m.getIdMedecin() + ") :");
        List<Creneau> planning = m.getDispoPlanning();
        if (planning == null || planning.isEmpty()) {
            System.out.println("  (aucun creneau)");
            return;
        }
        for (int i = 0; i < planning.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + planning.get(i));
        }
    }

    public int lireChoixSousMenu() {
        System.out.println("1. Ajouter un creneau");
        System.out.println("2. Supprimer un creneau");
        System.out.println("0. Retour");
        return lireInt(">>");
    }

    public Creneau lireCreneau() {
        DayOfWeek jour = lireEnum("Jour", DayOfWeek.class);
        LocalTime debut = lireTime("Heure debut (HH:MM) : ");
        LocalTime fin = lireTime("Heure fin (HH:MM) : ");
        return new Creneau(jour, debut, fin);
    }

    public int lireIndexSuppression(int taille) {
        return lireInt("Numero du creneau a supprimer (1-" + taille + ") : ");
    }
}
