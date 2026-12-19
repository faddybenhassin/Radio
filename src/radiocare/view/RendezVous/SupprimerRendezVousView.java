package radiocare.view.RendezVous;

import static radiocare.util.InputUtil.lireBoolean;
import static radiocare.util.InputUtil.lireString;

public class SupprimerRendezVousView {

    public String lireId() {
        return lireString("id du rendez-vous a supprimer: ");
    }

    public boolean confirmerSuppression(String id) {
        return lireBoolean("Confirmer la suppression du rendez-vous " + id + " ?");
    }
}
