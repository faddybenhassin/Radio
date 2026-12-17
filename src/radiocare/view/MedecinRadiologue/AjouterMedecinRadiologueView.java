package radiocare.view.MedecinRadiologue;

import radiocare.model.MedecinRadiologue;
import radiocare.model.enums.Specialite;
import radiocare.util.InputUtil;

import java.util.ArrayList;
import java.util.function.Function;

import static radiocare.util.InputUtil.lireEnum;
import static radiocare.util.InputUtil.lireValeur;

public class AjouterMedecinRadiologueView {

    public MedecinRadiologue lireMedecin() {
        String id = lireValeur("ID medecin", null, Function.identity(), MedecinRadiologue::validerIdMedecin);
        String cin = lireValeur("CIN", null, Function.identity(), MedecinRadiologue::validerCin);
        String nom = lireValeur("Nom", null, Function.identity(), MedecinRadiologue::validerNom);
        String prenom = lireValeur("Prenom", null, Function.identity(), MedecinRadiologue::validerPrenom);
        Specialite specialite = lireEnum("Specialite", Specialite.class);
        double tarif = lireValeur("Tarif (% par acte)", null, InputUtil::parseDouble, MedecinRadiologue::validerTarifPourcentageActe);

        return new MedecinRadiologue(id, cin, nom, prenom, specialite, tarif, new ArrayList<>());
    }
}
