package radiocare.view.ExamenMedical;

import radiocare.model.ExamenMedical;
import radiocare.model.enums.LibelleExamen;
import radiocare.util.InputUtil;

import java.util.function.Function;

import static radiocare.util.InputUtil.lireEnum;
import static radiocare.util.InputUtil.lireValeur;

public class AjouterExamenMedicalView {

    public ExamenMedical lireExamen() {
        String id = lireValeur("ID examen", null, Function.identity(), ExamenMedical::validerIdExamen);
        String codeActe = lireValeur("Code acte", null, Function.identity(), ExamenMedical::validerCodeActe);
        LibelleExamen libelle = lireEnum("Libelle", LibelleExamen.class);
        int dureeEstimeeMinutes = lireValeur("Duree estimee (minutes)", null, Integer::parseInt, ExamenMedical::validerDureeEstimeeMinutes);
        double tarifHt = lireValeur("Tarif HT", null, InputUtil::parseDouble, ExamenMedical::validerTarifHt);

        return new ExamenMedical(id, codeActe, libelle, dureeEstimeeMinutes, tarifHt);
    }
}
