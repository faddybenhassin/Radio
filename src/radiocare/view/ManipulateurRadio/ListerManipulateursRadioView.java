package radiocare.view.ManipulateurRadio;

import radiocare.model.ManipulateurRadio;

import java.util.List;

public class ListerManipulateursRadioView {

    public void afficherManipulateurs(List<ManipulateurRadio> manipulateurs) {
        for (ManipulateurRadio m : manipulateurs) {
            System.out.println("ID: " + m.getIdManip());
            System.out.println("CIN: " + m.getCin());
            System.out.println("Nom: " + m.getNom());
            System.out.println("Prenom: " + m.getPrenom());
            System.out.println("Habilitations: " + m.getHabilitations());
            System.out.println("Tarif horaire: " + m.getTarifHoraire());
            System.out.println("Heures de garde: " + m.getHeuresGarde());
            System.out.println("Disponible: " + (m.isStatutDispo() ? "oui" : "non"));
            System.out.println("----------");
        }
    }
}
