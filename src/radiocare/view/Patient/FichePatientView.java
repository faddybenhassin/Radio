package radiocare.view.Patient;

import radiocare.model.ExamenMedical;
import radiocare.model.FichePatient;

import static radiocare.util.InputUtil.lireString;

public class FichePatientView {
    public String lireCIN() {
        return lireString("CIN du patient : ");
    }

    public void afficherFiche(FichePatient fiche) {
        if (fiche == null) {
            System.out.println("Aucune fiche a afficher.");
            return;
        }

        System.out.println("=== Fiche patient ===");
        if (fiche.patient() != null) {
            System.out.println("CIN: " + fiche.patient().getCinMatricule());
            System.out.println("Nom et prenom: " + fiche.patient().getNom() + " " + fiche.patient().getPrenom());
            System.out.println("Date de naissance: " + fiche.patient().getDateNaissance());
            System.out.println("Telephone: " + fiche.patient().getTelephone());
            System.out.println("Email: " + fiche.patient().getEmail());
            System.out.println("Assurance: " + fiche.patient().getNumAssurance());
        }

        System.out.println("--- Examens ---");
        if (fiche.examens() == null || fiche.examens().isEmpty()) {
            System.out.println("Aucun examen realise");
        } else {
            for (ExamenMedical examen : fiche.examens()) {
                System.out.println("- " + examen);
            }
        }

        System.out.println("--- Totaux ---");
        System.out.println("Montant total actes (TTC): " + String.format("%.2f DT", fiche.montantTotalActes()));
        System.out.println("Part assurance: " + String.format("%.2f DT", fiche.montantAssurance()));
        System.out.println("Montant paye: " + String.format("%.2f DT", fiche.montantPayee()));
        System.out.println("Reste a payer: " + String.format("%.2f DT", fiche.restePayee()));
        System.out.println("----------");
    }
}
