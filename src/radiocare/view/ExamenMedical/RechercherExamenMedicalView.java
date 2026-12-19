package radiocare.view.ExamenMedical;

import radiocare.model.ExamenMedical;

import static radiocare.util.InputUtil.lireString;

public class RechercherExamenMedicalView {

    public String lireId() {
        return lireString("id de l'examen a rechercher: ");
    }

    public void afficherExamen(ExamenMedical e) {
        System.out.println("ID: " + e.getIdExamen());
        System.out.println("Code acte: " + e.getCodeActe());
        System.out.println("Libelle: " + (e.getLibelle() == null ? null : e.getLibelle().getLabel()));
        System.out.println("Duree estimee (minutes): " + e.getDureeEstimeeMinutes());
        System.out.println("Tarif HT: " + e.getTarifHt());
        System.out.println("----------");
    }
}
