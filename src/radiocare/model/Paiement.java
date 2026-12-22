package radiocare.model;

import radiocare.model.enums.ModePaiement;

import java.time.LocalDate;
import java.util.Objects;

public class Paiement {
    private String idPaiement;
    private String numFacture;
    private LocalDate datePaiement;
    private double montantRecu;
    private ModePaiement modePaiement;
    private String referenceTextuellePreuve;

    public Paiement() {
    }

    public Paiement(Paiement other) {
        this.idPaiement = other.idPaiement;
        this.numFacture = other.numFacture;
        this.datePaiement = other.datePaiement;
        this.montantRecu = other.montantRecu;
        this.modePaiement = other.modePaiement;
        this.referenceTextuellePreuve = other.referenceTextuellePreuve;
    }

    public Paiement(String idPaiement, String numFacture, LocalDate datePaiement,
                    double montantRecu, ModePaiement modePaiement, String referenceTextuellePreuve) {
        this.idPaiement = idPaiement;
        this.numFacture = numFacture;
        this.datePaiement = datePaiement;
        this.montantRecu = montantRecu;
        this.modePaiement = modePaiement;
        this.referenceTextuellePreuve = referenceTextuellePreuve;
    }

    public static String validerIdPaiement(String v) {
        return (v == null || v.isBlank()) ? "ID paiement obligatoire." : null;
    }

    public static String validerNumFacture(String v) {
        return (v == null || v.isBlank()) ? "Numero de facture obligatoire." : null;
    }

    public static String validerDatePaiement(LocalDate v) {
        if (v == null) return "Date de paiement obligatoire.";
        if (v.isAfter(LocalDate.now())) return "La date de paiement ne peut pas etre dans le futur.";
        return null;
    }

    public static String validerMontantRecu(Double v) {
        if (v == null) return "Montant recu obligatoire.";
        if (v <= 0) return "Le montant recu doit etre superieur a 0.";
        return null;
    }

    public static String validerModePaiement(ModePaiement v) {
        return (v == null) ? "Mode de paiement obligatoire." : null;
    }

    public static String normaliserReferenceTextuellePreuve(String v) {
        if (v == null) return null;
        return v.trim().toUpperCase();
    }

    public static String validerReferenceTextuellePreuve(String v) {
        String n = normaliserReferenceTextuellePreuve(v);
        if (n == null || n.isBlank()) return "Reference de la preuve de paiement obligatoire.";
        if (!n.matches("[A-Z0-9][A-Z0-9/_-]{0,49}")) {
            return "Reference preuve invalide (code alphanumerique, ex: REC-2026-001).";
        }
        return null;
    }

    public String valider() {
        String e;
        if ((e = validerIdPaiement(idPaiement)) != null) return e;
        if ((e = validerNumFacture(numFacture)) != null) return e;
        if ((e = validerDatePaiement(datePaiement)) != null) return e;
        if ((e = validerMontantRecu(montantRecu)) != null) return e;
        if ((e = validerModePaiement(modePaiement)) != null) return e;
        if ((e = validerReferenceTextuellePreuve(normaliserReferenceTextuellePreuve(referenceTextuellePreuve))) != null) return e;
        return null;
    }

    public boolean estIdentique(Paiement other) {
        return other != null
                && Objects.equals(idPaiement, other.idPaiement)
                && Objects.equals(numFacture, other.numFacture)
                && Objects.equals(datePaiement, other.datePaiement)
                && Double.compare(montantRecu, other.montantRecu) == 0
                && modePaiement == other.modePaiement
                && Objects.equals(referenceTextuellePreuve, other.referenceTextuellePreuve);
    }

    public String getIdPaiement() {
        return idPaiement;
    }

    public void setIdPaiement(String idPaiement) {
        this.idPaiement = idPaiement;
    }

    public String getNumFacture() {
        return numFacture;
    }

    public void setNumFacture(String numFacture) {
        this.numFacture = numFacture;
    }

    public LocalDate getDatePaiement() {
        return datePaiement;
    }

    public void setDatePaiement(LocalDate datePaiement) {
        this.datePaiement = datePaiement;
    }

    public double getMontantRecu() {
        return montantRecu;
    }

    public void setMontantRecu(double montantRecu) {
        this.montantRecu = montantRecu;
    }

    public ModePaiement getModePaiement() {
        return modePaiement;
    }

    public void setModePaiement(ModePaiement modePaiement) {
        this.modePaiement = modePaiement;
    }

    public String getReferenceTextuellePreuve() {
        return referenceTextuellePreuve;
    }

    public void setReferenceTextuellePreuve(String referenceTextuellePreuve) {
        this.referenceTextuellePreuve = referenceTextuellePreuve;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Paiement paiement)) return false;
        return Objects.equals(idPaiement, paiement.idPaiement);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getIdPaiement());
    }

    @Override
    public String toString() {
        return idPaiement + " / facture " + numFacture + " / " + datePaiement
                + " / " + String.format("%.2f DT", montantRecu)
                + " / " + modePaiement + " / preuve: " + referenceTextuellePreuve;
    }
}
