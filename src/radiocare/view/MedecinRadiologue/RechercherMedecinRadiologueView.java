package radiocare.view.MedecinRadiologue;

import radiocare.model.MedecinRadiologue;

import static radiocare.util.InputUtil.lireString;

public class RechercherMedecinRadiologueView {
    public String lireId() {
        return lireString("ID du medecin a rechercher : ");
    }
    public String lireId(String msg) {return lireString(msg);}

    public void afficherMedecin(MedecinRadiologue m) {
        System.out.println("ID: " + m.getIdMedecin());
        System.out.println("CIN: " + m.getCin());
        System.out.println("Nom: " + m.getNom() + " " + m.getPrenom());
        System.out.println("Specialite: " + m.getSpecialite());
        System.out.println("Tarif (% par acte): " + m.getTarifPourcentageActe());
        System.out.println("Disponibilites: " + m.getDispoPlanning());
        System.out.println("----------");
    }
}
