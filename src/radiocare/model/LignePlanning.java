package radiocare.model;

public record LignePlanning(
        String heure,
        String patient,
        String examen,
        String salle,
        String equipement,
        String medecin,
        String manipulateur
) {
    @Override
    public String toString() {
        return "LignePlanning{" +
                "heure='" + heure + '\'' +
                ", patient='" + patient + '\'' +
                ", examen='" + examen + '\'' +
                ", salle='" + salle + '\'' +
                ", equipement='" + equipement + '\'' +
                ", medecin='" + medecin + '\'' +
                ", manipulateur='" + manipulateur + '\'' +
                '}';
    }
}


