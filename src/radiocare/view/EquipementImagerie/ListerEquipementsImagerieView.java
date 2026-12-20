package radiocare.view.EquipementImagerie;

import radiocare.model.EquipementImagerie;

import java.util.List;

public class ListerEquipementsImagerieView {

    public void afficherEquipements(List<EquipementImagerie> equipements) {
        for (EquipementImagerie e : equipements) {
            afficherLigne(e);
            System.out.println("----------");
        }
    }

    public void afficherRapportMaintenance(List<EquipementImagerie> equipements) {
        for (EquipementImagerie e : equipements) {
            afficherLigne(e);
            if (e.estAlerteMaintenance()) {
                System.out.println("=> ALERTE MAINTENANCE");
            }
            System.out.println("----------");
        }
    }

    private void afficherLigne(EquipementImagerie e) {
        System.out.println("ID: " + e.getIdEquipement());
        System.out.println("Type: " + e.getType());
        System.out.println("Marque: " + e.getMarque());
        System.out.println("Heures cumulees: " + e.getHeuresCumules());
        System.out.println("Heures restantes avant maintenance: " + e.getHeuresRestantMaintenance());
        System.out.println("Seuil d'alerte maintenance: " + e.getSeuilAlerteMaintenance());
        System.out.println("Statut: " + e.getStatut());
        System.out.println("Reference justificatif: " + (e.getReferenceJustificatifMaintenance() == null ? "-" : e.getReferenceJustificatifMaintenance()));
        System.out.println("Facture piece de rechange: " + (e.getFacturePieceRechange() == null ? "-" : e.getFacturePieceRechange()));
    }
}
