package radiocare.view.RendezVous;

import radiocare.model.RendezVous;
import radiocare.model.enums.StatutRendezVous;
import radiocare.util.InputUtil;

import java.util.function.Function;

import static radiocare.util.InputUtil.lireEnumOptionnel;
import static radiocare.util.InputUtil.lireString;
import static radiocare.util.InputUtil.lireValeur;

public class ModifierRendezVousView {

    public String lireId() {
        return lireString("id du rendez-vous a modifier: ");
    }

    public RendezVous modifierRendezVous(RendezVous original) {
        RendezVous r = new RendezVous(original);
        System.out.println("taper ENTRER pour passer");

        r.setDate(lireValeur("Date (AAAA-MM-JJ)", r.getDate(), InputUtil::parseDate, RendezVous::validerDate));
        r.setHeureDebut(lireValeur("Heure de debut (HH:MM)", r.getHeureDebut(), InputUtil::parseTime, RendezVous::validerHeureDebut));
        r.setDureeMinutes(lireValeur("Duree (minutes, 0 = duree de l'examen)", r.getDureeMinutes(), Integer::parseInt, RendezVous::validerDureeMinutes));
        r.setIdPatient(lireValeur("ID patient", r.getIdPatient(), Function.identity(), RendezVous::validerIdPatient));
        r.setIdMedecin(lireValeur("ID medecin", r.getIdMedecin(), Function.identity(), RendezVous::validerIdMedecin));
        r.setIdManip(lireValeur("ID manipulateur", r.getIdManip(), Function.identity(), RendezVous::validerIdManip));
        r.setIdSalle(lireValeur("ID salle", r.getIdSalle(), Function.identity(), RendezVous::validerIdSalle));
        r.setIdExam(lireValeur("ID examen", r.getIdExam(), Function.identity(), RendezVous::validerIdExam));
        r.setStatut(lireEnumOptionnel("Statut", r.getStatut(), StatutRendezVous.class));

        return r;
    }
}
