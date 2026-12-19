package radiocare.view.CompteRenduMedical;

import radiocare.model.CompteRenduMedical;
import radiocare.model.enums.CodeResultat;
import radiocare.util.InputUtil;

import java.time.LocalDate;
import java.util.function.Function;

import static radiocare.util.InputUtil.lireEnum;
import static radiocare.util.InputUtil.lireValeur;

public class AjouterCompteRenduMedicalView {

    public CompteRenduMedical lireCompteRendu() {
        String id = lireValeur("ID compte rendu", null, Function.identity(), CompteRenduMedical::validerIdCompteRendu);
        String idRdv = lireValeur("ID rendez-vous", null, Function.identity(), CompteRenduMedical::validerIdRdv);
        LocalDate date = lireValeur("Date (AAAA-MM-JJ)", null, InputUtil::parseDate, CompteRenduMedical::validerDate);
        String refOrdonnance = lireValeur("Reference ordonnance (texte)", null, Function.identity(), CompteRenduMedical::validerRefOrdonnanceTextuelle);
        String diagnostic = lireValeur("Transcription diagnostic (texte)", null, Function.identity(), CompteRenduMedical::validerTranscriptionDiagnosticTextuel);
        CodeResultat codeResultat = lireEnum("Code resultat", CodeResultat.class);

        return new CompteRenduMedical(id, idRdv, date, refOrdonnance, diagnostic, codeResultat);
    }
}
