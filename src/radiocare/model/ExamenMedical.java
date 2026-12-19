package radiocare.model;

import radiocare.model.enums.LibelleExamen;

import java.util.Objects;

public class ExamenMedical {
    private String idExamen;

    private String codeActe;

    private LibelleExamen libelle;

    private int dureeEstimeeMinutes;

    private double tarifHt;

    public ExamenMedical() {}

    public ExamenMedical(ExamenMedical other) {
        this.idExamen = other.idExamen;
        this.codeActe = other.codeActe;
        this.libelle = other.libelle;
        this.dureeEstimeeMinutes = other.dureeEstimeeMinutes;
        this.tarifHt = other.tarifHt;
    }

    public ExamenMedical(String idExamen, String codeActe, LibelleExamen libelle, int dureeEstimeeMinutes, double tarifHt) {
        this.idExamen = idExamen;
        this.codeActe = codeActe;
        this.libelle = libelle;
        this.dureeEstimeeMinutes = dureeEstimeeMinutes;
        this.tarifHt = tarifHt;
    }

    public static String validerIdExamen(String v) {
        return (v == null || v.isBlank()) ? "ID examen obligatoire." : null;
    }

    public static String validerCodeActe(String v) {
        return (v == null || v.isBlank()) ? "Code acte obligatoire." : null;
    }

    public static String validerLibelle(LibelleExamen v) {
        return (v == null) ? "Libelle obligatoire." : null;
    }

    public static String validerDureeEstimeeMinutes(Integer v) {
        if (v == null) return "Duree estimee obligatoire.";
        if (v <= 0) return "La duree estimee doit etre superieure a 0.";
        return null;
    }

    public static String validerTarifHt(Double v) {
        if (v == null) return "Tarif HT obligatoire.";
        if (v < 0) return "Le tarif HT ne peut pas etre negatif.";
        return null;
    }

    public String valider() {
        String e;
        if ((e = validerIdExamen(idExamen)) != null) return e;
        if ((e = validerCodeActe(codeActe)) != null) return e;
        if ((e = validerLibelle(libelle)) != null) return e;
        if ((e = validerDureeEstimeeMinutes(dureeEstimeeMinutes)) != null) return e;
        if ((e = validerTarifHt(tarifHt)) != null) return e;
        return null;
    }

    public boolean estIdentique(ExamenMedical other) {
        return other != null
                && Objects.equals(idExamen, other.idExamen)
                && Objects.equals(codeActe, other.codeActe)
                && libelle == other.libelle
                && dureeEstimeeMinutes == other.dureeEstimeeMinutes
                && Double.compare(tarifHt, other.tarifHt) == 0;
    }

    public String getIdExamen() {
        return idExamen;
    }

    public void setIdExamen(String idExamen) {
        this.idExamen = idExamen;
    }

    public String getCodeActe() {
        return codeActe;
    }

    public void setCodeActe(String codeActe) {
        this.codeActe = codeActe;
    }

    public LibelleExamen getLibelle() {
        return libelle;
    }

    public void setLibelle(LibelleExamen libelle) {
        this.libelle = libelle;
    }

    public int getDureeEstimeeMinutes() {
        return dureeEstimeeMinutes;
    }

    public void setDureeEstimeeMinutes(int dureeEstimeeMinutes) {
        this.dureeEstimeeMinutes = dureeEstimeeMinutes;
    }

    public double getTarifHt() {
        return tarifHt;
    }

    public void setTarifHt(double tarifHt) {
        this.tarifHt = tarifHt;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ExamenMedical that)) return false;
        return Objects.equals(idExamen, that.idExamen);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getIdExamen());
    }

    @Override
    public String toString() {
        return idExamen + " / " + codeActe + " / " + (libelle == null ? null : libelle.getLabel())
                + " / " + dureeEstimeeMinutes + " min"
                + " / " + String.format("%.2f DT/HT", tarifHt);
    }
}
