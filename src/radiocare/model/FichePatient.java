package radiocare.model;

import java.util.List;

public record FichePatient(
        Patient patient,
        List<ExamenMedical> examens,
        double montantTotalActes,
        double montantAssurance,
        double montantPayee,
        double restePayee
) {
    @Override
    public String toString() {
        return "patient " + (patient == null ? null : patient.getCinMatricule() + " " + patient.getNom() + " " + patient.getPrenom())
                + " / " + (examens == null ? 0 : examens.size()) + " examen(s)"
                + " / " + String.format("total %.2f DT", montantTotalActes)
                + " / " + String.format("assurance %.2f DT", montantAssurance)
                + " / " + String.format("paye %.2f DT", montantPayee)
                + " / " + String.format("reste %.2f DT", restePayee);
    }
}
