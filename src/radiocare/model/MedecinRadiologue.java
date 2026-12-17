package radiocare.model;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import radiocare.model.enums.Specialite;

public class MedecinRadiologue {

    private String idMedecin;

    private String cin;

    private String nom;
    private String prenom;

    private Specialite specialite;

    private double tarifPourcentageActe;

    private List<Creneau> dispoPlanning = new ArrayList<>();

    public MedecinRadiologue() {}

    public MedecinRadiologue(String idMedecin, String cin, String nom, String prenom, Specialite specialite, double tarifPourcentageActe, List<Creneau> dispoPlanning) {
        this.idMedecin = idMedecin;
        this.cin = cin;
        this.nom = nom;
        this.prenom = prenom;
        this.specialite = specialite;
        this.tarifPourcentageActe = tarifPourcentageActe;
        this.dispoPlanning = dispoPlanning == null ? new ArrayList<>() : new ArrayList<>(dispoPlanning);
    }

    public MedecinRadiologue(MedecinRadiologue other) {
        this.idMedecin = other.idMedecin;
        this.cin = other.cin;
        this.nom = other.nom;
        this.prenom = other.prenom;
        this.specialite = other.specialite;
        this.tarifPourcentageActe = other.tarifPourcentageActe;
        this.dispoPlanning = other.dispoPlanning == null
                ? new ArrayList<>()
                : new ArrayList<>(other.dispoPlanning);
    }

    public static String validerIdMedecin(String v) {
        return (v == null || v.isBlank()) ? "ID medecin obligatoire." : null;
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

    public static String validerSpecialite(Specialite v) {
        return (v == null) ? "Specialite obligatoire." : null;
    }

    public static String validerTarifPourcentageActe(Double v) {
        if (v == null) return "Pourcentage par acte obligatoire.";
        if (v < 0 || v > 100) return "Le pourcentage par acte doit etre entre 0 et 100.";
        return null;
    }

    public static String validerCreneau(Creneau c) {
        if (c == null || c.getJour() == null || c.getDebut() == null || c.getFin() == null) {
            return "Creneau incomplet : " + c;
        }
        if (!c.getDebut().isBefore(c.getFin())) {
            return "Creneau invalide (debut apres fin) : " + c;
        }
        return null;
    }

    public static String validerDispoPlanning(List<Creneau> planning) {
        if (planning == null) return "Planning obligatoire.";
        for (Creneau c : planning) {
            String e = validerCreneau(c);
            if (e != null) return e;
        }
        return null;
    }

    public String valider() {
        String e;
        if ((e = validerIdMedecin(idMedecin)) != null) return e;
        if ((e = validerCin(cin)) != null) return e;
        if ((e = validerNom(nom)) != null) return e;
        if ((e = validerPrenom(prenom)) != null) return e;
        if ((e = validerSpecialite(specialite)) != null) return e;
        if ((e = validerTarifPourcentageActe(tarifPourcentageActe)) != null) return e;
        if ((e = validerDispoPlanning(dispoPlanning)) != null) return e;
        return null;
    }

    public boolean estIdentique(MedecinRadiologue other) {
        return other != null
                && Objects.equals(idMedecin, other.idMedecin)
                && Objects.equals(cin, other.cin)
                && Objects.equals(nom, other.nom)
                && Objects.equals(prenom, other.prenom)
                && specialite == other.specialite
                && Double.compare(tarifPourcentageActe, other.tarifPourcentageActe) == 0
                && Objects.equals(dispoPlanning, other.dispoPlanning);
    }

    public String getIdMedecin() {
        return idMedecin;
    }

    public void setIdMedecin(String idMedecin) {
        this.idMedecin = idMedecin;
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

    public Specialite getSpecialite() {
        return specialite;
    }

    public void setSpecialite(Specialite specialite) {
        this.specialite = specialite;
    }

    public double getTarifPourcentageActe() {
        return tarifPourcentageActe;
    }

    public void setTarifPourcentageActe(double tarifPourcentageActe) {
        this.tarifPourcentageActe = tarifPourcentageActe;
    }

    public List<Creneau> getDispoPlanning() {
        return dispoPlanning;
    }

    public void setDispoPlanning(List<Creneau> dispoPlanning) {
        this.dispoPlanning = dispoPlanning;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof MedecinRadiologue that)) return false;
        return Objects.equals(idMedecin, that.idMedecin);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getIdMedecin());
    }

    @Override
    public String toString() {
        return idMedecin + " / " + nom + " " + prenom + " / CIN " + cin
                + " / " + specialite + " / " + tarifPourcentageActe + " %"
                + " / dispo: " + dispoPlanning;
    }
}
