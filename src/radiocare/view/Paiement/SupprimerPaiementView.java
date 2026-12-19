package radiocare.view.Paiement;

import static radiocare.util.InputUtil.lireBoolean;
import static radiocare.util.InputUtil.lireString;

public class SupprimerPaiementView {

    public String lireId() {
        return lireString("id du paiement a supprimer: ");
    }

    public boolean confirmerSuppression(String id) {
        return lireBoolean("Confirmer la suppression du paiement " + id + " ?");
    }
}
