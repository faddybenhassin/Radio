package radiocare.view.ExamenMedical;

import radiocare.model.ExamenMedical;

import java.util.List;

public class ListerExamensMedicauxView {

    public void afficherExamens(List<ExamenMedical> examens) {
        for (ExamenMedical e : examens) {
            System.out.println("ID: " + e.getIdExamen());
            System.out.println("Code acte: " + e.getCodeActe());
            System.out.println("Libelle: " + (e.getLibelle() == null ? null : e.getLibelle().getLabel()));
            System.out.println("Duree estimee (minutes): " + e.getDureeEstimeeMinutes());
            System.out.println("Tarif HT: " + e.getTarifHt());
            System.out.println("----------");
        }
    }
}
