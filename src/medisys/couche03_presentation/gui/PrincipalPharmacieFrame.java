/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package medisys.couche03_presentation.gui;

import com.toedter.calendar.JDateChooser;
import java.awt.HeadlessException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JToolBar;
import javax.swing.table.DefaultTableModel;
import medisys.couche01_dao.entite.EmballageProduit;
import medisys.couche01_dao.entite.Mouvement;
import medisys.couche01_dao.entite.Produit;
import medisys.couche01_dao.entite.Rayon;
import medisys.couche01_dao.entiteSys.SysUtilisateur;
import medisys.couche01_dao.entites.IndicationsMed;
import medisys.couche01_dao.entites.LigneSorties;
import medisys.couche01_dao.entites.Mouvements;
import medisys.couche01_dao.entites.Personnes;
import medisys.couche01_dao.entites.Produits;
import medisys.couche02_service.MouvementsService;
import medisys.couche02_service.autreService.AjustementTable;
import medisys.couche02_service.autreService.DateTraitementServiceAutre;
import medisys.couche02_service.autreService.ExcelManipulationService;
import medisys.couche02_service.autreService.TableHeaderStyle;
import medisys.couche02_service.sysService.SysJournalOperationService;
import medisys.couche02_services.LigneSortiesService;
import medisys.couche02_services.PersonneService;
import medisys.couche02_services.ProduitsService;
import medisys.couche03_presentation.controleurGui.PrincipalPharmacieControleurs.EntreeControleur;
import medisys.couche03_presentation.controleurGui.PrincipalPharmacieControleurs.ProduitControleur;
import medisys.couche03_presentation.controleurGui.PrincipalPharmacieControleurs.RapportControleur;
import medisys.couche03_presentation.controlleur.AccueilControleur;
import medisys.couche03_presentation.controlleur.OrdonnanceControleur;
import medisys.couche03_presentation.controlleur.SortiePanelControlleur;
import static medisys.couche03_presentation.controlleur.SortiePanelControlleur.affichageInfoProduitDocteur;
import medisys.couche03_presentation.controlleur.interfaces.IActionMouvement;
import medisys.couche03_presentation.controlleur.interfaces.IOrdonnanceEntete;
import medisys.couche03_presentation.controlleur.interfaces.TableActionListener;
import medisys.couche03_presentation.controlleur.utilControlleurs.UtilGuiControlleur;
import medisys.couche03_presentation.controlleur.utilControlleurs.Utilcontrolleur;
import static medisys.couche03_presentation.controlleur.utilControlleurs.Utilcontrolleur.chargerDonneesTable;
import org.jdesktop.swingx.autocomplete.AutoCompleteDecorator;

/**
 *
 * @author HP ELITEBOOK
 */
public class PrincipalPharmacieFrame extends javax.swing.JFrame implements IOrdonnanceEntete, IActionMouvement {

    //
    private int pageActuelle = 1;
    private int pageMouv = 1;
    //

    private List<Produits> listProds = new ArrayList<>();

    private boolean persExist = false;
    private boolean persInclusOrd = false;
    private boolean validerOrd = false;
    private Mouvements mtInit = null;
    private Personnes patient = null;

    public boolean getPersExist() {
        return persExist;
    }

    private void reinitInfoProd() {

        // Optionnel : Reinitialisation les infos
        // du produit apres l'insertion a la liste
        cbxListProd.getEditor().setItem("Choissisez ou tapez le nom du médicament..."); // Pour le nom du medicament
        spQteProdLs.setValue(0);  //Qte de medicament
        txtNomEmb.setText("---"); //Unite
        txtQteStock.setText("---"); //Qte Disponible
    }
    //
    Mouvement mouvO = null;

    public Mouvement getMouvO() {
        return mouvO;
    }

    public void setMouvO(Mouvement mouvO) {
        this.mouvO = mouvO;
    }
    //
    SysUtilisateur su = new SysUtilisateur();

    public SysUtilisateur getSu() {
        return su;
    }

    public void setSu(SysUtilisateur su) {
        this.su = su;
    }

    public PrincipalPharmacieFrame(JPanel AccueilPanel, JTabbedPane EntreeNavTabbedPane, JPanel EntreePanel, JPanel PiecesJointesPanel, JPanel SortiePanel, JButton actualiserButton, JTextField autreInfoTextField, JLabel codeMouvementLabel, JDateChooser dateExpirationDateChooser, JDateChooser dateFabricationDateChooser, JLabel emballageLabel, JPanel enregitrementEntreePanel, JPanel historiquePanel, JLabel idLigneEntreeLabel, JButton jButton1, JButton jButton2, JButton jButton3, JButton jButton4, JButton jButton5, JButton jButton6, JLabel jLabel1, JLabel jLabel10, JLabel jLabel11, JLabel jLabel12, JLabel jLabel13, JLabel jLabel14, JLabel jLabel19, JLabel jLabel2, JLabel jLabel20, JLabel jLabel21, JLabel jLabel3, JLabel jLabel4, JLabel jLabel5, JLabel jLabel6, JLabel jLabel7, JPanel jPanel1, JPanel jPanel2, JPanel jPanel3, JPanel jPanel5, JPanel jPanel6, JScrollPane jScrollPane1, JScrollPane jScrollPane2, JScrollPane jScrollPane3, JScrollPane jScrollPane4, JTable jTable1, JTable jTable2, JTable jTable3, JTextField jTextField1, JToolBar jToolBar1, JTable listeProdTable, JPanel listeProduitPanel, JPanel majProduitPanel, JTabbedPane navProduitTabbedPane, JTabbedPane navigationTabbedPane, JSpinner nouvelleQuantiteSpinner, JComboBox<Produit> produitComboBox, JPanel produitPanel, JLabel quantiteStockLabel, JPanel rapportPanel, JTextField rechercheProdTextField) throws HeadlessException {
        this.AccueilPanel = AccueilPanel;
        this.EntreeNavTabbedPane = EntreeNavTabbedPane;
        this.EntreePanel = EntreePanel;
        this.PiecesJointesPanel = PiecesJointesPanel;
        this.SortiePanel = SortiePanel;
        this.autreInfoTextField = autreInfoTextField;
        this.codeMouvementLabel = codeMouvementLabel;
        this.dateExpirationDateChooser = dateExpirationDateChooser;
        this.dateFabricationDateChooser = dateFabricationDateChooser;
        this.emballageLabel = emballageLabel;
        this.enregitrementEntreePanel = enregitrementEntreePanel;
        this.historiquePanel = historiquePanel;
        this.idLigneEntreeLabel = idLigneEntreeLabel;
        this.valiserLePanierButton = jButton2;
        this.ajouterSurOrdonnanceButton = jButton4;
        this.viderLePanierButton = jButton5;
        this.jButton6 = jButton6;
        this.jLabel1 = jLabel1;
        this.jLabel10 = jLabel10;
        this.jLabel11 = jLabel11;
        this.jLabel12 = jLabel12;
        this.jLabel13 = jLabel13;
        this.jLabel14 = jLabel14;
        this.jLabel19 = jLabel19;
        this.titreHistoriqueLabel = jLabel2;
        this.jLabel20 = jLabel20;
        this.jLabel21 = jLabel21;
        this.jLabel3 = jLabel3;
        this.titrePanierLabel = jLabel4;
        this.titreListeProdLabel = jLabel5;
        this.jLabel6 = jLabel6;
        this.jPanel1 = jPanel1;
        this.jPanel2 = jPanel2;
        this.jPanel3 = jPanel3; 
        this.jScrollPane1 = jScrollPane1;
        this.jScrollPane3 = jScrollPane3;
        this.jScrollPane4 = jScrollPane4;
        this.listeMouvementTable = jTable1;
        this.panierProdTable = jTable3;
        this.rechercheMouvementTextField = jTextField1;
        this.jToolBar1 = jToolBar1;
        this.listeProdTable = listeProdTable;
        this.listeProduitPanel = listeProduitPanel;
        this.majProduitPanel = majProduitPanel;
        this.navProduitTabbedPane = navProduitTabbedPane;
        this.navigationPrincipalTabbedPanel = navigationTabbedPane;
        this.nouvelleQuantiteSpinner = nouvelleQuantiteSpinner;
        this.produitComboBox = produitComboBox;
        this.produitPanel = produitPanel;
        this.quantiteStockLabel = quantiteStockLabel;
        this.rapportPanel = rapportPanel;
        this.rechercheProdTextField = rechercheProdTextField;
    }

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PrincipalPharmacieFrame.class.getName());

    /**
     * Creates new form PrincipalPharmacieFrame
     */
    public PrincipalPharmacieFrame() {
        initComponents();
        //
        this.mouvO = mouvO;
        AjustementTable.ajusterLargeurColonnes(listeMouvementTable);
        AccueilControleur.detailAlertes(alrteDetailTable);
        AccueilControleur.mouvementDuJour(listeMouvJrTable);
        AccueilControleur.mouvementDeSemaine(listeMouvSemaineTable);
        AccueilControleur.mouvementDuMois(listeMouvMoisTable);
        AccueilControleur.nombreProduit(nbrProdLabel);
        AccueilControleur.nombreProduitRupture(nbrProdRupLabel);
        AccueilControleur.nombreProduitExpiration(nbrProdExpLabel);
        AccueilControleur.nombreProduitFaibleStock(nbrProdFaibleStockLabel);
        AccueilControleur.nombreProduitExpires(nbrProDejaExLabel);
        rechargerSortiePanel();
        //
        TableHeaderStyle.styleTable(listeMouvSemaineTable);
        TableHeaderStyle.styleTable(listeMouvMoisTable);
        TableHeaderStyle.styleTable(alrteDetailTable);
        TableHeaderStyle.styleTable(listeMouvJrTable);
        TableHeaderStyle.styleTable(tabPharOrdAttente);
        TableHeaderStyle.styleTable(tabOrdDetailPhar);
        TableHeaderStyle.styleTable(panierProdTable);
        TableHeaderStyle.styleTable(listeMouvementTable);
        TableHeaderStyle.styleTable(listeProdTable);
        TableHeaderStyle.styleTable(rapportMouvTable);
        TableHeaderStyle.styleTable(listePeremptionProdTable);
        TableHeaderStyle.styleTable(listeEtatProduitsTable);

    }

    private void rechargerSortiePanel() {

        // Juste après initComponents();
        tabOrdDetailPhar.setName("tabOrdDetailPhar"); // Attribution nom table ligne-sortie
        tabPharOrdAttente.setName("tabPharOrdAttente"); // Attribution nom table liste ordonnance 
        configurerInterface();  // Tout ce qui concerne le design
        chargerComboOrdonnance();
        rafraichirTableOrdonnance();
        tabOrdDetailPhar.setName("tabOrdDetailPhar");

        //===============TABLE PRODUIT =================================
        tabOrdDetailPhar.setShowVerticalLines(false);
        //Force la table à être vide au lancement
        DefaultTableModel model = (DefaultTableModel) tabOrdDetailPhar.getModel();
        model.setRowCount(0);// Dans le constructeur
        // Ensuite on applique ta configuration générique
        UtilGuiControlleur.configurerTable(tabOrdDetailPhar, actionConsult);

        //==============================================================
    }

    private void chargerComboOrdonnance() {
        try {
            // Chargement des Produits dans le combobox
            ProduitsService prds = new ProduitsService();
            List<Produits> listPrd = prds.trouverPlusieur();
            Utilcontrolleur.chargerEtInitialiserCombo(cbxListProd, listPrd);

            // chargerEtInitialiser(jComboBox4, new ServiceDAO().trouverPlusieurs());
            Utilcontrolleur.preparerCombo(cbxListProd, "Choissisez ou taper le nom du produit...");
            cbxListProd.getEditor().setItem("Choissisez ou tapez le nom du médicament...");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erreur générale de base de données : " + e.getMessage());
        }
    }

    private void configurerInterface() {
        txtDateCreation.setText(DateTraitementServiceAutre.DateFrormatageJjMmAaaa(new Date()));
        // On prépare la table des sorties
        UtilGuiControlleur.preparerTable(tabOrdDetailPhar, actionConsult); // Tableau de l'ordonnance
        UtilGuiControlleur.preparerTable(tabPharOrdAttente, actionConsult); // Ordonnance
    }

    TableActionListener actionConsult = new TableActionListener() {

        @Override
        public void onConsultOrdonnance(Long id, String code, String date, String typeMouv) {

            validerOrd = true;

            mtInit = new Mouvements();
            mtInit.setIdMouv((long) id);
            mtInit.setCodeMouv((String) code);

            PersonneService pss = new PersonneService();
            PrincipalPharmacieFrame.this.patient = pss.obtenirPersonne((long) id);

//            if (typeMouv.equals("attente")) {
//                validerOrdonnance.setEnabled(true);
//            } else {
//                validerOrdonnance.setEnabled(false);
//            }

            PrincipalPharmacieFrame.this.ajouterProduitALordonnance((long) id, code, date);

        }

        @Override
        public void onSupprimerOrdonnance(Object idMouv, Object codeMouv) {
            // Tu pourras implémenter la suppression ici plus tard
            System.out.print("SUPPRESSION ACCEPTEE");
            MouvementsService ms = new MouvementsService();
            if (ms.supprimerMouvementsParCode(String.valueOf(codeMouv))) {
                JOptionPane.showMessageDialog(null, "L'ordonnance num. ### " + codeMouv + " ### supprimée avec succès...!");
            }
        }

        @Override
        public void onSupprimerPers(Object idPers, String nom) {

            int confirm = JOptionPane.showConfirmDialog(null, "Vous voulez supprimer le patient : " + nom + " ?");

            PersonneService service = new PersonneService();
            if (service.supprimerPersonne((long) idPers)) {
                JOptionPane.showMessageDialog(null, "Le patient ### " + nom + " ### supprimé avec succès...!");
            }

        }

        @Override
        public void onConsultOrdPers(Long id, int nbrOrd) {
        }

        @Override
        public void onSupprimerLigne() {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

    };

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        choixMouvbuttonGroup = new javax.swing.ButtonGroup();
        fitreProduitbuttonGroup = new javax.swing.ButtonGroup();
        filtrePeriodiquebuttonGroup = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jLabel37 = new javax.swing.JLabel();
        navigationPrincipalTabbedPanel = new javax.swing.JTabbedPane();
        AccueilPanel = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane5 = new javax.swing.JScrollPane();
        alrteDetailTable = new javax.swing.JTable();
        jLabel49 = new javax.swing.JLabel();
        jLabel50 = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel7 = new javax.swing.JPanel();
        jScrollPane7 = new javax.swing.JScrollPane();
        listeMouvJrTable = new javax.swing.JTable();
        jPanel8 = new javax.swing.JPanel();
        jScrollPane6 = new javax.swing.JScrollPane();
        listeMouvSemaineTable = new javax.swing.JTable();
        jPanel9 = new javax.swing.JPanel();
        jScrollPane8 = new javax.swing.JScrollPane();
        listeMouvMoisTable = new javax.swing.JTable();
        jPanel14 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        nbrProdLabel = new javax.swing.JLabel();
        seuilMinePanel = new javax.swing.JPanel();
        jLabel36 = new javax.swing.JLabel();
        nbrProdFaibleStockLabel = new javax.swing.JLabel();
        rupturePanel = new javax.swing.JPanel();
        jLabel39 = new javax.swing.JLabel();
        nbrProdRupLabel = new javax.swing.JLabel();
        alerteExpirePanel = new javax.swing.JPanel();
        jLabel45 = new javax.swing.JLabel();
        nbrProdExpLabel = new javax.swing.JLabel();
        expiresPanel = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        nbrProDejaExLabel = new javax.swing.JLabel();
        SortiePanel = new javax.swing.JPanel();
        sortiePharmacienNavigation = new javax.swing.JTabbedPane();
        navOrdonnanceAttente = new javax.swing.JPanel();
        jScrollPane10 = new javax.swing.JScrollPane();
        tabPharOrdAttente = new javax.swing.JTable();
        jLabel27 = new javax.swing.JLabel();
        jLabel28 = new javax.swing.JLabel();
        txtRechercheOrdonnance = new javax.swing.JTextField();
        btnExportListOrd = new javax.swing.JButton();
        navValidationOrdonnance = new javax.swing.JPanel();
        jPanel15 = new javax.swing.JPanel();
        jPanel12 = new javax.swing.JPanel();
        jPanel22 = new javax.swing.JPanel();
        txtNomEmb = new javax.swing.JLabel();
        jLabel42 = new javax.swing.JLabel();
        jLabel43 = new javax.swing.JLabel();
        cbxListProd = new javax.swing.JComboBox<>();
        jLabel29 = new javax.swing.JLabel();
        jLabel44 = new javax.swing.JLabel();
        txtQteStock = new javax.swing.JLabel();
        spQteProdLs = new javax.swing.JSpinner();
        jPanel13 = new javax.swing.JPanel();
        jScrollPane11 = new javax.swing.JScrollPane();
        tabOrdDetailPhar = new javax.swing.JTable();
        jLabel30 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        txtNumOrdonnance = new javax.swing.JLabel();
        txtNomPatient = new javax.swing.JLabel();
        txtDateCreation = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        tfMotifMouv1 = new javax.swing.JTextField();
        jLabel34 = new javax.swing.JLabel();
        exporterDetailOrd = new javax.swing.JButton();
        validerOrdonnance = new javax.swing.JButton();
        EntreePanel = new javax.swing.JPanel();
        EntreeNavTabbedPane = new javax.swing.JTabbedPane();
        enregitrementEntreePanel = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        PiecesJointesPanel = new javax.swing.JPanel();
        jButton6 = new javax.swing.JButton();
        jScrollPane15 = new javax.swing.JScrollPane();
        jTable2 = new javax.swing.JTable();
        jScrollPane3 = new javax.swing.JScrollPane();
        panierProdTable = new javax.swing.JTable();
        titrePanierLabel = new javax.swing.JLabel();
        ajouterSurOrdonnanceButton = new javax.swing.JButton();
        viderLePanierButton = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        emballageLabel = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        quantiteStockLabel = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        dateFabricationDateChooser = new com.toedter.calendar.JDateChooser();
        jLabel12 = new javax.swing.JLabel();
        dateExpirationDateChooser = new com.toedter.calendar.JDateChooser();
        jLabel13 = new javax.swing.JLabel();
        produitComboBox = new javax.swing.JComboBox<>();
        nouvelleQuantiteSpinner = new javax.swing.JSpinner();
        jLabel14 = new javax.swing.JLabel();
        idLigneEntreeLabel = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel21 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        codeMouvementLabel = new javax.swing.JLabel();
        autreInfoTextField = new javax.swing.JTextField();
        suppeimerAuPanierButton = new javax.swing.JButton();
        valiserLePanierButton = new javax.swing.JButton();
        historiquePanel = new javax.swing.JPanel();
        titreHistoriqueLabel = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        listeMouvementTable = new javax.swing.JTable();
        suivanMouvtbutton = new javax.swing.JButton();
        pageMouvLabel = new javax.swing.JLabel();
        precedantMouvButton1 = new javax.swing.JButton();
        rechercheMouvementTextField = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        produitPanel = new javax.swing.JPanel();
        navProduitTabbedPane = new javax.swing.JTabbedPane();
        listeProduitPanel = new javax.swing.JPanel();
        jScrollPane4 = new javax.swing.JScrollPane();
        listeProdTable = new javax.swing.JTable();
        rechercheProdTextField = new javax.swing.JTextField();
        titreListeProdLabel = new javax.swing.JLabel();
        nouveauProduitButton = new javax.swing.JButton();
        precendantButton = new javax.swing.JButton();
        suivantbutton = new javax.swing.JButton();
        pageLabel = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        majProduitPanel = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        idProdLabel = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        nomProdTextField = new javax.swing.JTextField();
        jLabel16 = new javax.swing.JLabel();
        emballageProdComboBox = new javax.swing.JComboBox<>();
        jLabel17 = new javax.swing.JLabel();
        nomPtUniteComboBox = new javax.swing.JComboBox<>();
        jLabel18 = new javax.swing.JLabel();
        nombrePcSpinner = new javax.swing.JSpinner();
        jLabel22 = new javax.swing.JLabel();
        seuilMaxSpinner = new javax.swing.JSpinner();
        seuilMinSpinner = new javax.swing.JSpinner();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        etatProdComboBox = new javax.swing.JComboBox<>();
        rayonProdComboBoxComboBox = new javax.swing.JComboBox<>();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jScrollPane9 = new javax.swing.JScrollPane();
        descriptionProdTextArea = new javax.swing.JTextArea();
        photoLabel = new javax.swing.JLabel();
        photoButton = new javax.swing.JButton();
        modifierProdButton = new javax.swing.JButton();
        suppremerProdButton = new javax.swing.JButton();
        urlLabel = new javax.swing.JLabel();
        rapportPanel = new javax.swing.JPanel();
        navRapportTabbedPane = new javax.swing.JTabbedPane();
        jPanel24 = new javax.swing.JPanel();
        titreRapportLabel = new javax.swing.JLabel();
        jScrollPane12 = new javax.swing.JScrollPane();
        listeEtatProduitsTable = new javax.swing.JTable();
        extractionEtatProdButton = new javax.swing.JButton();
        rapportProduitComboBox = new javax.swing.JComboBox<>();
        jPanel20 = new javax.swing.JPanel();
        titreRechecheLotsLabel = new javax.swing.JLabel();
        jScrollPane14 = new javax.swing.JScrollPane();
        listePeremptionProdTable = new javax.swing.JTable();
        enVoieExpButton = new javax.swing.JButton();
        expiresButton = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jPanel25 = new javax.swing.JPanel();
        titreMouvementLabel = new javax.swing.JLabel();
        jScrollPane13 = new javax.swing.JScrollPane();
        rapportMouvTable = new javax.swing.JTable();
        generExcelButton = new javax.swing.JButton();
        typeMouvementComboBox = new javax.swing.JComboBox<>();
        moisMonthChooser = new com.toedter.calendar.JMonthChooser();
        anneeYearChooser = new com.toedter.calendar.JYearChooser();
        rechercherMouvButton = new javax.swing.JButton();
        jPanel19 = new javax.swing.JPanel();
        debutDateChooser = new com.toedter.calendar.JDateChooser();
        jLabel4 = new javax.swing.JLabel();
        jLabel51 = new javax.swing.JLabel();
        finDateChooser = new com.toedter.calendar.JDateChooser();
        jButton3 = new javax.swing.JButton();
        jToolBar1 = new javax.swing.JToolBar();
        jLabel35 = new javax.swing.JLabel();
        nomEtProfilSuLabel = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("GoMed-Pharmacie");
        setIconImage((new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageTableauBord/GoMed_iconBt.jpg"))).getImage());
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        jPanel1.setBackground(new java.awt.Color(1, 165, 250));
        jPanel1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabel37.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel37.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageTableauBord/Banniere espace Pharmacien Gomed.png"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel37, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel37, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        navigationPrincipalTabbedPanel.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        navigationPrincipalTabbedPanel.setFont(new java.awt.Font("Georgia", 1, 20)); // NOI18N
        navigationPrincipalTabbedPanel.setOpaque(true);
        navigationPrincipalTabbedPanel.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                navigationPrincipalTabbedPanelStateChanged(evt);
            }
        });

        AccueilPanel.setBackground(new java.awt.Color(248, 248, 248));

        jPanel4.setBackground(new java.awt.Color(248, 248, 248));
        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "ALERTES", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 13))); // NOI18N

        alrteDetailTable.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        alrteDetailTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "N°", "NOM PROD.", "QTE PROD", "ETAT", "DEPUIS"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane5.setViewportView(alrteDetailTable);

        jLabel49.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel49.setText("La couleur ROUGE pour rupture en stock ");

        jLabel50.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel50.setText("La couleur BLANCHE pour ceux qui ont atteint le seuil min");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane5)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel49)
                    .addComponent(jLabel50))
                .addGap(16, 16, 16))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addComponent(jLabel49)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel50)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
        );

        jPanel6.setBackground(new java.awt.Color(248, 248, 248));
        jPanel6.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "RECENTS MOUVEMENTS", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 13))); // NOI18N

        jTabbedPane1.setForeground(new java.awt.Color(255, 255, 255));
        jTabbedPane1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        listeMouvJrTable.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        listeMouvJrTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "N°", "CODE", "DATE", "TYPE", "ETAT"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        listeMouvJrTable.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jScrollPane7.setViewportView(listeMouvJrTable);

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane7, javax.swing.GroupLayout.DEFAULT_SIZE, 876, Short.MAX_VALUE)
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane7, javax.swing.GroupLayout.DEFAULT_SIZE, 371, Short.MAX_VALUE)
                .addContainerGap())
        );

        jTabbedPane1.addTab("", new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imagePanel/JOURNALIER_V.jpg")), jPanel7); // NOI18N

        listeMouvSemaineTable.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        listeMouvSemaineTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "N°", "CODE", "DATE", "TYPE", "ETAT"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane6.setViewportView(listeMouvSemaineTable);

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane6, javax.swing.GroupLayout.DEFAULT_SIZE, 876, Short.MAX_VALUE)
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane6, javax.swing.GroupLayout.DEFAULT_SIZE, 371, Short.MAX_VALUE)
                .addContainerGap())
        );

        jTabbedPane1.addTab("", new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imagePanel/HEBDOMADAIRE.jpg")), jPanel8, ""); // NOI18N

        listeMouvMoisTable.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        listeMouvMoisTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "N°", "CODE", "DATE", "TYPE", "ETAT"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane8.setViewportView(listeMouvMoisTable);

        javax.swing.GroupLayout jPanel9Layout = new javax.swing.GroupLayout(jPanel9);
        jPanel9.setLayout(jPanel9Layout);
        jPanel9Layout.setHorizontalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane8, javax.swing.GroupLayout.DEFAULT_SIZE, 876, Short.MAX_VALUE)
        );
        jPanel9Layout.setVerticalGroup(
            jPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane8, javax.swing.GroupLayout.DEFAULT_SIZE, 371, Short.MAX_VALUE)
                .addContainerGap())
        );

        jTabbedPane1.addTab("", new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imagePanel/MENSUEL.jpg")), jPanel9); // NOI18N

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane1)
                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jTabbedPane1)
        );

        jPanel14.setBackground(new java.awt.Color(1, 165, 250));
        jPanel14.setBorder(javax.swing.BorderFactory.createEtchedBorder(new java.awt.Color(1, 42, 250), null));
        jPanel14.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                jPanel14MouseReleased(evt);
            }
        });

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageTableauBord/PRODUIT.jpg"))); // NOI18N

        nbrProdLabel.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        nbrProdLabel.setForeground(new java.awt.Color(255, 255, 255));
        nbrProdLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        nbrProdLabel.setText("0");

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 343, Short.MAX_VALUE)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(nbrProdLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(nbrProdLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        seuilMinePanel.setBackground(new java.awt.Color(1, 165, 250));
        seuilMinePanel.setBorder(javax.swing.BorderFactory.createEtchedBorder(new java.awt.Color(1, 42, 250), null));
        seuilMinePanel.setPreferredSize(new java.awt.Dimension(347, 200));
        seuilMinePanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                seuilMinePanelMouseReleased(evt);
            }
        });

        jLabel36.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel36.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageTableauBord/STOCK_FAIBLE.jpg"))); // NOI18N

        nbrProdFaibleStockLabel.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        nbrProdFaibleStockLabel.setForeground(new java.awt.Color(255, 255, 255));
        nbrProdFaibleStockLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        nbrProdFaibleStockLabel.setText("0");

        javax.swing.GroupLayout seuilMinePanelLayout = new javax.swing.GroupLayout(seuilMinePanel);
        seuilMinePanel.setLayout(seuilMinePanelLayout);
        seuilMinePanelLayout.setHorizontalGroup(
            seuilMinePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel36, javax.swing.GroupLayout.DEFAULT_SIZE, 343, Short.MAX_VALUE)
            .addGroup(seuilMinePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(nbrProdFaibleStockLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        seuilMinePanelLayout.setVerticalGroup(
            seuilMinePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(seuilMinePanelLayout.createSequentialGroup()
                .addComponent(jLabel36, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(nbrProdFaibleStockLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        rupturePanel.setBackground(new java.awt.Color(1, 165, 250));
        rupturePanel.setBorder(javax.swing.BorderFactory.createEtchedBorder(new java.awt.Color(1, 42, 250), null));
        rupturePanel.setPreferredSize(new java.awt.Dimension(347, 200));
        rupturePanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                rupturePanelMouseReleased(evt);
            }
        });

        jLabel39.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel39.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel39.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageTableauBord/RUPTURE.jpg"))); // NOI18N

        nbrProdRupLabel.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        nbrProdRupLabel.setForeground(new java.awt.Color(255, 255, 255));
        nbrProdRupLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        nbrProdRupLabel.setText("0");

        javax.swing.GroupLayout rupturePanelLayout = new javax.swing.GroupLayout(rupturePanel);
        rupturePanel.setLayout(rupturePanelLayout);
        rupturePanelLayout.setHorizontalGroup(
            rupturePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(rupturePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(nbrProdRupLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addComponent(jLabel39, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        rupturePanelLayout.setVerticalGroup(
            rupturePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(rupturePanelLayout.createSequentialGroup()
                .addComponent(jLabel39, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(nbrProdRupLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        alerteExpirePanel.setBackground(new java.awt.Color(1, 165, 250));
        alerteExpirePanel.setBorder(javax.swing.BorderFactory.createEtchedBorder(new java.awt.Color(1, 42, 250), null));
        alerteExpirePanel.setPreferredSize(new java.awt.Dimension(347, 200));
        alerteExpirePanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                alerteExpirePanelMouseReleased(evt);
            }
        });

        jLabel45.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel45.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel45.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageTableauBord/ALERTE_EXPIRATION.jpg"))); // NOI18N

        nbrProdExpLabel.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        nbrProdExpLabel.setForeground(new java.awt.Color(255, 255, 255));
        nbrProdExpLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        nbrProdExpLabel.setText("0");

        javax.swing.GroupLayout alerteExpirePanelLayout = new javax.swing.GroupLayout(alerteExpirePanel);
        alerteExpirePanel.setLayout(alerteExpirePanelLayout);
        alerteExpirePanelLayout.setHorizontalGroup(
            alerteExpirePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(alerteExpirePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(nbrProdExpLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addComponent(jLabel45, javax.swing.GroupLayout.DEFAULT_SIZE, 343, Short.MAX_VALUE)
        );
        alerteExpirePanelLayout.setVerticalGroup(
            alerteExpirePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(alerteExpirePanelLayout.createSequentialGroup()
                .addComponent(jLabel45, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(nbrProdExpLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        expiresPanel.setBackground(new java.awt.Color(1, 165, 250));
        expiresPanel.setBorder(javax.swing.BorderFactory.createEtchedBorder(new java.awt.Color(1, 42, 250), null));
        expiresPanel.setPreferredSize(new java.awt.Dimension(347, 200));
        expiresPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                expiresPanelMouseReleased(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageTableauBord/EXPIRER.jpg"))); // NOI18N

        nbrProDejaExLabel.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        nbrProDejaExLabel.setForeground(new java.awt.Color(255, 255, 255));
        nbrProDejaExLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        nbrProDejaExLabel.setText("0");

        javax.swing.GroupLayout expiresPanelLayout = new javax.swing.GroupLayout(expiresPanel);
        expiresPanel.setLayout(expiresPanelLayout);
        expiresPanelLayout.setHorizontalGroup(
            expiresPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(expiresPanelLayout.createSequentialGroup()
                .addGroup(expiresPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(expiresPanelLayout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(nbrProDejaExLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        expiresPanelLayout.setVerticalGroup(
            expiresPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(expiresPanelLayout.createSequentialGroup()
                .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(nbrProDejaExLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout AccueilPanelLayout = new javax.swing.GroupLayout(AccueilPanel);
        AccueilPanel.setLayout(AccueilPanelLayout);
        AccueilPanelLayout.setHorizontalGroup(
            AccueilPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(AccueilPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(AccueilPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(AccueilPanelLayout.createSequentialGroup()
                        .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(AccueilPanelLayout.createSequentialGroup()
                        .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(seuilMinePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(rupturePanel, javax.swing.GroupLayout.PREFERRED_SIZE, 345, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 54, Short.MAX_VALUE)
                        .addComponent(alerteExpirePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(expiresPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        AccueilPanelLayout.setVerticalGroup(
            AccueilPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(AccueilPanelLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(AccueilPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(seuilMinePanel, javax.swing.GroupLayout.DEFAULT_SIZE, 202, Short.MAX_VALUE)
                    .addComponent(rupturePanel, javax.swing.GroupLayout.DEFAULT_SIZE, 202, Short.MAX_VALUE)
                    .addComponent(alerteExpirePanel, javax.swing.GroupLayout.DEFAULT_SIZE, 202, Short.MAX_VALUE)
                    .addComponent(jPanel14, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(expiresPanel, javax.swing.GroupLayout.DEFAULT_SIZE, 202, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(AccueilPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        navigationPrincipalTabbedPanel.addTab("", new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imagePanel/acceuil_v.jpg")), AccueilPanel); // NOI18N

        sortiePharmacienNavigation.setBackground(new java.awt.Color(252, 252, 252));
        sortiePharmacienNavigation.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        sortiePharmacienNavigation.setTabPlacement(javax.swing.JTabbedPane.LEFT);
        sortiePharmacienNavigation.setFont(new java.awt.Font("Candara", 1, 14)); // NOI18N
        sortiePharmacienNavigation.setPreferredSize(new java.awt.Dimension(1460, 669));
        sortiePharmacienNavigation.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                sortiePharmacienNavigationStateChanged(evt);
            }
        });

        navOrdonnanceAttente.setBackground(new java.awt.Color(252, 252, 252));
        navOrdonnanceAttente.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));

        tabPharOrdAttente.setAutoCreateRowSorter(true);
        tabPharOrdAttente.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tabPharOrdAttente.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "id", "N°", "CODE ORDONNANCE", "NOMBRE PRODUIT", "STATUT", "DATE CREATION", "PATIENT", "ACTION"
            }
        ));
        tabPharOrdAttente.setAutoResizeMode(javax.swing.JTable.AUTO_RESIZE_ALL_COLUMNS);
        tabPharOrdAttente.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jScrollPane10.setViewportView(tabPharOrdAttente);

        jLabel27.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel27.setText("Rechercher   :");

        jLabel28.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel28.setForeground(new java.awt.Color(1, 165, 250));
        jLabel28.setText("par numero d'orodonances, par statut de l'ordonnance,  nom du patient, nom d'un medicament prescrit, date creation ");

        txtRechercheOrdonnance.setFont(new java.awt.Font("Cantarell", 0, 13)); // NOI18N
        txtRechercheOrdonnance.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtRechercheOrdonnanceActionPerformed(evt);
            }
        });
        txtRechercheOrdonnance.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtRechercheOrdonnanceKeyReleased(evt);
            }
        });

        btnExportListOrd.setBackground(new java.awt.Color(102, 204, 255));
        btnExportListOrd.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        btnExportListOrd.setForeground(new java.awt.Color(255, 255, 255));
        btnExportListOrd.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/EXPORTER_EN_EXCEL.jpg"))); // NOI18N
        btnExportListOrd.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        btnExportListOrd.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnExportListOrd.setFocusPainted(false);
        btnExportListOrd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExportListOrdActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout navOrdonnanceAttenteLayout = new javax.swing.GroupLayout(navOrdonnanceAttente);
        navOrdonnanceAttente.setLayout(navOrdonnanceAttenteLayout);
        navOrdonnanceAttenteLayout.setHorizontalGroup(
            navOrdonnanceAttenteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, navOrdonnanceAttenteLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnExportListOrd, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(navOrdonnanceAttenteLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(navOrdonnanceAttenteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(navOrdonnanceAttenteLayout.createSequentialGroup()
                        .addComponent(txtRechercheOrdonnance, javax.swing.GroupLayout.DEFAULT_SIZE, 509, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel27)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel28)
                        .addGap(47, 47, 47))
                    .addGroup(navOrdonnanceAttenteLayout.createSequentialGroup()
                        .addComponent(jScrollPane10)
                        .addContainerGap())))
        );
        navOrdonnanceAttenteLayout.setVerticalGroup(
            navOrdonnanceAttenteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(navOrdonnanceAttenteLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(navOrdonnanceAttenteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtRechercheOrdonnance, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel27)
                    .addComponent(jLabel28, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(26, 26, 26)
                .addComponent(jScrollPane10, javax.swing.GroupLayout.DEFAULT_SIZE, 509, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnExportListOrd, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        sortiePharmacienNavigation.addTab("", new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imagePanel/ORDONNANCES_EN_ATTENTE.jpg")), navOrdonnanceAttente); // NOI18N

        jPanel15.setBackground(new java.awt.Color(248, 248, 248));
        jPanel15.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        jPanel15.setMinimumSize(new java.awt.Dimension(0, 550));
        jPanel15.setPreferredSize(new java.awt.Dimension(1165, 550));

        jPanel12.setBackground(new java.awt.Color(252, 252, 252));
        jPanel12.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 5, 5, 5));

        jPanel22.setBackground(new java.awt.Color(255, 255, 255));
        jPanel22.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Information Produit", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N

        txtNomEmb.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtNomEmb.setText("---");

        jLabel42.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel42.setText("Unité           :");

        jLabel43.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel43.setText("Quantité en stock        :");

        cbxListProd.setEditable(true);
        cbxListProd.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        cbxListProd.setMaximumRowCount(30);
        cbxListProd.setAutoscrolls(true);
        cbxListProd.setMinimumSize(new java.awt.Dimension(200, 24));
        cbxListProd.setName(""); // NOI18N
        cbxListProd.setPreferredSize(new java.awt.Dimension(200, 24));
        cbxListProd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxListProdActionPerformed(evt);
            }
        });

        jLabel29.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel29.setText("Qté");

        jLabel44.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel44.setText("Rechercher produit");

        txtQteStock.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtQteStock.setText("---");

        spQteProdLs.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        spQteProdLs.setModel(new javax.swing.SpinnerNumberModel(0, 0, 5, 1));

        javax.swing.GroupLayout jPanel22Layout = new javax.swing.GroupLayout(jPanel22);
        jPanel22.setLayout(jPanel22Layout);
        jPanel22Layout.setHorizontalGroup(
            jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel22Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel44)
                    .addComponent(cbxListProd, javax.swing.GroupLayout.PREFERRED_SIZE, 366, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel22Layout.createSequentialGroup()
                        .addGroup(jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel43)
                            .addComponent(jLabel42))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNomEmb, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtQteStock, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 18, 18)
                .addGroup(jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(spQteProdLs, javax.swing.GroupLayout.DEFAULT_SIZE, 131, Short.MAX_VALUE)
                    .addGroup(jPanel22Layout.createSequentialGroup()
                        .addComponent(jLabel29)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel22Layout.setVerticalGroup(
            jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel22Layout.createSequentialGroup()
                .addGroup(jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel29, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel44, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbxListProd, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(spQteProdLs, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtNomEmb, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel42, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel22Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel43, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtQteStock, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel12Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel22, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(44, 44, 44))
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel22, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel13.setBackground(new java.awt.Color(252, 252, 252));
        jPanel13.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 5, 5, 5));
        jPanel13.setForeground(new java.awt.Color(204, 204, 204));

        jScrollPane11.setBackground(new java.awt.Color(251, 251, 251));
        jScrollPane11.setFont(new java.awt.Font("Century Schoolbook", 1, 14)); // NOI18N

        tabOrdDetailPhar.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        tabOrdDetailPhar.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tabOrdDetailPhar.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Id", "N°", "PRODUIT", "QTE", "UNITE", "ACTION"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tabOrdDetailPhar.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        tabOrdDetailPhar.setGridColor(new java.awt.Color(253, 253, 253));
        tabOrdDetailPhar.setOpaque(false);
        tabOrdDetailPhar.setSelectionBackground(new java.awt.Color(255, 255, 255));
        tabOrdDetailPhar.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        tabOrdDetailPhar.setShowGrid(false);
        tabOrdDetailPhar.setShowHorizontalLines(true);
        tabOrdDetailPhar.setVerifyInputWhenFocusTarget(false);
        tabOrdDetailPhar.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabOrdDetailPharMouseClicked(evt);
            }
        });
        jScrollPane11.setViewportView(tabOrdDetailPhar);

        jLabel30.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel30.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel30.setText("Nom complet du patient :");

        jLabel31.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel31.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel31.setText("Numéro ordonnance :");

        txtNumOrdonnance.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtNumOrdonnance.setText("xxx-xxxxxxxxxx");

        txtNomPatient.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtNomPatient.setText("---");

        txtDateCreation.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtDateCreation.setText("jj-mm-aaaa");

        jLabel32.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel32.setText("Date  :");

        tfMotifMouv1.setBackground(new java.awt.Color(238, 236, 243));
        tfMotifMouv1.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tfMotifMouv1.setText("RAS");
        tfMotifMouv1.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 10, 1, 10));
        tfMotifMouv1.setOpaque(true);

        jLabel34.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel34.setText("Motif :");

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel13Layout.createSequentialGroup()
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel31, javax.swing.GroupLayout.PREFERRED_SIZE, 161, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel30))
                .addGap(23, 23, 23)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addComponent(txtNomPatient, javax.swing.GroupLayout.PREFERRED_SIZE, 312, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 212, Short.MAX_VALUE)
                        .addComponent(jLabel32)
                        .addGap(10, 10, 10)
                        .addComponent(txtDateCreation, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addComponent(txtNumOrdonnance)
                        .addGap(0, 0, Short.MAX_VALUE))))
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(tfMotifMouv1)
                    .addGroup(jPanel13Layout.createSequentialGroup()
                        .addComponent(jLabel34)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addComponent(jScrollPane11)
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel13Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel31)
                    .addComponent(txtNumOrdonnance))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel30)
                    .addComponent(txtNomPatient)
                    .addComponent(txtDateCreation)
                    .addComponent(jLabel32))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 11, Short.MAX_VALUE)
                .addComponent(jLabel34)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(tfMotifMouv1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(25, 25, 25))
        );

        exporterDetailOrd.setFont(new java.awt.Font("Candara", 1, 13)); // NOI18N
        exporterDetailOrd.setForeground(new java.awt.Color(255, 255, 255));
        exporterDetailOrd.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/EXPORTER_EN_EXCEL.jpg"))); // NOI18N
        exporterDetailOrd.setBorder(null);
        exporterDetailOrd.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        exporterDetailOrd.setFocusPainted(false);
        exporterDetailOrd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exporterDetailOrdActionPerformed(evt);
            }
        });

        validerOrdonnance.setFont(new java.awt.Font("Candara", 1, 13)); // NOI18N
        validerOrdonnance.setForeground(new java.awt.Color(255, 255, 255));
        validerOrdonnance.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/VALIDATION_ORDONNANCE.jpg"))); // NOI18N
        validerOrdonnance.setAlignmentX(0.5F);
        validerOrdonnance.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(102, 204, 255)));
        validerOrdonnance.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        validerOrdonnance.setFocusPainted(false);
        validerOrdonnance.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        validerOrdonnance.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                validerOrdonnanceActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
        jPanel15.setLayout(jPanel15Layout);
        jPanel15Layout.setHorizontalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel15Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(exporterDetailOrd, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(27, 27, 27)
                        .addComponent(validerOrdonnance, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())
                    .addGroup(jPanel15Layout.createSequentialGroup()
                        .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, 560, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );
        jPanel15Layout.setVerticalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel15Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel12, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(exporterDetailOrd, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(validerOrdonnance, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        javax.swing.GroupLayout navValidationOrdonnanceLayout = new javax.swing.GroupLayout(navValidationOrdonnance);
        navValidationOrdonnance.setLayout(navValidationOrdonnanceLayout);
        navValidationOrdonnanceLayout.setHorizontalGroup(
            navValidationOrdonnanceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(navValidationOrdonnanceLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel15, javax.swing.GroupLayout.DEFAULT_SIZE, 1469, Short.MAX_VALUE))
        );
        navValidationOrdonnanceLayout.setVerticalGroup(
            navValidationOrdonnanceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(navValidationOrdonnanceLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel15, javax.swing.GroupLayout.DEFAULT_SIZE, 642, Short.MAX_VALUE))
        );

        sortiePharmacienNavigation.addTab("", new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imagePanel/VALIDATION_ORDONNANCE.jpg")), navValidationOrdonnance); // NOI18N

        javax.swing.GroupLayout SortiePanelLayout = new javax.swing.GroupLayout(SortiePanel);
        SortiePanel.setLayout(SortiePanelLayout);
        SortiePanelLayout.setHorizontalGroup(
            SortiePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(SortiePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(sortiePharmacienNavigation, javax.swing.GroupLayout.PREFERRED_SIZE, 1810, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(37, Short.MAX_VALUE))
        );
        SortiePanelLayout.setVerticalGroup(
            SortiePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(SortiePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(sortiePharmacienNavigation, javax.swing.GroupLayout.PREFERRED_SIZE, 650, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        navigationPrincipalTabbedPanel.addTab("", new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imagePanel/sortie_v.jpg")), SortiePanel); // NOI18N

        EntreeNavTabbedPane.setBackground(new java.awt.Color(248, 248, 248));
        EntreeNavTabbedPane.setTabPlacement(javax.swing.JTabbedPane.LEFT);
        EntreeNavTabbedPane.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N

        enregitrementEntreePanel.setBackground(new java.awt.Color(248, 248, 248));

        jLabel1.setBackground(new java.awt.Color(1, 165, 250));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("ENREGISTREMENT DE L'ENTREE");
        jLabel1.setOpaque(true);

        PiecesJointesPanel.setBackground(new java.awt.Color(255, 255, 255));
        PiecesJointesPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(), "Mise au panier du produit", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N

        jButton6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton6.setForeground(new java.awt.Color(255, 255, 255));
        jButton6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/charger_img.jpg"))); // NOI18N
        jButton6.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 1, 5, 1));
        jButton6.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        jTable2.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "N°", "NOM", "URL", "FICHIER"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, true, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane15.setViewportView(jTable2);

        javax.swing.GroupLayout PiecesJointesPanelLayout = new javax.swing.GroupLayout(PiecesJointesPanel);
        PiecesJointesPanel.setLayout(PiecesJointesPanelLayout);
        PiecesJointesPanelLayout.setHorizontalGroup(
            PiecesJointesPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PiecesJointesPanelLayout.createSequentialGroup()
                .addGap(139, 139, 139)
                .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(PiecesJointesPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(PiecesJointesPanelLayout.createSequentialGroup()
                    .addContainerGap()
                    .addComponent(jScrollPane15, javax.swing.GroupLayout.DEFAULT_SIZE, 442, Short.MAX_VALUE)
                    .addContainerGap()))
        );
        PiecesJointesPanelLayout.setVerticalGroup(
            PiecesJointesPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PiecesJointesPanelLayout.createSequentialGroup()
                .addContainerGap(126, Short.MAX_VALUE)
                .addComponent(jButton6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(PiecesJointesPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(PiecesJointesPanelLayout.createSequentialGroup()
                    .addGap(3, 3, 3)
                    .addComponent(jScrollPane15, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addContainerGap(46, Short.MAX_VALUE)))
        );

        panierProdTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "N°", "NOM PRODUIT", "EMBALLAGE", "Qte", "Qte Mouv", "DATE FAB", "DATE EXP", "ACTION"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Boolean.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, true, false, false, false, true
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        panierProdTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panierProdTableMouseClicked(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                panierProdTableMouseReleased(evt);
            }
        });
        jScrollPane3.setViewportView(panierProdTable);

        titrePanierLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titrePanierLabel.setText("PANIER");

        ajouterSurOrdonnanceButton.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        ajouterSurOrdonnanceButton.setForeground(new java.awt.Color(255, 255, 255));
        ajouterSurOrdonnanceButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/AJOUTER_AU_PANIER.jpg"))); // NOI18N
        ajouterSurOrdonnanceButton.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        ajouterSurOrdonnanceButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ajouterSurOrdonnanceButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ajouterSurOrdonnanceButtonActionPerformed(evt);
            }
        });

        viderLePanierButton.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        viderLePanierButton.setForeground(new java.awt.Color(255, 255, 255));
        viderLePanierButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/VIDER_LE_PANIER.jpg"))); // NOI18N
        viderLePanierButton.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        viderLePanierButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        viderLePanierButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viderLePanierButtonActionPerformed(evt);
            }
        });

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(), "Mise au panier du produit", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N

        jLabel19.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel19.setText("Produit :");

        emballageLabel.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        emballageLabel.setText("---");

        jLabel20.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel20.setText("Nom unité :");

        quantiteStockLabel.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        quantiteStockLabel.setText("---");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel10.setText("Stock  :");

        jLabel11.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel11.setText("Date Fab. :");

        dateFabricationDateChooser.setDateFormatString("dd-MM-yyyy");
        dateFabricationDateChooser.setFont(new java.awt.Font("Century Schoolbook", 1, 13)); // NOI18N

        jLabel12.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel12.setText("Date Exp. :");

        dateExpirationDateChooser.setDateFormatString("dd-MM-yyyy");
        dateExpirationDateChooser.setFont(new java.awt.Font("Century Schoolbook", 1, 13)); // NOI18N

        jLabel13.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel13.setText("Qté d'entrée :");

        produitComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                produitComboBoxActionPerformed(evt);
            }
        });

        jLabel14.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel14.setText("ID ligne Select : ");

        idLigneEntreeLabel.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        idLigneEntreeLabel.setForeground(new java.awt.Color(255, 0, 0));
        idLigneEntreeLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        idLigneEntreeLabel.setText("---");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel12)
                            .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(1, 1, 1)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(quantiteStockLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 72, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(jLabel13)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(nouvelleQuantiteSpinner, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                                        .addGap(85, 85, 85)
                                        .addComponent(produitComboBox, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGap(86, 86, 86)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(dateExpirationDateChooser, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addComponent(dateFabricationDateChooser, javax.swing.GroupLayout.PREFERRED_SIZE, 265, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(0, 1, Short.MAX_VALUE))))))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel20)
                        .addGap(104, 104, 104)
                        .addComponent(emballageLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel14)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(idLigneEntreeLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 266, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel14)
                    .addComponent(idLigneEntreeLabel))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(produitComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(1, 1, 1)
                        .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(emballageLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel20, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel11, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(dateFabricationDateChooser, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(dateExpirationDateChooser, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel12))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10, javax.swing.GroupLayout.DEFAULT_SIZE, 22, Short.MAX_VALUE)
                    .addComponent(quantiteStockLabel)
                    .addComponent(nouvelleQuantiteSpinner, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel13, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createEtchedBorder(), "Mise au panier du produit", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N

        jLabel21.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel21.setText("AUTRE INFORMATION :");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel6.setText("ID MOUVEMENT : ");

        codeMouvementLabel.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        codeMouvementLabel.setText("---");

        autreInfoTextField.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(jLabel21))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(codeMouvementLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(autreInfoTextField))
                .addContainerGap())
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(codeMouvementLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(autreInfoTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel21, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(7, Short.MAX_VALUE))
        );

        suppeimerAuPanierButton.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        suppeimerAuPanierButton.setForeground(new java.awt.Color(255, 255, 255));
        suppeimerAuPanierButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/ENLEVER_DU_PANIER.jpg"))); // NOI18N
        suppeimerAuPanierButton.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 5, 5, 5));
        suppeimerAuPanierButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        suppeimerAuPanierButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                suppeimerAuPanierButtonActionPerformed(evt);
            }
        });

        valiserLePanierButton.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        valiserLePanierButton.setForeground(new java.awt.Color(255, 255, 255));
        valiserLePanierButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/VALIDER_PANIER.jpg"))); // NOI18N
        valiserLePanierButton.setToolTipText("");
        valiserLePanierButton.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        valiserLePanierButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        valiserLePanierButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                valiserLePanierButtonActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout enregitrementEntreePanelLayout = new javax.swing.GroupLayout(enregitrementEntreePanel);
        enregitrementEntreePanel.setLayout(enregitrementEntreePanelLayout);
        enregitrementEntreePanelLayout.setHorizontalGroup(
            enregitrementEntreePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, enregitrementEntreePanelLayout.createSequentialGroup()
                .addGroup(enregitrementEntreePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(enregitrementEntreePanelLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(enregitrementEntreePanelLayout.createSequentialGroup()
                        .addGroup(enregitrementEntreePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(enregitrementEntreePanelLayout.createSequentialGroup()
                                .addContainerGap()
                                .addGroup(enregitrementEntreePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(PiecesJointesPanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGroup(enregitrementEntreePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(enregitrementEntreePanelLayout.createSequentialGroup()
                                        .addGap(53, 53, 53)
                                        .addComponent(titrePanierLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 758, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 72, Short.MAX_VALUE)
                                        .addComponent(suppeimerAuPanierButton, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(enregitrementEntreePanelLayout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jScrollPane3))))
                            .addGroup(enregitrementEntreePanelLayout.createSequentialGroup()
                                .addGap(104, 104, 104)
                                .addComponent(ajouterSurOrdonnanceButton)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(viderLePanierButton, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(33, 33, 33)
                                .addComponent(valiserLePanierButton)))
                        .addGap(22, 22, 22)))
                .addContainerGap())
        );
        enregitrementEntreePanelLayout.setVerticalGroup(
            enregitrementEntreePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(enregitrementEntreePanelLayout.createSequentialGroup()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(enregitrementEntreePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(enregitrementEntreePanelLayout.createSequentialGroup()
                        .addGroup(enregitrementEntreePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(titrePanierLabel)
                            .addComponent(suppeimerAuPanierButton, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 540, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(enregitrementEntreePanelLayout.createSequentialGroup()
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(PiecesJointesPanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(enregitrementEntreePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(enregitrementEntreePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(ajouterSurOrdonnanceButton, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(viderLePanierButton, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(valiserLePanierButton))
                .addContainerGap())
        );

        EntreeNavTabbedPane.addTab("", new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imagePanel/ENREG_ENTREE.jpg")), enregitrementEntreePanel); // NOI18N

        historiquePanel.setBackground(new java.awt.Color(248, 248, 248));

        titreHistoriqueLabel.setBackground(new java.awt.Color(1, 165, 250));
        titreHistoriqueLabel.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        titreHistoriqueLabel.setForeground(new java.awt.Color(255, 255, 255));
        titreHistoriqueLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titreHistoriqueLabel.setText("HISTORIQUE DES ENTREES");
        titreHistoriqueLabel.setOpaque(true);

        listeMouvementTable.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        listeMouvementTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "N°", "CODE ", "Nbr PROD", "DATE ", "IDENTIFIANT"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, true, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        listeMouvementTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                listeMouvementTableMouseClicked(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                listeMouvementTableMouseReleased(evt);
            }
        });
        jScrollPane1.setViewportView(listeMouvementTable);

        suivanMouvtbutton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/SUIVANT.jpg"))); // NOI18N
        suivanMouvtbutton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        suivanMouvtbutton.setPreferredSize(new java.awt.Dimension(150, 30));
        suivanMouvtbutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                suivanMouvtbuttonActionPerformed(evt);
            }
        });

        pageMouvLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pageMouvLabel.setText("---");

        precedantMouvButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/PRECEDENT.jpg"))); // NOI18N
        precedantMouvButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        precedantMouvButton1.setPreferredSize(new java.awt.Dimension(150, 30));
        precedantMouvButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                precedantMouvButton1ActionPerformed(evt);
            }
        });

        rechercheMouvementTextField.setCursor(new java.awt.Cursor(java.awt.Cursor.TEXT_CURSOR));
        rechercheMouvementTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rechercheMouvementTextFieldActionPerformed(evt);
            }
        });
        rechercheMouvementTextField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                rechercheMouvementTextFieldKeyReleased(evt);
            }
        });

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setText("Faire la recherche par le code du mouvement ");

        javax.swing.GroupLayout historiquePanelLayout = new javax.swing.GroupLayout(historiquePanel);
        historiquePanel.setLayout(historiquePanelLayout);
        historiquePanelLayout.setHorizontalGroup(
            historiquePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, historiquePanelLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(historiquePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(historiquePanelLayout.createSequentialGroup()
                        .addComponent(rechercheMouvementTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 501, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel3))
                    .addComponent(titreHistoriqueLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 1551, javax.swing.GroupLayout.PREFERRED_SIZE)))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, historiquePanelLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(historiquePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, historiquePanelLayout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1521, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(31, 31, 31))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, historiquePanelLayout.createSequentialGroup()
                        .addComponent(precedantMouvButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(pageMouvLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(suivanMouvtbutton, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(501, 501, 501))))
        );
        historiquePanelLayout.setVerticalGroup(
            historiquePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(historiquePanelLayout.createSequentialGroup()
                .addComponent(titreHistoriqueLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(historiquePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(rechercheMouvementTextField, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 550, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(historiquePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(historiquePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(precedantMouvButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(pageMouvLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(suivanMouvtbutton, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        EntreeNavTabbedPane.addTab("", new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imagePanel/HISTORIQUES.jpg")), historiquePanel); // NOI18N

        javax.swing.GroupLayout EntreePanelLayout = new javax.swing.GroupLayout(EntreePanel);
        EntreePanel.setLayout(EntreePanelLayout);
        EntreePanelLayout.setHorizontalGroup(
            EntreePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(EntreePanelLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(EntreeNavTabbedPane)
                .addContainerGap())
        );
        EntreePanelLayout.setVerticalGroup(
            EntreePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, EntreePanelLayout.createSequentialGroup()
                .addComponent(EntreeNavTabbedPane)
                .addContainerGap())
        );

        navigationPrincipalTabbedPanel.addTab("", new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imagePanel/entree_v.jpg")), EntreePanel); // NOI18N

        navProduitTabbedPane.setTabPlacement(javax.swing.JTabbedPane.LEFT);
        navProduitTabbedPane.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N

        listeProduitPanel.setBackground(new java.awt.Color(255, 255, 255));

        listeProdTable.setFont(new java.awt.Font("Century Schoolbook", 0, 13)); // NOI18N
        listeProdTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "N°", "NOM PRODUIT", "EMBALLAGE", "UNITE EMBALLAGE", "Qte STOCK", "SEUIL MAX", "SEIL MIN", "RAYON"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, true, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        listeProdTable.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                listeProdTableMouseClicked(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                listeProdTableMouseReleased(evt);
            }
        });
        jScrollPane4.setViewportView(listeProdTable);

        rechercheProdTextField.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        rechercheProdTextField.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rechercheProdTextFieldActionPerformed(evt);
            }
        });
        rechercheProdTextField.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                rechercheProdTextFieldKeyReleased(evt);
            }
        });

        titreListeProdLabel.setBackground(new java.awt.Color(1, 165, 250));
        titreListeProdLabel.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        titreListeProdLabel.setForeground(new java.awt.Color(255, 255, 255));
        titreListeProdLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titreListeProdLabel.setText("LISTE DES PRODUITS");
        titreListeProdLabel.setOpaque(true);

        nouveauProduitButton.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        nouveauProduitButton.setForeground(new java.awt.Color(255, 255, 255));
        nouveauProduitButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/NOUVEAU_PRODUIT.jpg"))); // NOI18N
        nouveauProduitButton.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 10, 5, 10));
        nouveauProduitButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        nouveauProduitButton.setPreferredSize(new java.awt.Dimension(250, 35));
        nouveauProduitButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nouveauProduitButtonActionPerformed(evt);
            }
        });

        precendantButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/PRECEDENT.jpg"))); // NOI18N
        precendantButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        precendantButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                precendantButtonActionPerformed(evt);
            }
        });

        suivantbutton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/SUIVANT.jpg"))); // NOI18N
        suivantbutton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        suivantbutton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                suivantbuttonActionPerformed(evt);
            }
        });

        pageLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pageLabel.setText("---");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setText("RECHERCHE");

        javax.swing.GroupLayout listeProduitPanelLayout = new javax.swing.GroupLayout(listeProduitPanel);
        listeProduitPanel.setLayout(listeProduitPanelLayout);
        listeProduitPanelLayout.setHorizontalGroup(
            listeProduitPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, listeProduitPanelLayout.createSequentialGroup()
                .addGap(0, 574, Short.MAX_VALUE)
                .addComponent(precendantButton, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pageLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(suivantbutton, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(572, 572, 572))
            .addGroup(listeProduitPanelLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(listeProduitPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(listeProduitPanelLayout.createSequentialGroup()
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(rechercheProdTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 473, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(nouveauProduitButton, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(titreListeProdLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.Alignment.TRAILING))
                .addContainerGap())
        );
        listeProduitPanelLayout.setVerticalGroup(
            listeProduitPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(listeProduitPanelLayout.createSequentialGroup()
                .addComponent(titreListeProdLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(listeProduitPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(nouveauProduitButton, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(listeProduitPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(rechercheProdTextField, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)))
                .addGap(12, 12, 12)
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 544, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(listeProduitPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(pageLabel, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(suivantbutton, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(precendantButton, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        navProduitTabbedPane.addTab("", new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imagePanel/Liste_Produit.jpg")), listeProduitPanel); // NOI18N

        jPanel10.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel8.setBackground(new java.awt.Color(1, 165, 250));
        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("MISE A JOUR PRODUIT");
        jLabel8.setOpaque(true);

        jLabel9.setFont(new java.awt.Font("Century Schoolbook", 1, 16)); // NOI18N
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel9.setText("ID PRODUIT : ");

        idProdLabel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        idProdLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        idProdLabel.setText("---");

        jLabel15.setFont(new java.awt.Font("Century Schoolbook", 1, 16)); // NOI18N
        jLabel15.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel15.setText("NOM : ");

        nomProdTextField.setFont(new java.awt.Font("Century Schoolbook", 0, 14)); // NOI18N

        jLabel16.setFont(new java.awt.Font("Century Schoolbook", 1, 16)); // NOI18N
        jLabel16.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel16.setText("EMBALLAGE : ");

        emballageProdComboBox.setFont(new java.awt.Font("Century Schoolbook", 0, 14)); // NOI18N

        jLabel17.setFont(new java.awt.Font("Century Schoolbook", 1, 16)); // NOI18N
        jLabel17.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel17.setText("NOM Pt UNITE : ");

        nomPtUniteComboBox.setFont(new java.awt.Font("Century Schoolbook", 0, 14)); // NOI18N
        nomPtUniteComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Plaquette", "Ampoule" }));
        nomPtUniteComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nomPtUniteComboBoxActionPerformed(evt);
            }
        });

        jLabel18.setFont(new java.awt.Font("Century Schoolbook", 1, 16)); // NOI18N
        jLabel18.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel18.setText("NOMBRE DE PIECE : ");

        nombrePcSpinner.setFont(new java.awt.Font("Century Schoolbook", 0, 14)); // NOI18N

        jLabel22.setFont(new java.awt.Font("Century Schoolbook", 1, 16)); // NOI18N
        jLabel22.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel22.setText("SEUIL MAX : ");

        seuilMaxSpinner.setFont(new java.awt.Font("Century Schoolbook", 0, 14)); // NOI18N

        seuilMinSpinner.setFont(new java.awt.Font("Century Schoolbook", 0, 14)); // NOI18N

        jLabel23.setFont(new java.awt.Font("Century Schoolbook", 1, 16)); // NOI18N
        jLabel23.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel23.setText("SEUIL MIN : ");

        jLabel24.setFont(new java.awt.Font("Century Schoolbook", 1, 16)); // NOI18N
        jLabel24.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel24.setText("ETAT :");

        etatProdComboBox.setFont(new java.awt.Font("Century Schoolbook", 0, 16)); // NOI18N
        etatProdComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Actif", "Non-actif", "null" }));

        rayonProdComboBoxComboBox.setFont(new java.awt.Font("Century Schoolbook", 1, 16)); // NOI18N
        rayonProdComboBoxComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rayonProdComboBoxComboBoxActionPerformed(evt);
            }
        });

        jLabel25.setFont(new java.awt.Font("Century Schoolbook", 1, 16)); // NOI18N
        jLabel25.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel25.setText("RAYON : ");

        jLabel26.setFont(new java.awt.Font("Century Schoolbook", 1, 16)); // NOI18N
        jLabel26.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel26.setText("DESCRIPTION : ");

        descriptionProdTextArea.setColumns(20);
        descriptionProdTextArea.setFont(new java.awt.Font("Century Schoolbook", 0, 14)); // NOI18N
        descriptionProdTextArea.setRows(5);
        jScrollPane9.setViewportView(descriptionProdTextArea);

        photoLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        photoLabel.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        photoButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/charger_img.jpg"))); // NOI18N
        photoButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        photoButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                photoButtonActionPerformed(evt);
            }
        });

        modifierProdButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/MODIFIER.jpg"))); // NOI18N
        modifierProdButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        modifierProdButton.setPreferredSize(new java.awt.Dimension(200, 35));
        modifierProdButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                modifierProdButtonActionPerformed(evt);
            }
        });

        suppremerProdButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/SUPPRIMER.jpg"))); // NOI18N
        suppremerProdButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        suppremerProdButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                suppremerProdButtonActionPerformed(evt);
            }
        });

        urlLabel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        urlLabel.setText("---");

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addGap(153, 153, 153)
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel10Layout.createSequentialGroup()
                                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addComponent(jLabel18, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel22, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel10Layout.createSequentialGroup()
                                        .addComponent(jLabel24, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGap(40, 40, 40)))
                                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel10Layout.createSequentialGroup()
                                        .addGap(40, 40, 40)
                                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(seuilMinSpinner, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                .addComponent(seuilMaxSpinner)
                                                .addComponent(nombrePcSpinner, javax.swing.GroupLayout.PREFERRED_SIZE, 171, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addGap(0, 0, Short.MAX_VALUE))
                                    .addComponent(etatProdComboBox, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 405, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel10Layout.createSequentialGroup()
                                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(jLabel25, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel26, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel17, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel16, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jLabel15, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(jLabel9, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 183, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(idProdLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(rayonProdComboBoxComboBox, javax.swing.GroupLayout.Alignment.TRAILING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jScrollPane9, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(nomPtUniteComboBox, javax.swing.GroupLayout.Alignment.TRAILING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(nomProdTextField, javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(emballageProdComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 405, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel10Layout.createSequentialGroup()
                        .addGap(404, 404, 404)
                        .addComponent(modifierProdButton, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(suppremerProdButton, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(106, 106, 106)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
                        .addComponent(photoButton, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(262, 262, 262))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(urlLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 456, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(photoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 465, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(114, 114, 114))))
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
                        .addComponent(photoLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 544, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(idProdLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel9))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(nomProdTextField, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel15))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(emballageProdComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel16))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(nomPtUniteComboBox, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel17, javax.swing.GroupLayout.Alignment.TRAILING))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel18)
                            .addComponent(nombrePcSpinner, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(seuilMaxSpinner, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel22))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(seuilMinSpinner, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel23))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(etatProdComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel24))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(rayonProdComboBoxComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel25))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane9, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
                                .addComponent(jLabel26)
                                .addGap(71, 71, 71)))
                        .addGap(36, 36, 36)))
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel10Layout.createSequentialGroup()
                        .addComponent(urlLabel)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(photoButton, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(11, 11, 11))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
                        .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(suppremerProdButton, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(modifierProdButton, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18))))
        );

        javax.swing.GroupLayout majProduitPanelLayout = new javax.swing.GroupLayout(majProduitPanel);
        majProduitPanel.setLayout(majProduitPanelLayout);
        majProduitPanelLayout.setHorizontalGroup(
            majProduitPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, majProduitPanelLayout.createSequentialGroup()
                .addContainerGap(69, Short.MAX_VALUE)
                .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36))
        );
        majProduitPanelLayout.setVerticalGroup(
            majProduitPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        navProduitTabbedPane.addTab("", new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imagePanel/MAJ_Produits.jpg")), majProduitPanel); // NOI18N

        javax.swing.GroupLayout produitPanelLayout = new javax.swing.GroupLayout(produitPanel);
        produitPanel.setLayout(produitPanelLayout);
        produitPanelLayout.setHorizontalGroup(
            produitPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(produitPanelLayout.createSequentialGroup()
                .addComponent(navProduitTabbedPane)
                .addContainerGap())
        );
        produitPanelLayout.setVerticalGroup(
            produitPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(produitPanelLayout.createSequentialGroup()
                .addComponent(navProduitTabbedPane)
                .addContainerGap())
        );

        navigationPrincipalTabbedPanel.addTab("", new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imagePanel/produits_v.jpg")), produitPanel); // NOI18N

        navRapportTabbedPane.setTabPlacement(javax.swing.JTabbedPane.LEFT);
        navRapportTabbedPane.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        titreRapportLabel.setBackground(new java.awt.Color(1, 165, 250));
        titreRapportLabel.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        titreRapportLabel.setForeground(new java.awt.Color(255, 255, 255));
        titreRapportLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titreRapportLabel.setText("LISTE DES PRODUITS");
        titreRapportLabel.setOpaque(true);

        listeEtatProduitsTable.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        listeEtatProduitsTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "N°", "Nom", "EMBALLAGE", "Unité/ Enb", "Nbr. Pièce", "Qté Stock", "S. Max", "S.Min", "Date MAJ"
            }
        ));
        jScrollPane12.setViewportView(listeEtatProduitsTable);

        extractionEtatProdButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/EXPORTER_EN_EXCEL.jpg"))); // NOI18N
        extractionEtatProdButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        extractionEtatProdButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                extractionEtatProdButtonActionPerformed(evt);
            }
        });

        rapportProduitComboBox.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        rapportProduitComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "TOUS LES PRODUITS", "SEUIL CRITIQUE", "RUPTURE" }));
        rapportProduitComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rapportProduitComboBoxActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel24Layout = new javax.swing.GroupLayout(jPanel24);
        jPanel24.setLayout(jPanel24Layout);
        jPanel24Layout.setHorizontalGroup(
            jPanel24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel24Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(titreRapportLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel24Layout.createSequentialGroup()
                        .addComponent(jScrollPane12, javax.swing.GroupLayout.DEFAULT_SIZE, 1602, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(jPanel24Layout.createSequentialGroup()
                        .addComponent(rapportProduitComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 254, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(extractionEtatProdButton, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );
        jPanel24Layout.setVerticalGroup(
            jPanel24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel24Layout.createSequentialGroup()
                .addComponent(titreRapportLabel)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(extractionEtatProdButton, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rapportProduitComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(12, 12, 12)
                .addComponent(jScrollPane12, javax.swing.GroupLayout.PREFERRED_SIZE, 581, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        navRapportTabbedPane.addTab("", new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imagePanel/STOCKS_PROD.jpg")), jPanel24); // NOI18N

        titreRechecheLotsLabel.setBackground(new java.awt.Color(1, 165, 250));
        titreRechecheLotsLabel.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        titreRechecheLotsLabel.setForeground(new java.awt.Color(255, 255, 255));
        titreRechecheLotsLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titreRechecheLotsLabel.setText("LISTE DES LOTS DEJA EXPIRES");
        titreRechecheLotsLabel.setOpaque(true);

        listePeremptionProdTable.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        listePeremptionProdTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "N°", "Produit", "Code Mouv", "Qte Rst", "Date Fab", "Date Exp", "Date Entree"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jScrollPane14.setViewportView(listePeremptionProdTable);

        enVoieExpButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/EN_VOIE_EXPIRATION.jpg"))); // NOI18N
        enVoieExpButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        enVoieExpButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                enVoieExpButtonActionPerformed(evt);
            }
        });

        expiresButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/EXPIRES.jpg"))); // NOI18N
        expiresButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        expiresButton.setPreferredSize(new java.awt.Dimension(250, 30));
        expiresButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                expiresButtonActionPerformed(evt);
            }
        });

        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/EXPORTER_EN_EXCEL.jpg"))); // NOI18N
        jButton2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton2.setPreferredSize(new java.awt.Dimension(250, 35));
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel20Layout = new javax.swing.GroupLayout(jPanel20);
        jPanel20.setLayout(jPanel20Layout);
        jPanel20Layout.setHorizontalGroup(
            jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel20Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(titreRechecheLotsLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jScrollPane14, javax.swing.GroupLayout.DEFAULT_SIZE, 1602, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel20Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(enVoieExpButton, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(expiresButton, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jButton2, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel20Layout.setVerticalGroup(
            jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel20Layout.createSequentialGroup()
                .addComponent(titreRechecheLotsLabel)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane14, javax.swing.GroupLayout.PREFERRED_SIZE, 569, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 16, Short.MAX_VALUE)
                .addGroup(jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(expiresButton, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(enVoieExpButton, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        navRapportTabbedPane.addTab("", new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imagePanel/PEREMPTION.jpg")), jPanel20); // NOI18N

        titreMouvementLabel.setBackground(new java.awt.Color(1, 165, 250));
        titreMouvementLabel.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        titreMouvementLabel.setForeground(new java.awt.Color(255, 255, 255));
        titreMouvementLabel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        titreMouvementLabel.setText("LISTE DES MOUVEMENTS");
        titreMouvementLabel.setOpaque(true);

        rapportMouvTable.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        rapportMouvTable.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "N°", "CODE", "Nbr Prod", "TYPE", "DATE", "ETAT"
            }
        ));
        jScrollPane13.setViewportView(rapportMouvTable);

        generExcelButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/EXPORTER_EN_EXCEL.jpg"))); // NOI18N
        generExcelButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        generExcelButton.setPreferredSize(new java.awt.Dimension(250, 35));
        generExcelButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                generExcelButtonActionPerformed(evt);
            }
        });

        typeMouvementComboBox.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        typeMouvementComboBox.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "TOUS LES MOUVEMENT", "ENTREE", "SORTIE" }));
        typeMouvementComboBox.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                typeMouvementComboBoxMouseClicked(evt);
            }
            public void mousePressed(java.awt.event.MouseEvent evt) {
                typeMouvementComboBoxMousePressed(evt);
            }
        });
        typeMouvementComboBox.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                typeMouvementComboBoxActionPerformed(evt);
            }
        });
        typeMouvementComboBox.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                typeMouvementComboBoxKeyPressed(evt);
            }
        });

        moisMonthChooser.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        rechercherMouvButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/RECHERCHE.jpg"))); // NOI18N
        rechercherMouvButton.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        rechercherMouvButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rechercherMouvButtonActionPerformed(evt);
            }
        });

        jPanel19.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Rechercher aussi par intervale de date", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N

        debutDateChooser.setDateFormatString("dd-MM-yyyy");
        debutDateChooser.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel4.setText("DU");

        jLabel51.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel51.setText("AU");

        finDateChooser.setDateFormatString("dd-MM-yyyy");
        finDateChooser.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jButton3.setFont(new java.awt.Font("Century Schoolbook", 1, 12)); // NOI18N
        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/AFFICHER.jpg"))); // NOI18N
        jButton3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel19Layout = new javax.swing.GroupLayout(jPanel19);
        jPanel19.setLayout(jPanel19Layout);
        jPanel19Layout.setHorizontalGroup(
            jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel19Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel51))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(finDateChooser, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                    .addComponent(debutDateChooser, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel19Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(59, 59, 59))
        );
        jPanel19Layout.setVerticalGroup(
            jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel19Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel4)
                    .addComponent(debutDateChooser, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(13, 13, 13)
                .addGroup(jPanel19Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(finDateChooser, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel51))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 7, Short.MAX_VALUE)
                .addComponent(jButton3, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jPanel25Layout = new javax.swing.GroupLayout(jPanel25);
        jPanel25.setLayout(jPanel25Layout);
        jPanel25Layout.setHorizontalGroup(
            jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel25Layout.createSequentialGroup()
                .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(titreMouvementLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel25Layout.createSequentialGroup()
                        .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel25Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jPanel19, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED))
                            .addGroup(jPanel25Layout.createSequentialGroup()
                                .addGap(33, 33, 33)
                                .addComponent(generExcelButton, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 60, Short.MAX_VALUE)))
                        .addComponent(jScrollPane13, javax.swing.GroupLayout.PREFERRED_SIZE, 1265, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
            .addGroup(jPanel25Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(typeMouvementComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 217, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(moisMonthChooser, javax.swing.GroupLayout.PREFERRED_SIZE, 124, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(anneeYearChooser, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(rechercherMouvButton, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel25Layout.setVerticalGroup(
            jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel25Layout.createSequentialGroup()
                .addComponent(titreMouvementLabel)
                .addGap(18, 18, 18)
                .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(typeMouvementComboBox, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(anneeYearChooser, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(moisMonthChooser, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(rechercherMouvButton, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel25Layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(jScrollPane13, javax.swing.GroupLayout.DEFAULT_SIZE, 578, Short.MAX_VALUE))
                    .addGroup(jPanel25Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jPanel19, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(generExcelButton, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );

        navRapportTabbedPane.addTab("", new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imagePanel/RAPPORT_MOUVEMENTS.jpg")), jPanel25); // NOI18N

        javax.swing.GroupLayout rapportPanelLayout = new javax.swing.GroupLayout(rapportPanel);
        rapportPanel.setLayout(rapportPanelLayout);
        rapportPanelLayout.setHorizontalGroup(
            rapportPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(rapportPanelLayout.createSequentialGroup()
                .addComponent(navRapportTabbedPane)
                .addContainerGap())
        );
        rapportPanelLayout.setVerticalGroup(
            rapportPanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(rapportPanelLayout.createSequentialGroup()
                .addComponent(navRapportTabbedPane)
                .addContainerGap())
        );

        navigationPrincipalTabbedPanel.addTab("", new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imagePanel/rapports_v.jpg")), rapportPanel); // NOI18N

        jToolBar1.setBackground(new java.awt.Color(248, 248, 248));
        jToolBar1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jToolBar1.setRollover(true);

        jLabel35.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel35.setText("©2026 Direction générale de la dette publique (DGDP) | GoMed");
        jToolBar1.add(jLabel35);

        nomEtProfilSuLabel.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        nomEtProfilSuLabel.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        nomEtProfilSuLabel.setText("---");

        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/deconnexion_v2.png"))); // NOI18N
        jButton1.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        jButton1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton1.setFocusPainted(false);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jToolBar1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(nomEtProfilSuLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(navigationPrincipalTabbedPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(nomEtProfilSuLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(navigationPrincipalTabbedPanel, javax.swing.GroupLayout.PREFERRED_SIZE, 718, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jToolBar1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void rechercheMouvementTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rechercheMouvementTextFieldActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_rechercheMouvementTextFieldActionPerformed

    private void produitComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_produitComboBoxActionPerformed
        // TODO add your handling code here:
        EntreeControleur.selectedProduit(produitComboBox, emballageLabel, quantiteStockLabel);
    }//GEN-LAST:event_produitComboBoxActionPerformed

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        // TODO add your handling code here:
        AccueilControleur.afficheInfoUser(nomEtProfilSuLabel, su);
//        ProduitControleur.afficherProduitParPagination(listeProdTable, pageLabel, precendantButton, suivantbutton, pageActuelle);
        ProduitControleur.rechercheProduitParNomPagination(listeProdTable, pageLabel, precendantButton, suivantbutton, pageActuelle, rechercheProdTextField, titreListeProdLabel);
//        EntreeControleur.chargerHistoriqueEntrees(listeMouvementTable);
        EntreeControleur.rechercheMouvementParNomPagination(listeMouvementTable, pageMouvLabel, precedantMouvButton1, suivanMouvtbutton, pageMouv, rechercheMouvementTextField, titreHistoriqueLabel);
        EntreeControleur.chargerProduit(produitComboBox);
        AutoCompleteDecorator.decorate(produitComboBox);
        AutoCompleteDecorator.decorate(cbxListProd);
        ProduitControleur.chargerRayonProd(rayonProdComboBoxComboBox);
        ProduitControleur.chargerEmballageProd(emballageProdComboBox);
        RapportControleur.AfficherToutProduit(listeEtatProduitsTable);
        RapportControleur.produitExpireEtBientotFiltre(listePeremptionProdTable);
        RapportControleur.chargerTousMouv(rapportMouvTable);


    }//GEN-LAST:event_formWindowOpened

    private void rechercheProdTextFieldKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_rechercheProdTextFieldKeyReleased
        // TODO add your handling code here:
//        ProduitControleur.rechercheProduit2(listeProdTable, rechercheProdTextField);
        ProduitControleur.rechercheProduitParNomPagination(listeProdTable, pageLabel, precendantButton, suivantbutton, pageActuelle, rechercheProdTextField, titreListeProdLabel);
    }//GEN-LAST:event_rechercheProdTextFieldKeyReleased

    private void ajouterSurOrdonnanceButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ajouterSurOrdonnanceButtonActionPerformed
        // TODO add your handling code here:
        mouvO = EntreeControleur.ajouterDansPanier(panierProdTable, produitComboBox, nouvelleQuantiteSpinner, quantiteStockLabel, dateFabricationDateChooser, dateExpirationDateChooser, emballageLabel, mouvO);
    }//GEN-LAST:event_ajouterSurOrdonnanceButtonActionPerformed

    private void valiserLePanierButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_valiserLePanierButtonActionPerformed
        // TODO add your handling code here:
        setMouvO(EntreeControleur.enregistrerPanierEntree(panierProdTable, mouvO, autreInfoTextField, codeMouvementLabel, su));
        ProduitControleur.AfficherProduit(listeProdTable);
        AccueilControleur.detailAlertes(alrteDetailTable);
        AccueilControleur.mouvementDuJour(listeMouvJrTable);
        AccueilControleur.mouvementDeSemaine(listeMouvSemaineTable);
        AccueilControleur.mouvementDuMois(listeMouvMoisTable);
        AccueilControleur.nombreProduitRupture(nbrProdRupLabel);

    }//GEN-LAST:event_valiserLePanierButtonActionPerformed

    private void suppeimerAuPanierButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_suppeimerAuPanierButtonActionPerformed
        // TODO add your handling code here:
        mouvO = EntreeControleur.supprimerDansOrdonnance(panierProdTable, mouvO);
    }//GEN-LAST:event_suppeimerAuPanierButtonActionPerformed

    private void viderLePanierButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viderLePanierButtonActionPerformed
        // TODO add your handling code here:
        mouvO = EntreeControleur.viderPanierTable(panierProdTable, mouvO, codeMouvementLabel, valiserLePanierButton, titrePanierLabel);
    }//GEN-LAST:event_viderLePanierButtonActionPerformed

    private void panierProdTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panierProdTableMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_panierProdTableMouseClicked

    private void listeMouvementTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_listeMouvementTableMouseClicked
        // TODO add your handling code here:

    }//GEN-LAST:event_listeMouvementTableMouseClicked

    private void rechercheMouvementTextFieldKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_rechercheMouvementTextFieldKeyReleased
        // TODO add your handling code here:
        EntreeControleur.rechercheMouvementParNomPagination(listeMouvementTable, pageMouvLabel, precedantMouvButton1, suivanMouvtbutton, pageMouv, rechercheMouvementTextField, titreHistoriqueLabel);
    }//GEN-LAST:event_rechercheMouvementTextFieldKeyReleased

    private void nouveauProduitButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nouveauProduitButtonActionPerformed
        // TODO add your handling code here:
        AjouterProduitDialog apd = new AjouterProduitDialog(this, "AJPUTER PRODUIT", true);
        apd.setVisible(true);
    }//GEN-LAST:event_nouveauProduitButtonActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        this.dispose();
        ConnexionFrame connexionFrame = new ConnexionFrame();
        connexionFrame.setVisible(true);
        
    }//GEN-LAST:event_jButton1ActionPerformed

    private void nomPtUniteComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nomPtUniteComboBoxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nomPtUniteComboBoxActionPerformed

    private void rayonProdComboBoxComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rayonProdComboBoxComboBoxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_rayonProdComboBoxComboBoxActionPerformed

    private void photoButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_photoButtonActionPerformed
        // TODO add your handling code here:
        ProduitControleur.chargermentImage(photoLabel, urlLabel);
    }//GEN-LAST:event_photoButtonActionPerformed

    private void modifierProdButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_modifierProdButtonActionPerformed
        // TODO add your handling code here:
        try {
            ProduitControleur.modifierUnProduitPrep(idProdLabel, nomProdTextField, descriptionProdTextArea, emballageProdComboBox, rayonProdComboBoxComboBox, nomPtUniteComboBox, etatProdComboBox, seuilMaxSpinner, seuilMinSpinner, nombrePcSpinner, urlLabel);
        } catch (RuntimeException e) {
            JOptionPane.showMessageDialog(null, "Erreur \n" + e.getMessage());
        }
    }//GEN-LAST:event_modifierProdButtonActionPerformed

    private void suppremerProdButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_suppremerProdButtonActionPerformed
        // TODO add your handling code here:
        ProduitControleur.suppressionProduit(listeProdTable, navProduitTabbedPane);
        ProduitControleur.AfficherProduit(listeProdTable);
    }//GEN-LAST:event_suppremerProdButtonActionPerformed

    private void listeProdTableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_listeProdTableMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_listeProdTableMouseClicked

    private void navigationPrincipalTabbedPanelStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_navigationPrincipalTabbedPanelStateChanged
        // TODO add your handling code here:
        if (navigationPrincipalTabbedPanel.getSelectedIndex() == 1) {
            System.out.print("Onglet :: Sortie");
        }
        if (navigationPrincipalTabbedPanel.getSelectedIndex() == 2) {
            System.out.print("Onglet :: Entree");
        }
    }//GEN-LAST:event_navigationPrincipalTabbedPanelStateChanged

    private void txtRechercheOrdonnanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtRechercheOrdonnanceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtRechercheOrdonnanceActionPerformed

    private void txtRechercheOrdonnanceKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtRechercheOrdonnanceKeyReleased
        // TODO add your handling code here:
        Utilcontrolleur.rechercherMotifTable(txtRechercheOrdonnance, tabPharOrdAttente);
    }//GEN-LAST:event_txtRechercheOrdonnanceKeyReleased

    private void cbxListProdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxListProdActionPerformed
        // TODO add your handling code here:
        medisys.couche01_dao.entites.Produits produitSelection = SortiePanelControlleur.gererSelectionProduit((JComboBox<Object>) (Object) cbxListProd);
        affichageInfoProduitDocteur(produitSelection, txtNomEmb, txtQteStock);
    }//GEN-LAST:event_cbxListProdActionPerformed

    private void tabOrdDetailPharMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabOrdDetailPharMouseClicked
        // TODO add your handling code here:

        // 1. On récupère le modèle et l'index
        DefaultTableModel model = (DefaultTableModel) tabOrdDetailPhar.getModel();
        int index = tabOrdDetailPhar.getSelectedRow();

        // Sécurité : on ne fait rien si aucune ligne n'est réellement sélectionnée
        if (index == -1) {
            return;
        }

        try {
            Produits prod = new Produits();
            long idForce = Long.parseLong(model.getValueAt(index, 0).toString());

            prod.setIdProd(idForce);

            String indexElement = model.getValueAt(index, 1).toString(); // La position de la ligne selectionnée

            JOptionPane.showMessageDialog(this, "Index de la ligne : " + indexElement);
            prod.setNomProd(model.getValueAt(index, 2).toString());

            Object qteObj = model.getValueAt(index, 3);
            int qte = Integer.parseInt(qteObj.toString());
            prod.setQuantiteStockProd(qte);

            String unite = model.getValueAt(index, 5).toString();
            prod.setNomEmballage(unite);

            spQteProdLs.setValue(qte);

            // 4. Mise à jour de la ComboBox
            cbxListProd.setSelectedItem(prod.getNomProd()); // Utilise le nom plutôt que toString()

        } catch (Exception e) {
            System.err.println("Erreur lors du clic tableau : " + e.getMessage());
        }
    }//GEN-LAST:event_tabOrdDetailPharMouseClicked

    private void sortiePharmacienNavigationStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_sortiePharmacienNavigationStateChanged
        // TODO add your handling code here:

        if (sortiePharmacienNavigation.getSelectedIndex() == 2) {

            System.out.print("Sortie > Onglet :: Liste des ordonnanaces");
            cbxListProd.getEditor().setItem("Choissisez ou tapez le nom du médicament...");
            rafraichirTableOrdonnance();
        }
        if (sortiePharmacienNavigation.getSelectedIndex() == 1) {
            System.out.print("Sortie > Onglet :: Validation ordonnance");
            cbxListProd.getEditor().setItem("Choissisez ou tapez le nom du médicament...");
        }
    }//GEN-LAST:event_sortiePharmacienNavigationStateChanged

    private void validerOrdonnanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_validerOrdonnanceActionPerformed

        String operationUtilisateur = "valider l'ordonnance";

        DefaultTableModel model = (DefaultTableModel) tabOrdDetailPhar.getModel();
        if (model.getRowCount() == 0) {
            JOptionPane.showMessageDialog(null, "La liste est vide.");
            return;
        }

        try {

            Mouvements mv = new Mouvements();

            if (this.validerOrd) {

                MouvementsService ms = new MouvementsService();
                LigneSortiesService lss = new LigneSortiesService();
                List<LigneSorties> lls = lss.detailsOrdPourValider(mtInit.getIdMouv());

                ms.validerMouvementsSortie(mtInit, lls);
                mtInit.setEtatMouv("valide");
                mv = ms.modifierEtatMouvements(mtInit);

            }
        } catch (HeadlessException e) {
            JOptionPane.showMessageDialog(this, "Erreur : " + e.getMessage());
        } finally {

            this.validerOrd = false;
            this.mtInit = null;
            model.setRowCount(0);
            patient = null;

            OrdonnanceControleur.afficherEntete(this, "xxx-xxxxxxxxxx", "---", "jj-mm-aaaa");
            rafraichirTableOrdonnance();
            PrincipalDocteurFrame pdf = new PrincipalDocteurFrame();

            SysJournalOperationService sjos = new SysJournalOperationService();
            sjos.journalisationOperation(operationUtilisateur, su);
            pdf.configurerResumeOrdonnanceTabDoubleclick();
            pdf.raffaichirAffichagePageListOrdonnance();
            pdf.raffraichirAffichagePageListAgent();
            AccueilControleur.mouvementDuJour(listeMouvJrTable);
            AccueilControleur.mouvementDeSemaine(listeMouvSemaineTable);
            AccueilControleur.mouvementDuMois(listeMouvMoisTable);
        }
    }//GEN-LAST:event_validerOrdonnanceActionPerformed

    private void suivantbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_suivantbuttonActionPerformed
        // TODO add your handling code here:
        pageActuelle++;
//        ProduitControleur.afficherProduitParPagination(listeProdTable, pageLabel, precendantButton, suivantbutton, pageActuelle);
        ProduitControleur.rechercheProduitParNomPagination(listeProdTable, pageLabel, precendantButton, suivantbutton, pageActuelle, rechercheProdTextField, titreListeProdLabel);
    }//GEN-LAST:event_suivantbuttonActionPerformed

    private void precendantButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_precendantButtonActionPerformed
        // TODO add your handling code here:
        if (pageActuelle > 1) {
            pageActuelle--;
//            ProduitControleur.afficherProduitParPagination(listeProdTable, pageLabel, precendantButton, suivantbutton, pageActuelle);
            ProduitControleur.rechercheProduitParNomPagination(listeProdTable, pageLabel, precendantButton, suivantbutton, pageActuelle, rechercheProdTextField, titreListeProdLabel);
        }

    }//GEN-LAST:event_precendantButtonActionPerformed

    private void rechercheProdTextFieldActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rechercheProdTextFieldActionPerformed
        // TODO add your handling code here:

    }//GEN-LAST:event_rechercheProdTextFieldActionPerformed

    private void extractionEtatProdButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_extractionEtatProdButtonActionPerformed
        // TODO add your handling code here:
        RapportControleur.genererUnFichierExcelPourTousProduit(listeEtatProduitsTable, pageLabel);
    }//GEN-LAST:event_extractionEtatProdButtonActionPerformed

    private void generExcelButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_generExcelButtonActionPerformed
        // TODO add your handling code here:
        ProduitControleur.genererUnFichierExcelPourTousContratsTrouves(rapportMouvTable, titreListeProdLabel);
    }//GEN-LAST:event_generExcelButtonActionPerformed

    private void exporterDetailOrdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exporterDetailOrdActionPerformed
        // TODO add your handling code here:
        if (tabOrdDetailPhar.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Impossible d'exporter, car l'ordonnance est vide : Aucun produit sur la liste !");
            return;
        }

        // 2. Appeler la méthode de ton contrôleur
        // Remplace "jTableAgents" par le nom de ta JTable dans NetBeans
        String nomDuFichier = "Rapport_Medisys_Details_ordonnance";

        // On appelle la méthode statique que nous avons créée
        ExcelManipulationService.genererUnFichierExcelDepuisJTable(tabOrdDetailPhar, nomDuFichier);

        JOptionPane.showMessageDialog(this, "Exportation Réussie avec succès. Le nom de fichier est : " + nomDuFichier);
    }//GEN-LAST:event_exporterDetailOrdActionPerformed

    private void jPanel14MouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel14MouseReleased
        // TODO add your handling code here:
        RapportControleur.AfficherToutProduit(listeEtatProduitsTable);
        navigationPrincipalTabbedPanel.setSelectedIndex(4);
        navRapportTabbedPane.setSelectedIndex(0);
    }//GEN-LAST:event_jPanel14MouseReleased

    private void seuilMinePanelMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_seuilMinePanelMouseReleased
        // TODO add your handling code here:
        RapportControleur.AfficherProduitAtteintSeuilMinFiltre(listeEtatProduitsTable, titreRapportLabel);
        navigationPrincipalTabbedPanel.setSelectedIndex(4);
        navRapportTabbedPane.setSelectedIndex(0);
    }//GEN-LAST:event_seuilMinePanelMouseReleased

    private void rupturePanelMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_rupturePanelMouseReleased
        // TODO add your handling code here:
        RapportControleur.AfficherProduitRuptureFiltre(listeEtatProduitsTable, titreRapportLabel);
        navigationPrincipalTabbedPanel.setSelectedIndex(4);
        navRapportTabbedPane.setSelectedIndex(0);
    }//GEN-LAST:event_rupturePanelMouseReleased

    private void expiresButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_expiresButtonActionPerformed
        // TODO add your handling code here:
        RapportControleur.produitExpireFiltre(listePeremptionProdTable, titreRechecheLotsLabel);
    }//GEN-LAST:event_expiresButtonActionPerformed

    private void expiresPanelMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_expiresPanelMouseReleased
        // TODO add your handling code here:
        RapportControleur.produitExpireFiltre(listePeremptionProdTable, titreRechecheLotsLabel);
        navigationPrincipalTabbedPanel.setSelectedIndex(4);
        navRapportTabbedPane.setSelectedIndex(1);
    }//GEN-LAST:event_expiresPanelMouseReleased

    private void enVoieExpButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_enVoieExpButtonActionPerformed
        // TODO add your handling code here:
        RapportControleur.produitExpireBientotFiltre(listePeremptionProdTable, titreRechecheLotsLabel);
    }//GEN-LAST:event_enVoieExpButtonActionPerformed

    private void alerteExpirePanelMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_alerteExpirePanelMouseReleased
        // TODO add your handling code here:
        RapportControleur.produitExpireBientotFiltre(listePeremptionProdTable, titreRechecheLotsLabel);
        navigationPrincipalTabbedPanel.setSelectedIndex(4);
        navRapportTabbedPane.setSelectedIndex(1);
    }//GEN-LAST:event_alerteExpirePanelMouseReleased

    private void listeProdTableMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_listeProdTableMouseReleased
        // TODO add your handling code here:
        if (evt.getClickCount() == 2) {
            // Récupérer dynamiquement la table qui a reçu le clic
            try {
                ProduitControleur.tableProduitClicked(listeProdTable, photoLabel, idProdLabel, nomProdTextField, emballageProdComboBox, rayonProdComboBoxComboBox, seuilMaxSpinner, seuilMinSpinner, nombrePcSpinner, nomPtUniteComboBox, etatProdComboBox, descriptionProdTextArea, navProduitTabbedPane);
            } catch (RuntimeException e) {
                JOptionPane.showMessageDialog(null, "Attention \n" + e.getMessage());
            }

        }
    }//GEN-LAST:event_listeProdTableMouseReleased

    private void listeMouvementTableMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_listeMouvementTableMouseReleased
        // TODO add your handling code here:
        if (evt.getClickCount() == 2) {
            mouvO = EntreeControleur.chargerDetailMouvementDepuisTable(EntreeNavTabbedPane, listeMouvementTable, panierProdTable, codeMouvementLabel, valiserLePanierButton, titrePanierLabel);
        }
    }//GEN-LAST:event_listeMouvementTableMouseReleased

    private void panierProdTableMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panierProdTableMouseReleased
        // TODO add your handling code here:
        if (evt.getClickCount() == 2) {
            EntreeControleur.panierProdClicked(panierProdTable, idLigneEntreeLabel, emballageLabel, dateFabricationDateChooser, dateExpirationDateChooser, produitComboBox, nouvelleQuantiteSpinner);
        }
    }//GEN-LAST:event_panierProdTableMouseReleased

    private void typeMouvementComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_typeMouvementComboBoxActionPerformed
        // TODO add your handling code here:
        RapportControleur.chargerTouParTypeMouv(rapportMouvTable, typeMouvementComboBox, titreMouvementLabel);
    }//GEN-LAST:event_typeMouvementComboBoxActionPerformed

    private void typeMouvementComboBoxMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_typeMouvementComboBoxMouseClicked
        // TODO add your handling code here:
//        RapportControleur.chargerTouParTypeMouv(rapportMouvTable, typeMouvementComboBox);
    }//GEN-LAST:event_typeMouvementComboBoxMouseClicked

    private void typeMouvementComboBoxKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_typeMouvementComboBoxKeyPressed
        // TODO add your handling code here:
//          RapportControleur.chargerTouParTypeMouv(rapportMouvTable, typeMouvementComboBox);
    }//GEN-LAST:event_typeMouvementComboBoxKeyPressed

    private void typeMouvementComboBoxMousePressed(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_typeMouvementComboBoxMousePressed
        // TODO add your handling code here:

    }//GEN-LAST:event_typeMouvementComboBoxMousePressed

    private void rechercherMouvButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rechercherMouvButtonActionPerformed
        // TODO add your handling code here:
        RapportControleur.rechercherParMoisAnne(rapportMouvTable, typeMouvementComboBox, moisMonthChooser, anneeYearChooser, titreMouvementLabel);
    }//GEN-LAST:event_rechercherMouvButtonActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        RapportControleur.rechercherParIntervalaDade(rapportMouvTable, typeMouvementComboBox, debutDateChooser, finDateChooser, titreMouvementLabel);
    }//GEN-LAST:event_jButton3ActionPerformed

    private void rapportProduitComboBoxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rapportProduitComboBoxActionPerformed
        // TODO add your handling code here:
        RapportControleur.rechercheProdParEtaStock(listeEtatProduitsTable, titreRapportLabel, rapportProduitComboBox);
    }//GEN-LAST:event_rapportProduitComboBoxActionPerformed

    private void suivanMouvtbuttonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_suivanMouvtbuttonActionPerformed
        // TODO add your handling code here:
        pageMouv++;
//        ProduitControleur.afficherProduitParPagination(listeProdTable, pageLabel, precendantButton, suivantbutton, pageActuelle);
        EntreeControleur.rechercheMouvementParNomPagination(listeMouvementTable, pageMouvLabel, precedantMouvButton1, suivanMouvtbutton, pageMouv, rechercheMouvementTextField, titreHistoriqueLabel);
    }//GEN-LAST:event_suivanMouvtbuttonActionPerformed

    private void precedantMouvButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_precedantMouvButton1ActionPerformed
        // TODO add your handling code here:
        if (pageMouv > 1) {
            pageMouv--;
//            ProduitControleur.afficherProduitParPagination(listeProdTable, pageLabel, precendantButton, suivantbutton, pageActuelle);
            EntreeControleur.rechercheMouvementParNomPagination(listeMouvementTable, pageMouvLabel, precedantMouvButton1, suivanMouvtbutton, pageMouv, rechercheMouvementTextField, titreHistoriqueLabel);
        }
    }//GEN-LAST:event_precedantMouvButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        ProduitControleur.genererUnFichierExcelPourTousContratsTrouves(listePeremptionProdTable, titreListeProdLabel);
    }//GEN-LAST:event_jButton2ActionPerformed

    private void btnExportListOrdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExportListOrdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnExportListOrdActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        // TODO add your handling code here:
        AffichageImageDialog aImg = new AffichageImageDialog(this, true,mouvO);
        aImg.setVisible(true);
        //
        this.dispose();
    }//GEN-LAST:event_jButton6ActionPerformed

    private void rafraichirTableOrdonnance() {
        // Une seule ligne pour tout charger
        MouvementsService ms = new MouvementsService();
        //chargerDonneesTable(jTable6, ms.trouverParOrdonnanceMedecin());

        chargerDonneesTable(tabPharOrdAttente, ms.trouverOrdonnanceMedecin());
    }

    private void afficheEntete(String codeMouv, String nomPatient, String dateCreation) {
        if (nomPatient == null) {
            this.txtDateCreation.setText("---");
            return;
        }
        if (codeMouv == null) {
            return;
        }

        this.txtNumOrdonnance.setText(codeMouv);
        this.txtDateCreation.setText(dateCreation);
        this.txtNomPatient.setText(nomPatient);
    }

    // =============================================================================
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
//        try {
//            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
//                if ("Metal".equals(info.getName())) {
//                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
//                    break;
//                }
//            }
//        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
//            logger.log(java.util.logging.Level.SEVERE, null, ex);
//        }

//
        //</editor-fold>
        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new PrincipalPharmacieFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel AccueilPanel;
    private javax.swing.JTabbedPane EntreeNavTabbedPane;
    private javax.swing.JPanel EntreePanel;
    private javax.swing.JPanel PiecesJointesPanel;
    private javax.swing.JPanel SortiePanel;
    private javax.swing.JButton ajouterSurOrdonnanceButton;
    private javax.swing.JPanel alerteExpirePanel;
    private javax.swing.JTable alrteDetailTable;
    private com.toedter.calendar.JYearChooser anneeYearChooser;
    private javax.swing.JTextField autreInfoTextField;
    private javax.swing.JButton btnExportListOrd;
    private javax.swing.JComboBox<String> cbxListProd;
    private javax.swing.ButtonGroup choixMouvbuttonGroup;
    private javax.swing.JLabel codeMouvementLabel;
    private com.toedter.calendar.JDateChooser dateExpirationDateChooser;
    private com.toedter.calendar.JDateChooser dateFabricationDateChooser;
    private com.toedter.calendar.JDateChooser debutDateChooser;
    private javax.swing.JTextArea descriptionProdTextArea;
    private javax.swing.JLabel emballageLabel;
    private javax.swing.JComboBox<EmballageProduit> emballageProdComboBox;
    private javax.swing.JButton enVoieExpButton;
    private javax.swing.JPanel enregitrementEntreePanel;
    private javax.swing.JComboBox<String> etatProdComboBox;
    private javax.swing.JButton expiresButton;
    private javax.swing.JPanel expiresPanel;
    private javax.swing.JButton exporterDetailOrd;
    private javax.swing.JButton extractionEtatProdButton;
    private javax.swing.ButtonGroup filtrePeriodiquebuttonGroup;
    private com.toedter.calendar.JDateChooser finDateChooser;
    private javax.swing.ButtonGroup fitreProduitbuttonGroup;
    private javax.swing.JButton generExcelButton;
    private javax.swing.JPanel historiquePanel;
    private javax.swing.JLabel idLigneEntreeLabel;
    private javax.swing.JLabel idProdLabel;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel50;
    private javax.swing.JLabel jLabel51;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel19;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel20;
    private javax.swing.JPanel jPanel22;
    private javax.swing.JPanel jPanel24;
    private javax.swing.JPanel jPanel25;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane10;
    private javax.swing.JScrollPane jScrollPane11;
    private javax.swing.JScrollPane jScrollPane12;
    private javax.swing.JScrollPane jScrollPane13;
    private javax.swing.JScrollPane jScrollPane14;
    private javax.swing.JScrollPane jScrollPane15;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JScrollPane jScrollPane9;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JTable jTable2;
    private javax.swing.JToolBar jToolBar1;
    private javax.swing.JTable listeEtatProduitsTable;
    private javax.swing.JTable listeMouvJrTable;
    private javax.swing.JTable listeMouvMoisTable;
    private javax.swing.JTable listeMouvSemaineTable;
    private javax.swing.JTable listeMouvementTable;
    private javax.swing.JTable listePeremptionProdTable;
    private javax.swing.JTable listeProdTable;
    private javax.swing.JPanel listeProduitPanel;
    private javax.swing.JPanel majProduitPanel;
    private javax.swing.JButton modifierProdButton;
    private com.toedter.calendar.JMonthChooser moisMonthChooser;
    private javax.swing.JPanel navOrdonnanceAttente;
    private javax.swing.JTabbedPane navProduitTabbedPane;
    private javax.swing.JTabbedPane navRapportTabbedPane;
    private javax.swing.JPanel navValidationOrdonnance;
    private javax.swing.JTabbedPane navigationPrincipalTabbedPanel;
    private javax.swing.JLabel nbrProDejaExLabel;
    private javax.swing.JLabel nbrProdExpLabel;
    private javax.swing.JLabel nbrProdFaibleStockLabel;
    private javax.swing.JLabel nbrProdLabel;
    private javax.swing.JLabel nbrProdRupLabel;
    private javax.swing.JLabel nomEtProfilSuLabel;
    private javax.swing.JTextField nomProdTextField;
    private javax.swing.JComboBox<String> nomPtUniteComboBox;
    private javax.swing.JSpinner nombrePcSpinner;
    private javax.swing.JButton nouveauProduitButton;
    private javax.swing.JSpinner nouvelleQuantiteSpinner;
    private javax.swing.JLabel pageLabel;
    private javax.swing.JLabel pageMouvLabel;
    private javax.swing.JTable panierProdTable;
    private javax.swing.JButton photoButton;
    private javax.swing.JLabel photoLabel;
    private javax.swing.JButton precedantMouvButton1;
    private javax.swing.JButton precendantButton;
    private javax.swing.JComboBox<Produit> produitComboBox;
    private javax.swing.JPanel produitPanel;
    private javax.swing.JLabel quantiteStockLabel;
    private javax.swing.JTable rapportMouvTable;
    private javax.swing.JPanel rapportPanel;
    private javax.swing.JComboBox<String> rapportProduitComboBox;
    private javax.swing.JComboBox<Rayon> rayonProdComboBoxComboBox;
    private javax.swing.JTextField rechercheMouvementTextField;
    private javax.swing.JTextField rechercheProdTextField;
    private javax.swing.JButton rechercherMouvButton;
    private javax.swing.JPanel rupturePanel;
    private javax.swing.JSpinner seuilMaxSpinner;
    private javax.swing.JSpinner seuilMinSpinner;
    private javax.swing.JPanel seuilMinePanel;
    private javax.swing.JTabbedPane sortiePharmacienNavigation;
    private javax.swing.JSpinner spQteProdLs;
    private javax.swing.JButton suivanMouvtbutton;
    private javax.swing.JButton suivantbutton;
    private javax.swing.JButton suppeimerAuPanierButton;
    private javax.swing.JButton suppremerProdButton;
    private javax.swing.JTable tabOrdDetailPhar;
    private javax.swing.JTable tabPharOrdAttente;
    private javax.swing.JTextField tfMotifMouv1;
    private javax.swing.JLabel titreHistoriqueLabel;
    private javax.swing.JLabel titreListeProdLabel;
    private javax.swing.JLabel titreMouvementLabel;
    private javax.swing.JLabel titrePanierLabel;
    private javax.swing.JLabel titreRapportLabel;
    private javax.swing.JLabel titreRechecheLotsLabel;
    public javax.swing.JLabel txtDateCreation;
    private javax.swing.JLabel txtNomEmb;
    public javax.swing.JLabel txtNomPatient;
    public javax.swing.JLabel txtNumOrdonnance;
    private javax.swing.JLabel txtQteStock;
    private javax.swing.JTextField txtRechercheOrdonnance;
    private javax.swing.JComboBox<String> typeMouvementComboBox;
    private javax.swing.JLabel urlLabel;
    private javax.swing.JButton validerOrdonnance;
    private javax.swing.JButton valiserLePanierButton;
    private javax.swing.JButton viderLePanierButton;
    // End of variables declaration//GEN-END:variables

    @Override
    public JLabel getTxtNumOrdonnance() {
        return txtNumOrdonnance;
    }

    @Override
    public JLabel getTxtNomPatient() {
        return txtNomPatient;
    }

    @Override
    public JLabel getTxtDateCreation() {
        return txtDateCreation;
    }

    @Override
    public void ajouterProduitALordonnance(Long idMouv, String codeMouv, String dateMouv) {

        LigneSortiesService service = new LigneSortiesService();
        Map<LigneSorties, IndicationsMed> map = service.getDetailOrdonnance(idMouv);

        Object[][] data = Utilcontrolleur.genererDataDepuisMap(map, this.tabOrdDetailPhar);

        if (data == null || data.length == 0) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "L'ordonnance ne contient aucun produit.",
                    "Détails vides",
                    javax.swing.JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        chargerDonneesTable(tabOrdDetailPhar, data);
        afficheEntete(String.valueOf(codeMouv), String.valueOf(patient.getNomPers()), String.valueOf(dateMouv));

        sortiePharmacienNavigation.setSelectedIndex(1);
        tabOrdDetailPhar.requestFocus();
    }
}
