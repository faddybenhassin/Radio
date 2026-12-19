package radiocare.view.ManipulateurRadio;

import radiocare.model.ManipulateurRadio;

import static radiocare.util.InputUtil.lireString;

public class RechercherManipulateurRadioView {

    public String lireId() {
        return lireString("id du manipulateur a rechercher: ");
    }

    public void afficherManipulateur(ManipulateurRadio m) {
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
