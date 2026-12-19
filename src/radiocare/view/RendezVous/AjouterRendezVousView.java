package radiocare.view.RendezVous;

import radiocare.model.RendezVous;
import radiocare.model.enums.StatutRendezVous;
import radiocare.util.InputUtil;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.function.Function;

import static radiocare.util.InputUtil.lireValeur;

public class AjouterRendezVousView {

    public RendezVous lireRendezVous() {
        String id = lireValeur("ID rendez-vous", null, Function.identity(), RendezVous::validerIdRdv);
        LocalDate date = lireValeur("Date (AAAA-MM-JJ)", null, InputUtil::parseDate, RendezVous::validerDate);
        LocalTime heureDebut = lireValeur("Heure de debut (HH:MM)", null, InputUtil::parseTime, RendezVous::validerHeureDebut);
        int dureeMinutes = lireValeur("Duree (minutes, 0 = duree de l'examen)", null, Integer::parseInt, RendezVous::validerDureeMinutes);
        String idPatient = lireValeur("ID patient", null, Function.identity(), RendezVous::validerIdPatient);
        String idMedecin = lireValeur("ID medecin", null, Function.identity(), RendezVous::validerIdMedecin);
        String idManip = lireValeur("ID manipulateur", null, Function.identity(), RendezVous::validerIdManip);
        String idSalle = lireValeur("ID salle", null, Function.identity(), RendezVous::validerIdSalle);
        String idExam = lireValeur("ID examen", null, Function.identity(), RendezVous::validerIdExam);

        // statut is forced to PLANIFIE by the service on ajout
        return new RendezVous(date, dureeMinutes, heureDebut, idExam, idManip, idMedecin, idPatient, idSalle, id, StatutRendezVous.PLANIFIE);
    }
}
