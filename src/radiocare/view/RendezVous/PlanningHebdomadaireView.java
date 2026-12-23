package radiocare.view.RendezVous;

import radiocare.model.LignePlanning;
import radiocare.util.InputUtil;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class PlanningHebdomadaireView {

    private static final DateTimeFormatter FORMAT_DATE = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public LocalDate lireDateReference() {
        while (true) {
            String saisie = InputUtil.lireString("Date de reference (AAAA-MM-JJ, vide = cette semaine) : ");
            if (saisie.isBlank()) {
                return LocalDate.now();
            }
            try {
                return InputUtil.parseDate(saisie);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    public void afficherPlanning(LocalDate dateReference, List<LignePlanning> lignes) {
        LocalDate debutSemaine = dateReference.minusDays(dateReference.getDayOfWeek().getValue() - 1);
        LocalDate finSemaine = debutSemaine.plusDays(6);
        System.out.println("Semaine du " + debutSemaine.format(FORMAT_DATE)
                + " au " + finSemaine.format(FORMAT_DATE));

        if (lignes.isEmpty()) {
            System.out.println("Aucun rendez-vous planifie pour cette semaine.");
            return;
        }

        for (LignePlanning ligne : lignes) {
            System.out.println("[" + ligne.heure() + " - " + ligne.patient() + " - " + ligne.examen()
                    + " - " + ligne.salle() + " - " + ligne.equipement() + " - " + ligne.medecin()
                    + " - " + ligne.manipulateur() + "]");
        }
    }
}
