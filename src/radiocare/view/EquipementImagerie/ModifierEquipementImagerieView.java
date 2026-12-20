package radiocare.view.EquipementImagerie;

import radiocare.model.EquipementImagerie;
import radiocare.model.enums.StatutEquipement;
import radiocare.model.enums.TypeEquipement;
import radiocare.util.InputUtil;

import java.util.function.Function;

import static radiocare.util.InputUtil.lireEnumOptionnel;
import static radiocare.util.InputUtil.lireString;
import static radiocare.util.InputUtil.lireStringOptionnel;
import static radiocare.util.InputUtil.lireValeur;

public class ModifierEquipementImagerieView {

    public String lireId() {
        return lireString("id de l'equipement a modifier: ");
    }

    public EquipementImagerie modifierEquipement(EquipementImagerie original) {
        EquipementImagerie e = new EquipementImagerie(original);
        System.out.println("taper ENTRER pour passer");

        e.setType(lireEnumOptionnel("Type d'equipement", e.getType(), TypeEquipement.class));
        e.setMarque(lireValeur("Marque", e.getMarque(), Function.identity(), EquipementImagerie::validerMarque));
        e.setHeuresCumules(lireValeur("Heures cumulees", e.getHeuresCumules(), InputUtil::parseDouble, EquipementImagerie::validerHeuresCumules));
        e.setHeuresRestantMaintenance(lireValeur("Heures restantes avant maintenance", e.getHeuresRestantMaintenance(), InputUtil::parseDouble, EquipementImagerie::validerHeuresRestantMaintenance));
        e.setSeuilAlerteMaintenance(lireValeur("Seuil d'alerte maintenance (heures)", e.getSeuilAlerteMaintenance(), InputUtil::parseDouble, EquipementImagerie::validerSeuilAlerteMaintenance));
        e.setStatut(lireEnumOptionnel("Statut", e.getStatut(), StatutEquipement.class));
        e.setReferenceJustificatifMaintenance(lireStringOptionnel(
                "Reference justificatif maintenance", e.getReferenceJustificatifMaintenance()));
        e.setFacturePieceRechange(lireStringOptionnel(
                "Facture piece de rechange", e.getFacturePieceRechange()));

        return e;
    }
}
