package radiocare.view.CompteRenduMedical;

import radiocare.model.CompteRenduMedical;
import radiocare.model.enums.CodeResultat;
import radiocare.util.InputUtil;

import java.util.function.Function;

import static radiocare.util.InputUtil.lireEnumOptionnel;
import static radiocare.util.InputUtil.lireString;
import static radiocare.util.InputUtil.lireValeur;

public class ModifierCompteRenduMedicalView {

    public String lireId() {
        return lireString("id du compte rendu a modifier: ");
    }

    public CompteRenduMedical modifierCompteRendu(CompteRenduMedical original) {
        CompteRenduMedical c = new CompteRenduMedical(original);
        System.out.println("taper ENTRER pour passer");

        c.setIdRdv(lireValeur("ID rendez-vous", c.getIdRdv(), Function.identity(), CompteRenduMedical::validerIdRdv));
        c.setDate(lireValeur("Date (AAAA-MM-JJ)", c.getDate(), InputUtil::parseDate, CompteRenduMedical::validerDate));
        c.setRefOrdonnanceTextuelle(lireValeur("Reference ordonnance (texte)", c.getRefOrdonnanceTextuelle(), Function.identity(), CompteRenduMedical::validerRefOrdonnanceTextuelle));
        c.setTranscriptionDiagnosticTextuel(lireValeur("Transcription diagnostic (texte)", c.getTranscriptionDiagnosticTextuel(), Function.identity(), CompteRenduMedical::validerTranscriptionDiagnosticTextuel));
        c.setCodeResultat(lireEnumOptionnel("Code resultat", c.getCodeResultat(), CodeResultat.class));

        return c;
    }
}
