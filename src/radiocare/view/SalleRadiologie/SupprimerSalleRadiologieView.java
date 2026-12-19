package radiocare.view.SalleRadiologie;

import static radiocare.util.InputUtil.lireBoolean;
import static radiocare.util.InputUtil.lireString;

public class SupprimerSalleRadiologieView {

    public String lireId() {
        return lireString("id de la salle a supprimer: ");
    }

    public boolean confirmerSuppression(String id) {
        return lireBoolean("Confirmer la suppression de la salle " + id + " ?");
    }
}
