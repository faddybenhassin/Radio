package radiocare.model;

import radiocare.model.enums.CodeResultat;

import java.time.LocalDate;
import java.util.Objects;

public class CompteRenduMedical {
    private String idCompteRendu;
    private String idRdv;
    private LocalDate date;
    private String refOrdonnanceTextuelle;
    private String transcriptionDiagnosticTextuel;
    private CodeResultat codeResultat;

    public CompteRenduMedical() {
    }

    public CompteRenduMedical(CompteRenduMedical other) {
        this.idCompteRendu = other.idCompteRendu;
        this.idRdv = other.idRdv;
        this.date = other.date;
        this.refOrdonnanceTextuelle = other.refOrdonnanceTextuelle;
        this.transcriptionDiagnosticTextuel = other.transcriptionDiagnosticTextuel;
        this.codeResultat = other.codeResultat;
    }

    public CompteRenduMedical(String idCompteRendu, String idRdv, LocalDate date,
                              String refOrdonnanceTextuelle, String transcriptionDiagnosticTextuel,
                              CodeResultat codeResultat) {
        this.idCompteRendu = idCompteRendu;
        this.idRdv = idRdv;
        this.date = date;
        this.refOrdonnanceTextuelle = refOrdonnanceTextuelle;
        this.transcriptionDiagnosticTextuel = transcriptionDiagnosticTextuel;
        this.codeResultat = codeResultat;
    }

    public static String validerIdCompteRendu(String v) {
        return (v == null || v.isBlank()) ? "ID compte rendu obligatoire." : null;
    }

    public static String validerIdRdv(String v) {
        return (v == null || v.isBlank()) ? "ID rendez-vous obligatoire." : null;
    }

    public static String validerDate(LocalDate v) {
        return (v == null) ? "Date obligatoire." : null;
    }

    public static String normaliserRefOrdonnanceTextuelle(String v) {
        if (v == null) return null;
        return v.trim().toUpperCase();
    }

    public static String validerRefOrdonnanceTextuelle(String v) {
        String n = normaliserRefOrdonnanceTextuelle(v);
        if (n == null || n.isBlank()) return "Reference de l'ordonnance obligatoire.";
        if (!n.matches("[A-Z0-9][A-Z0-9/_-]{0,49}")) {
            return "Reference ordonnance invalide (code alphanumerique, ex: ORD-2026-001).";
        }
        return null;
    }

    public static String normaliserTranscriptionDiagnosticTextuel(String v) {
        if (v == null) return null;
        return v.trim();
    }

    public static String validerTranscriptionDiagnosticTextuel(String v) {
        String n = normaliserTranscriptionDiagnosticTextuel(v);
        return (n == null || n.isBlank()) ? "Transcription du diagnostic obligatoire." : null;
    }

    public static String validerCodeResultat(CodeResultat v) {
        return (v == null) ? "Code resultat obligatoire." : null;
    }

    public String valider() {
        String e;
        if ((e = validerIdCompteRendu(idCompteRendu)) != null) return e;
        if ((e = validerIdRdv(idRdv)) != null) return e;
        if ((e = validerDate(date)) != null) return e;
        if ((e = validerRefOrdonnanceTextuelle(refOrdonnanceTextuelle)) != null) return e;
        if ((e = validerTranscriptionDiagnosticTextuel(transcriptionDiagnosticTextuel)) != null) return e;
        if ((e = validerCodeResultat(codeResultat)) != null) return e;
        return null;
    }

    public boolean estIdentique(CompteRenduMedical other) {
        return other != null
                && Objects.equals(idCompteRendu, other.idCompteRendu)
                && Objects.equals(idRdv, other.idRdv)
                && Objects.equals(date, other.date)
                && Objects.equals(normaliserRefOrdonnanceTextuelle(refOrdonnanceTextuelle), normaliserRefOrdonnanceTextuelle(other.refOrdonnanceTextuelle))
                && Objects.equals(normaliserTranscriptionDiagnosticTextuel(transcriptionDiagnosticTextuel), normaliserTranscriptionDiagnosticTextuel(other.transcriptionDiagnosticTextuel))
                && codeResultat == other.codeResultat;
    }

    public String getIdCompteRendu() {
        return idCompteRendu;
    }

    public void setIdCompteRendu(String idCompteRendu) {
        this.idCompteRendu = idCompteRendu;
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

    public String getRefOrdonnanceTextuelle() {
        return refOrdonnanceTextuelle;
    }

    public void setRefOrdonnanceTextuelle(String refOrdonnanceTextuelle) {
        this.refOrdonnanceTextuelle = refOrdonnanceTextuelle;
    }

    public String getTranscriptionDiagnosticTextuel() {
        return transcriptionDiagnosticTextuel;
    }

    public void setTranscriptionDiagnosticTextuel(String transcriptionDiagnosticTextuel) {
        this.transcriptionDiagnosticTextuel = transcriptionDiagnosticTextuel;
    }

    public CodeResultat getCodeResultat() {
        return codeResultat;
    }

    public void setCodeResultat(CodeResultat codeResultat) {
        this.codeResultat = codeResultat;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof CompteRenduMedical that)) return false;
        return Objects.equals(idCompteRendu, that.idCompteRendu);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getIdCompteRendu());
    }

    @Override
    public String toString() {
        return idCompteRendu + " / RDV " + idRdv + " / " + date + " / " + codeResultat
                + " / ordonnance: " + refOrdonnanceTextuelle
                + " / diagnostic: " + transcriptionDiagnosticTextuel;
    }
}
