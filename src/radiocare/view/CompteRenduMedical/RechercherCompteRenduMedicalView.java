package radiocare.view.CompteRenduMedical;

import radiocare.model.CompteRenduMedical;

import static radiocare.util.InputUtil.lireString;

public class RechercherCompteRenduMedicalView {

    public String lireId() {
        return lireString("id du compte rendu a rechercher: ");
    }

    public void afficherCompteRendu(CompteRenduMedical c) {
        System.out.println("ID: " + c.getIdCompteRendu());
        System.out.println("ID rendez-vous: " + c.getIdRdv());
        System.out.println("Date: " + c.getDate());
        System.out.println("Reference ordonnance: " + c.getRefOrdonnanceTextuelle());
        System.out.println("Transcription diagnostic: " + c.getTranscriptionDiagnosticTextuel());
        System.out.println("Code resultat: " + c.getCodeResultat());
        System.out.println("----------");
    }
}
