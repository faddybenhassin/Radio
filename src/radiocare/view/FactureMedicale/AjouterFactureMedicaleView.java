package radiocare.view.FactureMedicale;

import radiocare.model.FactureMedicale;
import radiocare.util.InputUtil;

import java.util.function.Function;

import static radiocare.util.InputUtil.lireValeur;

public class AjouterFactureMedicaleView {

    public FactureMedicale lireFacture() {
        String numFacture = lireValeur("Numero facture", null, Function.identity(), FactureMedicale::validerNumFacture);
        String idRdv = lireValeur("ID rendez-vous", null, Function.identity(), FactureMedicale::validerIdRdv);
        double montantHt = lireValeur("Montant HT", null, InputUtil::parseDouble, FactureMedicale::validerMontantHt);
        double partAssurance = lireValeur("Part assurance", null, InputUtil::parseDouble, FactureMedicale::validerPartAssurance);

        // idPatient, TTC, partPatient et statut sont calcules/definis par le service
        return new FactureMedicale(numFacture, null, idRdv, montantHt, 0, partAssurance, 0, null);
    }
}
