package radiocare.view.ManipulateurRadio;

import radiocare.model.ManipulateurRadio;
import radiocare.util.InputUtil;

import java.util.function.Function;

import static radiocare.util.InputUtil.lireBoolean;
import static radiocare.util.InputUtil.lireString;
import static radiocare.util.InputUtil.lireValeur;
import static radiocare.view.ManipulateurRadio.AjouterManipulateurRadioView.lireHabilitations;

public class ModifierManipulateurRadioView {

    public String lireId() {
        return lireString("id du manipulateur a modifier: ");
    }

    public ManipulateurRadio modifierManipulateur(ManipulateurRadio original) {
        ManipulateurRadio m = new ManipulateurRadio(original);
        System.out.println("taper ENTRER pour passer");

        m.setCin(lireValeur("CIN", m.getCin(), Function.identity(), ManipulateurRadio::validerCin));
        m.setNom(lireValeur("Nom", m.getNom(), Function.identity(), ManipulateurRadio::validerNom));
        m.setPrenom(lireValeur("Prenom", m.getPrenom(), Function.identity(), ManipulateurRadio::validerPrenom));
        if (lireBoolean("Modifier les habilitations ?")) {
            m.setHabilitations(lireHabilitations());
        }
        m.setTarifHoraire(lireValeur("Tarif horaire", m.getTarifHoraire(), InputUtil::parseDouble, ManipulateurRadio::validerTarifHoraire));
        m.setHeuresGarde(lireValeur("Heures de garde", m.getHeuresGarde(), InputUtil::parseDouble, ManipulateurRadio::validerHeuresGarde));
        m.setStatutDispo(lireBoolean("Disponible"));

        return m;
    }
}
