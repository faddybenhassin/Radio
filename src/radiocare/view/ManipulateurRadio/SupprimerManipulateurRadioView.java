package radiocare.view.ManipulateurRadio;

import static radiocare.util.InputUtil.lireBoolean;
import static radiocare.util.InputUtil.lireString;

public class SupprimerManipulateurRadioView {

    public String lireId() {
        return lireString("id du manipulateur a supprimer: ");
    }

    public boolean confirmerSuppression(String id) {
        return lireBoolean("Confirmer la suppression du manipulateur " + id + " ?");
    }
}
