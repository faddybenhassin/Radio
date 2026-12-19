package radiocare.model;

import radiocare.model.enums.StatutPaiement;

import java.util.Objects;

public class FactureMedicale {
    private String numFacture;
    private String idPatient;
    private String idRdv;
    private double montantHt;
    private final double tauxTva = 0.19;
    private double montantTtc;
    private double partAssurance;
    private double partPatient;
    private StatutPaiement statutPaiement;

    public FactureMedicale() {
    }

    public FactureMedicale(FactureMedicale other) {
        this.numFacture = other.numFacture;
        this.idPatient = other.idPatient;
        this.idRdv = other.idRdv;
        this.montantHt = other.montantHt;
        this.montantTtc = other.montantTtc;
        this.partAssurance = other.partAssurance;
        this.partPatient = other.partPatient;
        this.statutPaiement = other.statutPaiement;
    }

    public FactureMedicale(String numFacture, String idPatient, String idRdv, double montantHt,
                           double montantTtc, double partAssurance, double partPatient,
                           StatutPaiement statutPaiement) {
        this.numFacture = numFacture;
        this.idPatient = idPatient;
        this.idRdv = idRdv;
        this.montantHt = montantHt;
        this.montantTtc = montantTtc;
        this.partAssurance = partAssurance;
        this.partPatient = partPatient;
        this.statutPaiement = statutPaiement;
    }

    public static String validerNumFacture(String v) {
        return (v == null || v.isBlank()) ? "Numero de facture obligatoire." : null;
    }

    public static String validerIdPatient(String v) {
        return (v == null || v.isBlank()) ? "ID patient obligatoire." : null;
    }

    public static String validerIdRdv(String v) {
        return (v == null || v.isBlank()) ? "ID rendez-vous obligatoire." : null;
    }

    public static String validerMontantHt(Double v) {
        if (v == null) return "Montant HT obligatoire.";
        if (v < 0) return "Le montant HT ne peut pas etre negatif.";
        return null;
    }

    public static String validerPartAssurance(Double v) {
        if (v == null) return "Part assurance obligatoire.";
        if (v < 0) return "La part assurance ne peut pas etre negative.";
        return null;
    }

    public static String validerStatutPaiement(StatutPaiement v) {
        return (v == null) ? "Statut de paiement obligatoire." : null;
    }

    public String valider() {
        String e;
        if ((e = validerNumFacture(numFacture)) != null) return e;
        if ((e = validerIdPatient(idPatient)) != null) return e;
        if ((e = validerIdRdv(idRdv)) != null) return e;
        if ((e = validerMontantHt(montantHt)) != null) return e;
        if ((e = validerPartAssurance(partAssurance)) != null) return e;
        if ((e = validerStatutPaiement(statutPaiement)) != null) return e;
        return null;
    }

    public boolean estIdentique(FactureMedicale other) {
        return other != null
                && Objects.equals(numFacture, other.numFacture)
                && Objects.equals(idPatient, other.idPatient)
                && Objects.equals(idRdv, other.idRdv)
                && Double.compare(montantHt, other.montantHt) == 0
                && Double.compare(montantTtc, other.montantTtc) == 0
                && Double.compare(partAssurance, other.partAssurance) == 0
                && Double.compare(partPatient, other.partPatient) == 0
                && statutPaiement == other.statutPaiement;
    }

    public String getNumFacture() {
        return numFacture;
    }

    public void setNumFacture(String numFacture) {
        this.numFacture = numFacture;
    }

    public String getIdPatient() {
        return idPatient;
    }

    public void setIdPatient(String idPatient) {
        this.idPatient = idPatient;
    }

    public String getIdRdv() {
        return idRdv;
    }

    public void setIdRdv(String idRdv) {
        this.idRdv = idRdv;
    }

    public double getMontantHt() {
        return montantHt;
    }

    public void setMontantHt(double montantHt) {
        this.montantHt = montantHt;
    }

    public double getTauxTva() {
        return tauxTva;
    }

    public double getMontantTtc() {
        return montantTtc;
    }

    public void setMontantTtc(double montantTtc) {
        this.montantTtc = montantTtc;
    }

    public double getPartAssurance() {
        return partAssurance;
    }

    public void setPartAssurance(double partAssurance) {
        this.partAssurance = partAssurance;
    }

    public double getPartPatient() {
        return partPatient;
    }

    public void setPartPatient(double partPatient) {
        this.partPatient = partPatient;
    }

    public StatutPaiement getStatutPaiement() {
        return statutPaiement;
    }

    public void setStatutPaiement(StatutPaiement statutPaiement) {
        this.statutPaiement = statutPaiement;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof FactureMedicale that)) return false;
        return Objects.equals(numFacture, that.numFacture);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getNumFacture());
    }

    @Override
    public String toString() {
        return numFacture + " / patient " + idPatient + " / RDV " + idRdv
                + " / " + String.format("HT %.2f DT", montantHt)
                + " / " + String.format("TTC %.2f DT", montantTtc)
                + " / " + String.format("assurance %.2f DT", partAssurance)
                + " / " + String.format("patient %.2f DT", partPatient)
                + " / " + statutPaiement;
    }
}
