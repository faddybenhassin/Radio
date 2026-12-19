package radiocare.view.ManipulateurRadio;

import radiocare.model.ManipulateurRadio;
import radiocare.model.enums.Habilitation;
import radiocare.util.InputUtil;

import java.util.HashSet;
import java.util.Set;
import java.util.function.Function;

import static radiocare.util.InputUtil.lireBoolean;
import static radiocare.util.InputUtil.lireValeur;

public class AjouterManipulateurRadioView {

    public ManipulateurRadio lireManipulateur() {
        String id = lireValeur("ID manipulateur", null, Function.identity(), ManipulateurRadio::validerIdManip);
        String cin = lireValeur("CIN", null, Function.identity(), ManipulateurRadio::validerCin);
        String nom = lireValeur("Nom", null, Function.identity(), ManipulateurRadio::validerNom);
        String prenom = lireValeur("Prenom", null, Function.identity(), ManipulateurRadio::validerPrenom);
        Set<Habilitation> habilitations = lireHabilitations();
        double tarifHoraire = lireValeur("Tarif horaire", null, InputUtil::parseDouble, ManipulateurRadio::validerTarifHoraire);
        double heuresGarde = lireValeur("Heures de garde", null, InputUtil::parseDouble, ManipulateurRadio::validerHeuresGarde);
        boolean statutDispo = lireBoolean("Disponible");

        return new ManipulateurRadio(id, cin, nom, prenom, habilitations, tarifHoraire, heuresGarde, statutDispo);
    }

    static Set<Habilitation> lireHabilitations() {
        while (true) {
            Set<Habilitation> habilitations = new HashSet<>();
            for (Habilitation h : Habilitation.values()) {
                if (lireBoolean("Habilitation " + h + " ?")) {
                    habilitations.add(h);
                }
            }
            String erreur = ManipulateurRadio.validerHabilitations(habilitations);
            if (erreur == null) return habilitations;
            System.out.println(erreur);
        }
    }
}
