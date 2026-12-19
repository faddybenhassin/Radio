package radiocare.view.ExamenMedical;

import static radiocare.util.InputUtil.lireBoolean;
import static radiocare.util.InputUtil.lireString;

public class SupprimerExamenMedicalView {

    public String lireId() {
        return lireString("id de l'examen a supprimer: ");
    }

    public boolean confirmerSuppression(String id) {
        return lireBoolean("Confirmer la suppression de l'examen " + id + " ?");
    }
}
