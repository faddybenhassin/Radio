package radiocare.view.MedecinRadiologue;

import radiocare.model.MedecinRadiologue;
import radiocare.model.enums.Specialite;
import radiocare.util.InputUtil;

import java.util.function.Function;

import static radiocare.util.InputUtil.lireEnumOptionnel;
import static radiocare.util.InputUtil.lireString;
import static radiocare.util.InputUtil.lireValeur;

public class ModifierMedecinRadiologueView {

    public String lireId() {
        return lireString("ID du medecin a modifier : ");
    }

    public MedecinRadiologue modifierMedecin(MedecinRadiologue original) {
        MedecinRadiologue m = new MedecinRadiologue(original);
        System.out.println("taper ENTRER pour passer");

        m.setCin(lireValeur("CIN", m.getCin(), Function.identity(), MedecinRadiologue::validerCin));
        m.setNom(lireValeur("Nom", m.getNom(), Function.identity(), MedecinRadiologue::validerNom));
        m.setPrenom(lireValeur("Prenom", m.getPrenom(), Function.identity(), MedecinRadiologue::validerPrenom));
        m.setSpecialite(lireEnumOptionnel("Specialite", m.getSpecialite(), Specialite.class));
        m.setTarifPourcentageActe(lireValeur("Tarif (% par acte)", m.getTarifPourcentageActe(), InputUtil::parseDouble, MedecinRadiologue::validerTarifPourcentageActe));

        return m;
    }
}
