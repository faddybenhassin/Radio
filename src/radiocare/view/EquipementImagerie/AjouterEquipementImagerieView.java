package radiocare.view.EquipementImagerie;

import radiocare.model.EquipementImagerie;
import radiocare.model.enums.StatutEquipement;
import radiocare.model.enums.TypeEquipement;
import radiocare.util.InputUtil;

import java.util.function.Function;

import static radiocare.util.InputUtil.lireEnum;
import static radiocare.util.InputUtil.lireValeur;

public class AjouterEquipementImagerieView {

    public EquipementImagerie lireEquipement() {
        String id = lireValeur("ID equipement", null, Function.identity(), EquipementImagerie::validerIdEquipement);
        TypeEquipement type = lireEnum("Type d'equipement", TypeEquipement.class);
        String marque = lireValeur("Marque", null, Function.identity(), EquipementImagerie::validerMarque);
        double heuresCumules = lireValeur("Heures cumulees", null, InputUtil::parseDouble, EquipementImagerie::validerHeuresCumules);
        double heuresRestantMaintenance = lireValeur("Heures restantes avant maintenance", null, InputUtil::parseDouble, EquipementImagerie::validerHeuresRestantMaintenance);
        StatutEquipement statut = lireEnum("Statut", StatutEquipement.class);

        return new EquipementImagerie(id, type, marque, heuresCumules, heuresRestantMaintenance, statut);
    }
}
