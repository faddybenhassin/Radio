package radiocare.model;

import radiocare.model.enums.Habilitation;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class ManipulateurRadio {

    private String idManip;

    private String cin;

    private String nom;
    private String prenom;

    private Set<Habilitation> habilitations = new HashSet<>();

    private double tarifHoraire;

    private double heuresGarde;

    private boolean statutDispo;

    public ManipulateurRadio() {}

    public ManipulateurRadio(ManipulateurRadio other) {
        this.idManip = other.idManip;
        this.cin = other.cin;
        this.nom = other.nom;
        this.prenom = other.prenom;
        this.habilitations = other.habilitations == null
                ? new HashSet<>()
                : new HashSet<>(other.habilitations);
        this.tarifHoraire = other.tarifHoraire;
        this.heuresGarde = other.heuresGarde;
        this.statutDispo = other.statutDispo;
    }

    public ManipulateurRadio(String idManip, String cin, String nom, String prenom,
                             Set<Habilitation> habilitations, double tarifHoraire,
                             double heuresGarde, boolean statutDispo) {
        this.idManip = idManip;
        this.cin = cin;
        this.nom = nom;
        this.prenom = prenom;
        this.habilitations = habilitations == null ? new HashSet<>() : new HashSet<>(habilitations);
        this.tarifHoraire = tarifHoraire;
        this.heuresGarde = heuresGarde;
        this.statutDispo = statutDispo;
    }

    public static String validerIdManip(String v) {
        return (v == null || v.isBlank()) ? "ID manipulateur obligatoire." : null;
    }

    public static String validerCin(String v) {
        if (v == null || v.isBlank()) return "CIN obligatoire.";
        return v.matches("\\d{8}") ? null : "CIN doit contenir exactement 8 chiffres.";
    }

    public static String validerNom(String v) {
        return (v == null || v.isBlank()) ? "Nom obligatoire." : null;
    }

    public static String validerPrenom(String v) {
        return (v == null || v.isBlank()) ? "Prenom obligatoire." : null;
    }

    public static String validerHabilitations(Set<Habilitation> v) {
        return (v == null || v.isEmpty()) ? "Au moins une habilitation est obligatoire." : null;
    }

    public static String validerTarifHoraire(Double v) {
        if (v == null) return "Tarif horaire obligatoire.";
        if (v < 0) return "Le tarif horaire ne peut pas etre negatif.";
        return null;
    }

    public static String validerHeuresGarde(Double v) {
        if (v == null) return "Heures de garde obligatoires.";
        if (v < 0) return "Les heures de garde ne peuvent pas etre negatives.";
        return null;
    }

    public String valider() {
        String e;
        if ((e = validerIdManip(idManip)) != null) return e;
        if ((e = validerCin(cin)) != null) return e;
        if ((e = validerNom(nom)) != null) return e;
        if ((e = validerPrenom(prenom)) != null) return e;
        if ((e = validerHabilitations(habilitations)) != null) return e;
        if ((e = validerTarifHoraire(tarifHoraire)) != null) return e;
        if ((e = validerHeuresGarde(heuresGarde)) != null) return e;
        return null;
    }

    public boolean estIdentique(ManipulateurRadio other) {
        return other != null
                && Objects.equals(idManip, other.idManip)
                && Objects.equals(cin, other.cin)
                && Objects.equals(nom, other.nom)
                && Objects.equals(prenom, other.prenom)
                && Objects.equals(habilitations, other.habilitations)
                && Double.compare(tarifHoraire, other.tarifHoraire) == 0
                && Double.compare(heuresGarde, other.heuresGarde) == 0
                && statutDispo == other.statutDispo;
    }

    public String getIdManip() {
        return idManip;
    }

    public void setIdManip(String idManip) {
        this.idManip = idManip;
    }

    public String getCin() {
        return cin;
    }

    public void setCin(String cin) {
        this.cin = cin;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public Set<Habilitation> getHabilitations() {
        return habilitations;
    }

    public void setHabilitations(Set<Habilitation> habilitations) {
        this.habilitations = habilitations;
    }

    public double getTarifHoraire() {
        return tarifHoraire;
    }

    public void setTarifHoraire(double tarifHoraire) {
        this.tarifHoraire = tarifHoraire;
    }

    public double getHeuresGarde() {
        return heuresGarde;
    }

    public void setHeuresGarde(double heuresGarde) {
        this.heuresGarde = heuresGarde;
    }

    public boolean isStatutDispo() {
        return statutDispo;
    }

    public void setStatutDispo(boolean statutDispo) {
        this.statutDispo = statutDispo;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof ManipulateurRadio that)) return false;
        return Objects.equals(idManip, that.idManip);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getIdManip());
    }

    @Override
    public String toString() {
        return idManip + " / " + nom + " " + prenom + " / CIN " + cin
                + " / " + habilitations
                + " / " + String.format("%.2f DT/h", tarifHoraire)
                + " / garde: " + heuresGarde + " h"
                + " / " + (statutDispo ? "disponible" : "indisponible");
    }
}
