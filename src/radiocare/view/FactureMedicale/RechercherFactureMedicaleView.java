package radiocare.view.FactureMedicale;

import radiocare.model.FactureMedicale;

import static radiocare.util.InputUtil.lireString;

public class RechercherFactureMedicaleView {

    public String lireNumFacture() {
        return lireString("numero de la facture a rechercher: ");
    }

    public void afficherFacture(FactureMedicale f) {
        System.out.println("Numero: " + f.getNumFacture());
        System.out.println("ID patient: " + f.getIdPatient());
        System.out.println("ID rendez-vous: " + f.getIdRdv());
        System.out.println("Montant HT: " + String.format("%.2f DT", f.getMontantHt()));
        System.out.println("Taux TVA: " + f.getTauxTva());
        System.out.println("Montant TTC: " + String.format("%.2f DT", f.getMontantTtc()));
        System.out.println("Part assurance: " + String.format("%.2f DT", f.getPartAssurance()));
        System.out.println("Part patient: " + String.format("%.2f DT", f.getPartPatient()));
        System.out.println("Statut paiement: " + f.getStatutPaiement());
        System.out.println("----------");
    }
}
