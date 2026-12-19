package radiocare.view.FactureMedicale;

import radiocare.model.FactureMedicale;
import radiocare.model.enums.StatutPaiement;
import radiocare.util.InputUtil;

import java.util.function.Function;

import static radiocare.util.InputUtil.lireEnumOptionnel;
import static radiocare.util.InputUtil.lireString;
import static radiocare.util.InputUtil.lireValeur;

public class ModifierFactureMedicaleView {

    public String lireNumFacture() {
        return lireString("numero de la facture a modifier: ");
    }

    public FactureMedicale modifierFacture(FactureMedicale original) {
        FactureMedicale f = new FactureMedicale(original);
        System.out.println("taper ENTRER pour passer");

        f.setIdRdv(lireValeur("ID rendez-vous", f.getIdRdv(), Function.identity(), FactureMedicale::validerIdRdv));
        f.setMontantHt(lireValeur("Montant HT", f.getMontantHt(), InputUtil::parseDouble, FactureMedicale::validerMontantHt));
        f.setPartAssurance(lireValeur("Part assurance", f.getPartAssurance(), InputUtil::parseDouble, FactureMedicale::validerPartAssurance));
        f.setStatutPaiement(lireEnumOptionnel("Statut paiement", f.getStatutPaiement(), StatutPaiement.class));

        // idPatient, TTC et partPatient sont recalcules par le service
        return f;
    }
}
