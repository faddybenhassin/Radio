package radiocare.view.MedecinRadiologue;

import static radiocare.util.InputUtil.lireBoolean;
import static radiocare.util.InputUtil.lireString;

public class SupprimerMedecinRadiologueView {
    public String lireId() {
        return lireString("ID du medecin a supprimer : ");
    }

    public boolean confirmerSuppression(String id) {
        return lireBoolean("Confirmer la suppression du medecin " + id + " ?");
    }
}
