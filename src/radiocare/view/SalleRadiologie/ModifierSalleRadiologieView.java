package radiocare.view.SalleRadiologie;

import radiocare.model.SalleRadiologie;
import radiocare.model.enums.TypeEquipement;

import java.util.function.Function;

import static radiocare.util.InputUtil.lireBoolean;
import static radiocare.util.InputUtil.lireEnumOptionnel;
import static radiocare.util.InputUtil.lireString;
import static radiocare.util.InputUtil.lireValeur;

public class ModifierSalleRadiologieView {

    public String lireId() {
        return lireString("id de la salle a modifier: ");
    }

    public SalleRadiologie modifierSalle(SalleRadiologie original) {
        SalleRadiologie s = new SalleRadiologie(original);
        System.out.println("taper ENTRER pour passer");

        s.setNom(lireValeur("Nom", s.getNom(), Function.identity(), SalleRadiologie::validerNom));
        s.setNumeroEtage(lireValeur("Numero d'etage", s.getNumeroEtage(), Integer::parseInt, SalleRadiologie::validerNumeroEtage));
        s.setTypeSalle(lireEnumOptionnel("Type de salle", s.getTypeSalle(), TypeEquipement.class));

        String actuelEquipement = s.getEquipementAttribueId() == null ? "aucun" : s.getEquipementAttribueId();
        String eqId = lireString("ID equipement attribue (ENTRER=garder, 'aucun'=retirer) [" + actuelEquipement + "]: ").trim();
        if (eqId.equalsIgnoreCase("aucun")) {
            s.setEquipementAttribueId(null);
        } else if (!eqId.isBlank()) {
            s.setEquipementAttribueId(eqId);
        }

        s.setNormeBlindagePlomb(lireValeur("Norme blindage plomb", s.getNormeBlindagePlomb(), Function.identity(), SalleRadiologie::validerNormeBlindagePlomb));
        s.setStatutDispo(lireBoolean("Disponible"));

        return s;
    }
}
