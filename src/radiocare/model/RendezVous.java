package radiocare.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;
import radiocare.model.enums.StatutRendezVous;

public class RendezVous {

    private String idRdv;

    private LocalDate date;

    private LocalTime heureDebut;

    private int dureeMinutes;

    private String idPatient;
    private String idMedecin;
    private String idManip;
    private String idSalle;
    private String idExam;

    private StatutRendezVous statut;

    public RendezVous() {}

    public RendezVous(RendezVous other) {
        this.idRdv = other.idRdv;
        this.date = other.date;
        this.heureDebut = other.heureDebut;
        this.dureeMinutes = other.dureeMinutes;
        this.idPatient = other.idPatient;
        this.idMedecin = other.idMedecin;
        this.idManip = other.idManip;
        this.idSalle = other.idSalle;
        this.idExam = other.idExam;
        this.statut = other.statut;
    }

    public RendezVous(LocalDate date, int dureeMinutes, LocalTime heureDebut, String idExam, String idManip,
                      String idMedecin, String idPatient, String idSalle, String idRdv, StatutRendezVous statut) {
        this.date = date;
        this.dureeMinutes = dureeMinutes;
        this.heureDebut = heureDebut;
        this.idExam = idExam;
        this.idManip = idManip;
        this.idMedecin = idMedecin;
        this.idPatient = idPatient;
        this.idSalle = idSalle;
        this.idRdv = idRdv;
        this.statut = statut;
    }

    public static String validerIdRdv(String v) {
        return (v == null || v.isBlank()) ? "ID rendez-vous obligatoire." : null;
    }

    public static String validerDate(LocalDate v) {
        return (v == null) ? "Date obligatoire." : null;
    }

    public static String validerHeureDebut(LocalTime v) {
        return (v == null) ? "Heure de debut obligatoire." : null;
    }

    public static String validerDureeMinutes(Integer v) {
        if (v == null) return "Duree obligatoire.";
        if (v < 0) return "La duree ne peut pas etre negative.";
        return null; // 0 = utiliser la duree estimee de l'examen
    }

    public static String validerIdPatient(String v) {
        return (v == null || v.isBlank()) ? "ID patient obligatoire." : null;
    }

    public static String validerIdMedecin(String v) {
        return (v == null || v.isBlank()) ? "ID medecin obligatoire." : null;
    }

    public static String validerIdManip(String v) {
        return (v == null || v.isBlank()) ? "ID manipulateur obligatoire." : null;
    }

    public static String validerIdSalle(String v) {
        return (v == null || v.isBlank()) ? "ID salle obligatoire." : null;
    }

    public static String validerIdExam(String v) {
        return (v == null || v.isBlank()) ? "ID examen obligatoire." : null;
    }

    public static String validerStatut(StatutRendezVous v) {
        return (v == null) ? "Statut obligatoire." : null;
    }

    public String valider() {
        String e;
        if ((e = validerIdRdv(idRdv)) != null) return e;
        if ((e = validerDate(date)) != null) return e;
        if ((e = validerHeureDebut(heureDebut)) != null) return e;
        if ((e = validerDureeMinutes(dureeMinutes)) != null) return e;
        if ((e = validerIdPatient(idPatient)) != null) return e;
        if ((e = validerIdMedecin(idMedecin)) != null) return e;
        if ((e = validerIdManip(idManip)) != null) return e;
        if ((e = validerIdSalle(idSalle)) != null) return e;
        if ((e = validerIdExam(idExam)) != null) return e;
        if ((e = validerStatut(statut)) != null) return e;
        return null;
    }

    public boolean estIdentique(RendezVous other) {
        return other != null
                && Objects.equals(idRdv, other.idRdv)
                && Objects.equals(date, other.date)
                && Objects.equals(heureDebut, other.heureDebut)
                && dureeMinutes == other.dureeMinutes
                && Objects.equals(idPatient, other.idPatient)
                && Objects.equals(idMedecin, other.idMedecin)
                && Objects.equals(idManip, other.idManip)
                && Objects.equals(idSalle, other.idSalle)
                && Objects.equals(idExam, other.idExam)
                && statut == other.statut;
    }

    public String getIdRdv() {
        return idRdv;
    }

    public void setIdRdv(String idRdv) {
        this.idRdv = idRdv;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalTime getHeureDebut() {
        return heureDebut;
    }

    public void setHeureDebut(LocalTime heureDebut) {
        this.heureDebut = heureDebut;
    }

    public int getDureeMinutes() {
        return dureeMinutes;
    }

    public void setDureeMinutes(int dureeMinutes) {
        this.dureeMinutes = dureeMinutes;
    }

    public String getIdPatient() {
        return idPatient;
    }

    public void setIdPatient(String idPatient) {
        this.idPatient = idPatient;
    }

    public String getIdMedecin() {
        return idMedecin;
    }

    public void setIdMedecin(String idMedecin) {
        this.idMedecin = idMedecin;
    }

    public String getIdManip() {
        return idManip;
    }

    public void setIdManip(String idManip) {
        this.idManip = idManip;
    }

    public String getIdSalle() {
        return idSalle;
    }

    public void setIdSalle(String idSalle) {
        this.idSalle = idSalle;
    }

    public String getIdExam() {
        return idExam;
    }

    public void setIdExam(String idExam) {
        this.idExam = idExam;
    }

    public StatutRendezVous getStatut() {
        return statut;
    }

    public void setStatut(StatutRendezVous statut) {
        this.statut = statut;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof RendezVous that)) return false;
        return Objects.equals(idRdv, that.idRdv);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getIdRdv());
    }

    @Override
    public String toString() {
        return idRdv + " / " + date + " " + heureDebut + " (" + dureeMinutes + " min)"
                + " / patient " + idPatient + " / examen " + idExam + " / salle " + idSalle
                + " / medecin " + idMedecin + " / manip " + idManip
                + " / " + statut;
    }
}
