package radiocare.view.CompteRenduMedical;

import static radiocare.util.InputUtil.lireBoolean;
import static radiocare.util.InputUtil.lireString;

public class SupprimerCompteRenduMedicalView {

    public String lireId() {
        return lireString("id du compte rendu a supprimer: ");
    }

    public boolean confirmerSuppression(String id) {
        return lireBoolean("Confirmer la suppression du compte rendu " + id + " ?");
    }
}
