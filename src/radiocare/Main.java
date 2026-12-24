package radiocare;

import radiocare.controller.*;
import radiocare.dao.*;
import radiocare.service.*;
import radiocare.view.ConsoleMenuView;
import radiocare.view.MenuView;
import radiocare.view.EquipementImagerie.AjouterEquipementImagerieView;
import radiocare.view.EquipementImagerie.ListerEquipementsImagerieView;
import radiocare.view.EquipementImagerie.ModifierEquipementImagerieView;
import radiocare.view.EquipementImagerie.RechercherEquipementImagerieView;
import radiocare.view.EquipementImagerie.SupprimerEquipementImagerieView;
import radiocare.view.CompteRenduMedical.AjouterCompteRenduMedicalView;
import radiocare.view.CompteRenduMedical.ListerComptesRendusMedicauxView;
import radiocare.view.CompteRenduMedical.ModifierCompteRenduMedicalView;
import radiocare.view.CompteRenduMedical.RechercherCompteRenduMedicalView;
import radiocare.view.CompteRenduMedical.SupprimerCompteRenduMedicalView;
import radiocare.view.ExamenMedical.AjouterExamenMedicalView;
import radiocare.view.ExamenMedical.ListerExamensMedicauxView;
import radiocare.view.ExamenMedical.ModifierExamenMedicalView;
import radiocare.view.ExamenMedical.RechercherExamenMedicalView;
import radiocare.view.ExamenMedical.SupprimerExamenMedicalView;
import radiocare.view.FactureMedicale.AjouterFactureMedicaleView;
import radiocare.view.FactureMedicale.ListerFacturesMedicalesView;
import radiocare.view.FactureMedicale.ModifierFactureMedicaleView;
import radiocare.view.FactureMedicale.RechercherFactureMedicaleView;
import radiocare.view.FactureMedicale.SupprimerFactureMedicaleView;
import radiocare.view.Paiement.AjouterPaiementView;
import radiocare.view.Paiement.ListerPaiementsView;
import radiocare.view.Paiement.ModifierPaiementView;
import radiocare.view.Paiement.RechercherPaiementView;
import radiocare.view.Paiement.SupprimerPaiementView;
import radiocare.view.ManipulateurRadio.AjouterManipulateurRadioView;
import radiocare.view.ManipulateurRadio.ListerManipulateursRadioView;
import radiocare.view.ManipulateurRadio.ModifierManipulateurRadioView;
import radiocare.view.ManipulateurRadio.RechercherManipulateurRadioView;
import radiocare.view.ManipulateurRadio.SupprimerManipulateurRadioView;
import radiocare.view.MedecinRadiologue.AjouterMedecinRadiologueView;
import radiocare.view.MedecinRadiologue.GererPlanningMedecinRadiologueView;
import radiocare.view.MedecinRadiologue.ListerMedecinsRadiologueView;
import radiocare.view.MedecinRadiologue.ModifierMedecinRadiologueView;
import radiocare.view.MedecinRadiologue.RechercherMedecinRadiologueView;
import radiocare.view.MedecinRadiologue.SupprimerMedecinRadiologueView;
import radiocare.view.Patient.AjouterPatientView;
import radiocare.view.Patient.FichePatientView;
import radiocare.view.Patient.ListerPatientsView;
import radiocare.view.Patient.ModifierPatientView;
import radiocare.view.Patient.RechercherPatientView;
import radiocare.view.Patient.SupprimerPatientView;
import radiocare.view.RendezVous.PlanningHebdomadaireView;
import radiocare.view.RendezVous.AjouterRendezVousView;
import radiocare.view.RendezVous.ListerRendezVousView;
import radiocare.view.RendezVous.ModifierRendezVousView;
import radiocare.view.RendezVous.RechercherRendezVousView;
import radiocare.view.RendezVous.SupprimerRendezVousView;
import radiocare.view.SalleRadiologie.AjouterSalleRadiologieView;
import radiocare.view.SalleRadiologie.ListerSallesRadiologieView;
import radiocare.view.SalleRadiologie.ModifierSalleRadiologieView;
import radiocare.view.SalleRadiologie.RechercherSalleRadiologieView;
import radiocare.view.SalleRadiologie.SupprimerSalleRadiologieView;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        // daos
        PatientDAO patientDao = new PatientDAO();
        MedecinRadiologueDAO medecinDao = new MedecinRadiologueDAO();
        ManipulateurRadioDAO manipDao = new ManipulateurRadioDAO();
        EquipementImagerieDAO equipementDao = new EquipementImagerieDAO();
        SalleRadiologieDAO salleDao = new SalleRadiologieDAO();
        ExamenMedicalDAO examenDao = new ExamenMedicalDAO();
        RendezVousDAO rdvDao = new RendezVousDAO();
        CompteRenduMedicalDAO compteRenduDao = new CompteRenduMedicalDAO();
        FactureMedicaleDAO factureDao = new FactureMedicaleDAO();
        PaiementDAO paiementDao = new PaiementDAO();

        // services
        SuiviComptableService suiviComptableService =
                new SuiviComptableService(paiementDao, factureDao, patientDao);
        PatientService patientService = new PatientService(patientDao, rdvDao, examenDao, factureDao);
        MoteurConflitsService moteurConflitsService = new MoteurConflitsService(
                rdvDao, manipDao, salleDao, equipementDao, patientService);
        MedecinRadiologueService medecinService = new MedecinRadiologueService(medecinDao, rdvDao);
        ManipulateurRadioService manipService = new ManipulateurRadioService(manipDao, rdvDao);
        EquipementImagerieService equipementService = new EquipementImagerieService(equipementDao, salleDao);
        SalleRadiologieService salleService = new SalleRadiologieService(salleDao, equipementDao, rdvDao);
        ExamenMedicalService examenService = new ExamenMedicalService(examenDao, rdvDao);
        RendezVousService rdvService = new RendezVousService(rdvDao, patientDao, medecinDao, manipDao,
                salleDao, examenDao, compteRenduDao, factureDao, equipementDao, moteurConflitsService);
        CompteRenduMedicalService compteRenduService = new CompteRenduMedicalService(compteRenduDao, rdvDao);
        FactureMedicaleService factureService =
                new FactureMedicaleService(factureDao, rdvDao, suiviComptableService);
        PaiementService paiementService =
                new PaiementService(paiementDao, factureDao, suiviComptableService);

        // aligne statuts et soldes deja presents dans les fichiers JSON
        suiviComptableService.resynchroniserTout();

        // one view for every menu
        MenuView menuView = new ConsoleMenuView();

        // patient views
        AjouterPatientView ajouterPatientView = new AjouterPatientView();
        ModifierPatientView modifierPatientView = new ModifierPatientView();
        SupprimerPatientView supprimerPatientView = new SupprimerPatientView();
        RechercherPatientView rechercherPatientView = new RechercherPatientView();
        ListerPatientsView listerPatientsView = new ListerPatientsView();
        FichePatientView fichePatientView = new FichePatientView();

        // equipement imagerie views
        AjouterEquipementImagerieView ajouterEquipementView = new AjouterEquipementImagerieView();
        ModifierEquipementImagerieView modifierEquipementView = new ModifierEquipementImagerieView();
        SupprimerEquipementImagerieView supprimerEquipementView = new SupprimerEquipementImagerieView();
        RechercherEquipementImagerieView rechercherEquipementView = new RechercherEquipementImagerieView();
        ListerEquipementsImagerieView listerEquipementsView = new ListerEquipementsImagerieView();

        // medecin radiologue views
        AjouterMedecinRadiologueView ajouterMedecinView = new AjouterMedecinRadiologueView();
        ModifierMedecinRadiologueView modifierMedecinView = new ModifierMedecinRadiologueView();
        SupprimerMedecinRadiologueView supprimerMedecinView = new SupprimerMedecinRadiologueView();
        RechercherMedecinRadiologueView rechercherMedecinView = new RechercherMedecinRadiologueView();
        ListerMedecinsRadiologueView listerMedecinsView = new ListerMedecinsRadiologueView();
        GererPlanningMedecinRadiologueView gererPlanningMedecinView = new GererPlanningMedecinRadiologueView();

        // manipulateur radio views
        AjouterManipulateurRadioView ajouterManipulateurView = new AjouterManipulateurRadioView();
        ModifierManipulateurRadioView modifierManipulateurView = new ModifierManipulateurRadioView();
        SupprimerManipulateurRadioView supprimerManipulateurView = new SupprimerManipulateurRadioView();
        RechercherManipulateurRadioView rechercherManipulateurView = new RechercherManipulateurRadioView();
        ListerManipulateursRadioView listerManipulateursView = new ListerManipulateursRadioView();

        // salle radiologie views
        AjouterSalleRadiologieView ajouterSalleView = new AjouterSalleRadiologieView();
        ModifierSalleRadiologieView modifierSalleView = new ModifierSalleRadiologieView();
        SupprimerSalleRadiologieView supprimerSalleView = new SupprimerSalleRadiologieView();
        RechercherSalleRadiologieView rechercherSalleView = new RechercherSalleRadiologieView();
        ListerSallesRadiologieView listerSallesView = new ListerSallesRadiologieView();

        // examen medical views
        AjouterExamenMedicalView ajouterExamenView = new AjouterExamenMedicalView();
        ModifierExamenMedicalView modifierExamenView = new ModifierExamenMedicalView();
        SupprimerExamenMedicalView supprimerExamenView = new SupprimerExamenMedicalView();
        RechercherExamenMedicalView rechercherExamenView = new RechercherExamenMedicalView();
        ListerExamensMedicauxView listerExamensView = new ListerExamensMedicauxView();

        // rendez-vous views
        AjouterRendezVousView ajouterRendezVousView = new AjouterRendezVousView();
        ModifierRendezVousView modifierRendezVousView = new ModifierRendezVousView();
        SupprimerRendezVousView supprimerRendezVousView = new SupprimerRendezVousView();
        RechercherRendezVousView rechercherRendezVousView = new RechercherRendezVousView();
        ListerRendezVousView listerRendezVousView = new ListerRendezVousView();
        PlanningHebdomadaireView planningHebdomadaireView = new PlanningHebdomadaireView();

        // compte rendu medical views
        AjouterCompteRenduMedicalView ajouterCompteRenduView = new AjouterCompteRenduMedicalView();
        ModifierCompteRenduMedicalView modifierCompteRenduView = new ModifierCompteRenduMedicalView();
        SupprimerCompteRenduMedicalView supprimerCompteRenduView = new SupprimerCompteRenduMedicalView();
        RechercherCompteRenduMedicalView rechercherCompteRenduView = new RechercherCompteRenduMedicalView();
        ListerComptesRendusMedicauxView listerComptesRendusView = new ListerComptesRendusMedicauxView();

        // facture medicale views
        AjouterFactureMedicaleView ajouterFactureView = new AjouterFactureMedicaleView();
        ModifierFactureMedicaleView modifierFactureView = new ModifierFactureMedicaleView();
        SupprimerFactureMedicaleView supprimerFactureView = new SupprimerFactureMedicaleView();
        RechercherFactureMedicaleView rechercherFactureView = new RechercherFactureMedicaleView();
        ListerFacturesMedicalesView listerFacturesView = new ListerFacturesMedicalesView();

        // paiement views
        AjouterPaiementView ajouterPaiementView = new AjouterPaiementView();
        ModifierPaiementView modifierPaiementView = new ModifierPaiementView();
        SupprimerPaiementView supprimerPaiementView = new SupprimerPaiementView();
        RechercherPaiementView rechercherPaiementView = new RechercherPaiementView();
        ListerPaiementsView listerPaiementsView = new ListerPaiementsView();

        // controllers
        PatientController patientController = new PatientController(patientService, menuView,
                ajouterPatientView, modifierPatientView, supprimerPatientView,
                rechercherPatientView, listerPatientsView, fichePatientView);
        MedecinRadiologueController medecinController = new MedecinRadiologueController(medecinService, menuView,
                ajouterMedecinView, modifierMedecinView, supprimerMedecinView,
                rechercherMedecinView, listerMedecinsView, gererPlanningMedecinView);
        ManipulateurRadioController manipController = new ManipulateurRadioController(manipService, menuView,
                ajouterManipulateurView, modifierManipulateurView, supprimerManipulateurView,
                rechercherManipulateurView, listerManipulateursView);
        EquipementImagerieController equipementController = new EquipementImagerieController(
                equipementService, menuView, ajouterEquipementView, modifierEquipementView,
                supprimerEquipementView, rechercherEquipementView, listerEquipementsView);
        SalleRadiologieController salleController = new SalleRadiologieController(salleService, menuView,
                ajouterSalleView, modifierSalleView, supprimerSalleView,
                rechercherSalleView, listerSallesView);
        ExamenMedicalController examenController = new ExamenMedicalController(examenService, menuView,
                ajouterExamenView, modifierExamenView, supprimerExamenView,
                rechercherExamenView, listerExamensView);
        RendezVousController rdvController = new RendezVousController(rdvService, menuView,
                ajouterRendezVousView, modifierRendezVousView, supprimerRendezVousView,
                rechercherRendezVousView, listerRendezVousView, planningHebdomadaireView);
        CompteRenduMedicalController compteRenduController = new CompteRenduMedicalController(compteRenduService, menuView,
                ajouterCompteRenduView, modifierCompteRenduView, supprimerCompteRenduView,
                rechercherCompteRenduView, listerComptesRendusView);
        FactureMedicaleController factureController = new FactureMedicaleController(factureService, menuView,
                ajouterFactureView, modifierFactureView, supprimerFactureView,
                rechercherFactureView, listerFacturesView);
        PaiementController paiementController = new PaiementController(paiementService, menuView,
                ajouterPaiementView, modifierPaiementView, supprimerPaiementView,
                rechercherPaiementView, listerPaiementsView);

        // main controller
        List<Controllable> modules = new ArrayList<>();
        modules.add(patientController);
        modules.add(equipementController);
        modules.add(medecinController);
        modules.add(manipController);
        modules.add(salleController);
        modules.add(examenController);
        modules.add(rdvController);
        modules.add(compteRenduController);
        modules.add(factureController);
        modules.add(paiementController);

        MainController mainController = new MainController(menuView, modules);
        mainController.lancer();
    }
}
