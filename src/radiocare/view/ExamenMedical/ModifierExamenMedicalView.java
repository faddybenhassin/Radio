package radiocare.view.ExamenMedical;

import radiocare.model.ExamenMedical;
import radiocare.model.enums.LibelleExamen;
import radiocare.util.InputUtil;

import java.util.function.Function;

import static radiocare.util.InputUtil.lireEnumOptionnel;
import static radiocare.util.InputUtil.lireString;
import static radiocare.util.InputUtil.lireValeur;

public class ModifierExamenMedicalView {

    public String lireId() {
        return lireString("id de l'examen a modifier: ");
    }

    public ExamenMedical modifierExamen(ExamenMedical original) {
        ExamenMedical e = new ExamenMedical(original);
        System.out.println("taper ENTRER pour passer");

        e.setCodeActe(lireValeur("Code acte", e.getCodeActe(), Function.identity(), ExamenMedical::validerCodeActe));
        e.setLibelle(lireEnumOptionnel("Libelle", e.getLibelle(), LibelleExamen.class));
        e.setDureeEstimeeMinutes(lireValeur("Duree estimee (minutes)", e.getDureeEstimeeMinutes(), Integer::parseInt, ExamenMedical::validerDureeEstimeeMinutes));
        e.setTarifHt(lireValeur("Tarif HT", e.getTarifHt(), InputUtil::parseDouble, ExamenMedical::validerTarifHt));

        return e;
    }
}
