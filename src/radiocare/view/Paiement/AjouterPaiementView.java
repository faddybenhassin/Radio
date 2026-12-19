package radiocare.view.Paiement;

import radiocare.model.Paiement;
import radiocare.model.enums.ModePaiement;
import radiocare.util.InputUtil;

import java.time.LocalDate;
import java.util.function.Function;

import static radiocare.util.InputUtil.lireEnum;
import static radiocare.util.InputUtil.lireValeur;

public class AjouterPaiementView {

    public Paiement lirePaiement() {
        String id = lireValeur("ID paiement", null, Function.identity(), Paiement::validerIdPaiement);
        String numFacture = lireValeur("Numero facture", null, Function.identity(), Paiement::validerNumFacture);
        LocalDate datePaiement = lireValeur("Date paiement (AAAA-MM-JJ)", null, InputUtil::parseDate, Paiement::validerDatePaiement);
        double montantRecu = lireValeur("Montant recu", null, InputUtil::parseDouble, Paiement::validerMontantRecu);
        ModePaiement modePaiement = lireEnum("Mode de paiement", ModePaiement.class);
        String reference = lireValeur("Reference preuve (texte)", null, Function.identity(), Paiement::validerReferenceTextuellePreuve);

        return new Paiement(id, numFacture, datePaiement, montantRecu, modePaiement, reference);
    }
}
