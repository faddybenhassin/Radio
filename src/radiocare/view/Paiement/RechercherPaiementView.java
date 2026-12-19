package radiocare.view.Paiement;

import radiocare.model.Paiement;

import static radiocare.util.InputUtil.lireString;

public class RechercherPaiementView {

    public String lireId() {
        return lireString("id du paiement a rechercher: ");
    }

    public void afficherPaiement(Paiement p) {
        System.out.println("ID: " + p.getIdPaiement());
        System.out.println("Numero facture: " + p.getNumFacture());
        System.out.println("Date paiement: " + p.getDatePaiement());
        System.out.println("Montant recu: " + String.format("%.2f DT", p.getMontantRecu()));
        System.out.println("Mode paiement: " + p.getModePaiement());
        System.out.println("Reference preuve: " + p.getReferenceTextuellePreuve());
        System.out.println("----------");
    }
}
