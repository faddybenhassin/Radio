package radiocare.view.SalleRadiologie;

import radiocare.model.SalleRadiologie;

import java.util.List;

public class ListerSallesRadiologieView {

    public void afficherSalles(List<SalleRadiologie> salles) {
        for (SalleRadiologie s : salles) {
            System.out.println("ID: " + s.getIdSalle());
            System.out.println("Nom: " + s.getNom());
            System.out.println("Numero d'etage: " + s.getNumeroEtage());
            System.out.println("Type de salle: " + s.getTypeSalle());
            System.out.println("Equipement attribue: " + (s.getEquipementAttribueId() == null ? "aucun" : s.getEquipementAttribueId()));
            System.out.println("Norme blindage plomb: " + s.getNormeBlindagePlomb());
            System.out.println("Disponible: " + (s.isStatutDispo() ? "oui" : "non"));
            System.out.println("----------");
        }
    }
}
