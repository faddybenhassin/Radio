package radiocare.model;

import radiocare.model.enums.StatutEquipement;
import radiocare.model.enums.TypeEquipement;

import java.util.Objects;

public class EquipementImagerie {
    private String idEquipement;
    private TypeEquipement type;
    private String marque;
    private double heuresCumules;
    private double heuresRestantMaintenance;
    private double seuilAlerteMaintenance;
    private StatutEquipement statut;
    private String referenceJustificatifMaintenance;
    private String facturePieceRechange;

    public EquipementImagerie() {}

    public EquipementImagerie(String idEquipement, TypeEquipement type, String marque, double heuresCumules,
                              double heuresRestantMaintenance, double seuilAlerteMaintenance, StatutEquipement statut,
                              String referenceJustificatifMaintenance, String facturePieceRechange) {
        this.idEquipement = idEquipement;
        this.type = type;
        this.marque = marque;
        this.heuresCumules = heuresCumules;
        this.heuresRestantMaintenance = heuresRestantMaintenance;
        this.seuilAlerteMaintenance = seuilAlerteMaintenance;
        this.statut = statut;
        this.referenceJustificatifMaintenance = referenceJustificatifMaintenance;
        this.facturePieceRechange = facturePieceRechange;
    }

    public EquipementImagerie(EquipementImagerie other) {
        this.idEquipement = other.idEquipement;
        this.type = other.type;
        this.marque = other.marque;
        this.heuresCumules = other.heuresCumules;
        this.heuresRestantMaintenance = other.heuresRestantMaintenance;
        this.seuilAlerteMaintenance = other.seuilAlerteMaintenance;
        this.statut = other.statut;
        this.referenceJustificatifMaintenance = other.referenceJustificatifMaintenance;
        this.facturePieceRechange = other.facturePieceRechange;
    }

    public static String validerIdEquipement(String v) {
        return (v == null || v.isBlank()) ? "ID equipement obligatoire." : null;
    }

    public static String validerType(TypeEquipement v) {
        return (v == null) ? "Type d'equipement obligatoire." : null;
    }

    public static String validerMarque(String v) {
        return (v == null || v.isBlank()) ? "Marque obligatoire." : null;
    }

    public static String validerHeuresCumules(Double v) {
        if (v == null) return "Heures cumulees obligatoires.";
        if (v < 0) return "Les heures cumulees ne peuvent pas etre negatives.";
        return null;
    }

    public static String validerHeuresRestantMaintenance(Double v) {
        if (v == null) return "Heures restantes avant maintenance obligatoires.";
        if (v < 0) return "Les heures restantes avant maintenance ne peuvent pas etre negatives.";
        return null;
    }

    public static String validerSeuilAlerteMaintenance(Double v) {
        if (v == null) return "Seuil d'alerte maintenance obligatoire.";
        if (v <= 0) return "Le seuil d'alerte doit etre superieur a 0.";
        return null;
    }

    public static String validerStatut(StatutEquipement v) {
        return (v == null) ? "Statut obligatoire." : null;
    }

    public String valider() {
        String e;
        if ((e = validerIdEquipement(idEquipement)) != null) return e;
        if ((e = validerType(type)) != null) return e;
        if ((e = validerMarque(marque)) != null) return e;
        if ((e = validerHeuresCumules(heuresCumules)) != null) return e;
        if ((e = validerHeuresRestantMaintenance(heuresRestantMaintenance)) != null) return e;
        if ((e = validerSeuilAlerteMaintenance(seuilAlerteMaintenance)) != null) return e;
        if ((e = validerStatut(statut)) != null) return e;
        return null;
    }

    public boolean estAlerteMaintenance() {
        return statut != StatutEquipement.EN_MAINTENANCE
                && heuresRestantMaintenance <= seuilAlerteMaintenance;
    }

    public boolean estIdentique(EquipementImagerie other) {
        return other != null
                && Objects.equals(idEquipement, other.idEquipement)
                && type == other.type
                && Objects.equals(marque, other.marque)
                && Double.compare(heuresCumules, other.heuresCumules) == 0
                && Double.compare(heuresRestantMaintenance, other.heuresRestantMaintenance) == 0
                && Double.compare(seuilAlerteMaintenance, other.seuilAlerteMaintenance) == 0
                && statut == other.statut
                && Objects.equals(referenceJustificatifMaintenance, other.referenceJustificatifMaintenance)
                && Objects.equals(facturePieceRechange, other.facturePieceRechange);
    }

    public String getIdEquipement() {
        return idEquipement;
    }

    public void setIdEquipement(String idEquipement) {
        this.idEquipement = idEquipement;
    }

    public TypeEquipement getType() {
        return type;
    }

    public void setType(TypeEquipement type) {
        this.type = type;
    }

    public String getMarque() {
        return marque;
    }

    public void setMarque(String marque) {
        this.marque = marque;
    }

    public double getHeuresCumules() {
        return heuresCumules;
    }

    public void setHeuresCumules(double heuresCumules) {
        this.heuresCumules = heuresCumules;
    }

    public double getHeuresRestantMaintenance() {
        return heuresRestantMaintenance;
    }

    public void setHeuresRestantMaintenance(double heuresRestantMaintenance) {
        this.heuresRestantMaintenance = heuresRestantMaintenance;
    }

    public double getSeuilAlerteMaintenance() {
        return seuilAlerteMaintenance;
    }

    public void setSeuilAlerteMaintenance(double seuilAlerteMaintenance) {
        this.seuilAlerteMaintenance = seuilAlerteMaintenance;
    }

    public StatutEquipement getStatut() {
        return statut;
    }

    public void setStatut(StatutEquipement statut) {
        this.statut = statut;
    }

    public String getReferenceJustificatifMaintenance() {
        return referenceJustificatifMaintenance;
    }

    public void setReferenceJustificatifMaintenance(String referenceJustificatifMaintenance) {
        this.referenceJustificatifMaintenance = referenceJustificatifMaintenance;
    }

    public String getFacturePieceRechange() {
        return facturePieceRechange;
    }

    public void setFacturePieceRechange(String facturePieceRechange) {
        this.facturePieceRechange = facturePieceRechange;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof EquipementImagerie that)) return false;
        return Objects.equals(idEquipement, that.idEquipement);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getIdEquipement());
    }

    @Override
    public String toString() {
        return idEquipement + " / " + type + " / " + marque
                + " / cumul: " + heuresCumules + " h"
                + " / avant maintenance: " + heuresRestantMaintenance + " h"
                + " / seuil alerte: " + seuilAlerteMaintenance + " h"
                + " / " + statut
                + " / justificatif: " + (referenceJustificatifMaintenance == null ? "-" : referenceJustificatifMaintenance)
                + " / facture pieces: " + (facturePieceRechange == null ? "-" : facturePieceRechange);
    }
}
