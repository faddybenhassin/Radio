package radiocare.view.RendezVous;

import radiocare.model.RendezVous;

import java.util.List;

public class ListerRendezVousView {

    public void afficherRendezVous(List<RendezVous> rendezVous) {
        for (RendezVous r : rendezVous) {
            System.out.println("ID: " + r.getIdRdv());
            System.out.println("Date: " + r.getDate());
            System.out.println("Heure de debut: " + r.getHeureDebut());
            System.out.println("Duree (minutes): " + r.getDureeMinutes());
            System.out.println("ID patient: " + r.getIdPatient());
            System.out.println("ID medecin: " + r.getIdMedecin());
            System.out.println("ID manipulateur: " + r.getIdManip());
            System.out.println("ID salle: " + r.getIdSalle());
            System.out.println("ID examen: " + r.getIdExam());
            System.out.println("Statut: " + r.getStatut());
            System.out.println("----------");
        }
    }
}
