package radiocare.view.MedecinRadiologue;

import radiocare.model.MedecinRadiologue;
import java.util.List;

public class ListerMedecinsRadiologueView {
    public void afficherMedecins(List<MedecinRadiologue> medecins) {
        for (MedecinRadiologue m : medecins) {
            System.out.println("ID: " + m.getIdMedecin());
            System.out.println("CIN: " + m.getCin());
            System.out.println("Nom: " + m.getNom() + " " + m.getPrenom());
            System.out.println("Specialite: " + m.getSpecialite());
            System.out.println("Tarif (% par acte): " + m.getTarifPourcentageActe());
            System.out.println("Disponibilites: " + m.getDispoPlanning());
            System.out.println("----------");
        }
    }
}
