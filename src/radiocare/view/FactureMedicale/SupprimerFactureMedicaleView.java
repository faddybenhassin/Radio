package radiocare.view.FactureMedicale;

import static radiocare.util.InputUtil.lireBoolean;
import static radiocare.util.InputUtil.lireString;

public class SupprimerFactureMedicaleView {

    public String lireNumFacture() {
        return lireString("numero de la facture a supprimer: ");
    }

    public boolean confirmerSuppression(String numFacture) {
        return lireBoolean("Confirmer la suppression de la facture " + numFacture + " ?");
    }
}
