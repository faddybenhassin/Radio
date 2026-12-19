package radiocare.view.Paiement;

import radiocare.model.Paiement;
import radiocare.model.enums.ModePaiement;
import radiocare.util.InputUtil;

import java.util.function.Function;

import static radiocare.util.InputUtil.lireEnumOptionnel;
import static radiocare.util.InputUtil.lireString;
import static radiocare.util.InputUtil.lireValeur;

public class ModifierPaiementView {

    public String lireId() {
        return lireString("id du paiement a modifier: ");
    }

    public Paiement modifierPaiement(Paiement original) {
        Paiement p = new Paiement(original);
        System.out.println("taper ENTRER pour passer");

        p.setNumFacture(lireValeur("Numero facture", p.getNumFacture(), Function.identity(), Paiement::validerNumFacture));
        p.setDatePaiement(lireValeur("Date paiement (AAAA-MM-JJ)", p.getDatePaiement(), InputUtil::parseDate, Paiement::validerDatePaiement));
        p.setMontantRecu(lireValeur("Montant recu", p.getMontantRecu(), InputUtil::parseDouble, Paiement::validerMontantRecu));
        p.setModePaiement(lireEnumOptionnel("Mode de paiement", p.getModePaiement(), ModePaiement.class));
        p.setReferenceTextuellePreuve(lireValeur("Reference preuve (texte)", p.getReferenceTextuellePreuve(), Function.identity(), Paiement::validerReferenceTextuellePreuve));

        return p;
    }
}
