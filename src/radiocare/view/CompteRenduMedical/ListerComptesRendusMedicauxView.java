package radiocare.view.CompteRenduMedical;

import radiocare.model.CompteRenduMedical;

import java.util.List;

public class ListerComptesRendusMedicauxView {

    public void afficherComptesRendus(List<CompteRenduMedical> comptesRendus) {
        for (CompteRenduMedical c : comptesRendus) {
            System.out.println("ID: " + c.getIdCompteRendu());
            System.out.println("ID rendez-vous: " + c.getIdRdv());
            System.out.println("Date: " + c.getDate());
            System.out.println("Reference ordonnance: " + c.getRefOrdonnanceTextuelle());
            System.out.println("Transcription diagnostic: " + c.getTranscriptionDiagnosticTextuel());
            System.out.println("Code resultat: " + c.getCodeResultat());
            System.out.println("----------");
        }
    }
}
