package radiocare.view.SalleRadiologie;

import radiocare.model.SalleRadiologie;
import radiocare.model.enums.TypeEquipement;

import java.util.function.Function;

import static radiocare.util.InputUtil.lireBoolean;
import static radiocare.util.InputUtil.lireEnum;
import static radiocare.util.InputUtil.lireString;
import static radiocare.util.InputUtil.lireValeur;

public class AjouterSalleRadiologieView {

    public SalleRadiologie lireSalle() {
        String id = lireValeur("ID salle", null, Function.identity(), SalleRadiologie::validerIdSalle);
        String nom = lireValeur("Nom", null, Function.identity(), SalleRadiologie::validerNom);
        int numeroEtage = lireValeur("Numero d'etage", null, Integer::parseInt, SalleRadiologie::validerNumeroEtage);
        TypeEquipement typeSalle = lireEnum("Type de salle", TypeEquipement.class);
        String equipementAttribueId = lireString("ID equipement attribue (laisser vide si aucun): ").trim();
        if (equipementAttribueId.isBlank()) {
            equipementAttribueId = null;
        }
        String normeBlindagePlomb = lireValeur("Norme blindage plomb", null, Function.identity(), SalleRadiologie::validerNormeBlindagePlomb);
        boolean statutDispo = lireBoolean("Disponible");

        return new SalleRadiologie(id, nom, numeroEtage, typeSalle, equipementAttribueId, normeBlindagePlomb, statutDispo);
    }
}
