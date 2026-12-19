package radiocare.model;

import java.util.Objects;
import radiocare.model.enums.TypeEquipement;

public class SalleRadiologie {
    private String idSalle;

    private String nom;

    private int numeroEtage;

    // note: i feel typeSalle is redundant i might delete it later if not needed
    private TypeEquipement typeSalle;

    private String equipementAttribueId;

    private String normeBlindagePlomb;

    private boolean statutDispo;

    public SalleRadiologie() {}

    public SalleRadiologie(SalleRadiologie other) {
        this.idSalle = other.idSalle;
        this.nom = other.nom;
        this.numeroEtage = other.numeroEtage;
        this.typeSalle = other.typeSalle;
        this.equipementAttribueId = other.equipementAttribueId;
        this.normeBlindagePlomb = other.normeBlindagePlomb;
        this.statutDispo = other.statutDispo;
    }

    public SalleRadiologie(String idSalle, String nom, int numeroEtage, TypeEquipement typeSalle,
                           String equipementAttribueId, String normeBlindagePlomb, boolean statutDispo) {
        this.idSalle = idSalle;
        this.nom = nom;
        this.numeroEtage = numeroEtage;
        this.typeSalle = typeSalle;
        this.equipementAttribueId = equipementAttribueId;
        this.normeBlindagePlomb = normeBlindagePlomb;
        this.statutDispo = statutDispo;
    }

    public static String validerIdSalle(String v) {
        return (v == null || v.isBlank()) ? "ID salle obligatoire." : null;
    }

    public static String validerNom(String v) {
        return (v == null || v.isBlank()) ? "Nom de salle obligatoire." : null;
    }

    public static String validerNumeroEtage(Integer v) {
        if (v == null) return "Numero d'etage obligatoire.";
        if (v < 0) return "Le numero d'etage ne peut pas etre negatif.";
        return null;
    }

    public static String validerTypeSalle(TypeEquipement v) {
        return (v == null) ? "Type de salle obligatoire." : null;
    }

    public static String validerNormeBlindagePlomb(String v) {
        return (v == null || v.isBlank()) ? "Norme de blindage plomb obligatoire." : null;
    }

    public String valider() {
        String e;
        if ((e = validerIdSalle(idSalle)) != null) return e;
        if ((e = validerNom(nom)) != null) return e;
        if ((e = validerNumeroEtage(numeroEtage)) != null) return e;
        if ((e = validerTypeSalle(typeSalle)) != null) return e;
        if ((e = validerNormeBlindagePlomb(normeBlindagePlomb)) != null) return e;
        return null;
    }

    public boolean estIdentique(SalleRadiologie other) {
        return other != null
                && Objects.equals(idSalle, other.idSalle)
                && Objects.equals(nom, other.nom)
                && numeroEtage == other.numeroEtage
                && typeSalle == other.typeSalle
                && Objects.equals(equipementAttribueId, other.equipementAttribueId)
                && Objects.equals(normeBlindagePlomb, other.normeBlindagePlomb)
                && statutDispo == other.statutDispo;
    }

    public String getIdSalle() {
        return idSalle;
    }

    public void setIdSalle(String idSalle) {
        this.idSalle = idSalle;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getNumeroEtage() {
        return numeroEtage;
    }

    public void setNumeroEtage(int numeroEtage) {
        this.numeroEtage = numeroEtage;
    }

    public TypeEquipement getTypeSalle() {
        return typeSalle;
    }

    public void setTypeSalle(TypeEquipement typeSalle) {
        this.typeSalle = typeSalle;
    }

    public String getEquipementAttribueId() {
        return equipementAttribueId;
    }

    public void setEquipementAttribueId(String equipementAttribueId) {
        this.equipementAttribueId = equipementAttribueId;
    }

    public String getNormeBlindagePlomb() {
        return normeBlindagePlomb;
    }

    public void setNormeBlindagePlomb(String normeBlindagePlomb) {
        this.normeBlindagePlomb = normeBlindagePlomb;
    }

    public boolean isStatutDispo() {
        return statutDispo;
    }

    public void setStatutDispo(boolean statutDispo) {
        this.statutDispo = statutDispo;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof SalleRadiologie that)) return false;
        return Objects.equals(idSalle, that.idSalle);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(getIdSalle());
    }

    @Override
    public String toString() {
        return idSalle + " / " + nom + " / etage " + numeroEtage + " / " + typeSalle
                + " / equipement: " + (equipementAttribueId == null ? "aucun" : equipementAttribueId)
                + " / blindage: " + normeBlindagePlomb
                + " / " + (statutDispo ? "disponible" : "indisponible");
    }
}
