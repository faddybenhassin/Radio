package radiocare.view.EquipementImagerie;

import radiocare.model.EquipementImagerie;
import radiocare.model.enums.StatutEquipement;
import radiocare.model.enums.TypeEquipement;
import radiocare.util.InputUtil;

import java.util.function.Function;

import static radiocare.util.InputUtil.lireEnum;
import static radiocare.util.InputUtil.lireStringOptionnel;
import static radiocare.util.InputUtil.lireValeur;

public class AjouterEquipementImagerieView {

    public EquipementImagerie lireEquipement() {
        String id = lireValeur("ID equipement", null, Function.identity(), EquipementImagerie::validerIdEquipement);
        TypeEquipement type = lireEnum("Type d'equipement", TypeEquipement.class);
        String marque = lireValeur("Marque", null, Function.identity(), EquipementImagerie::validerMarque);
        double heuresCumules = lireValeur("Heures cumulees", null, InputUtil::parseDouble, EquipementImagerie::validerHeuresCumules);
        double heuresRestantMaintenance = lireValeur("Heures restantes avant maintenance", null, InputUtil::parseDouble, EquipementImagerie::validerHeuresRestantMaintenance);
        double seuilAlerteMaintenance = lireValeur("Seuil d'alerte maintenance (heures)", null, InputUtil::parseDouble, EquipementImagerie::validerSeuilAlerteMaintenance);
        StatutEquipement statut = lireEnum("Statut", StatutEquipement.class);

        String referenceJustificatif = lireStringOptionnel("Reference justificatif maintenance (facultatif)", null);
        String facturePieceRechange = lireStringOptionnel("Facture piece de rechange (facultative)", null);

        return new EquipementImagerie(id, type, marque, heuresCumules, heuresRestantMaintenance,
                seuilAlerteMaintenance, statut, referenceJustificatif, facturePieceRechange);
    }
}
