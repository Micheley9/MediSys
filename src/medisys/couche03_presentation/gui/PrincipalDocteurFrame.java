/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package medisys.couche03_presentation.gui;

import java.awt.HeadlessException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import medisys.couche01_dao.dao.PersonnesDAO;
import medisys.couche01_dao.dao.ProduitsDAO;
import medisys.couche01_dao.entiteSys.SysUtilisateur;
import medisys.couche01_dao.entites.IndicationsMed;
import medisys.couche01_dao.entites.LigneSorties;
import medisys.couche01_dao.entites.Mouvements;
import medisys.couche01_dao.entites.Personnes;
import medisys.couche01_dao.entites.Produits;
import medisys.couche02_service.MouvementsService;
import static medisys.couche02_service.autreService.CodeGenerateur.genererCodeUnique;
import medisys.couche02_service.autreService.DateTraitementServiceAutre;
import medisys.couche02_service.autreService.ExcelManipulationService;
import medisys.couche02_service.autreService.TableHeaderStyle;
import medisys.couche02_services.LigneSortiesService;
import medisys.couche02_services.PaginationTable;
import medisys.couche02_services.PersonneService;
import medisys.couche03_presentation.controleurGui.PrincipalPharmacieControleurs.ProduitControleur;
import medisys.couche03_presentation.controlleur.AccueilControleur;
import medisys.couche03_presentation.controlleur.OrdonnanceControleur;
import medisys.couche03_presentation.controlleur.SortiePanelControlleur;
import static medisys.couche03_presentation.controlleur.SortiePanelControlleur.affichageInfoProduitDocteur;
import medisys.couche03_presentation.controlleur.TableauBord;
import medisys.couche03_presentation.controlleur.interfaces.IActionMouvement;
import medisys.couche03_presentation.controlleur.interfaces.IOrdonnanceEntete;
import medisys.couche03_presentation.controlleur.interfaces.TableActionListener;
import medisys.couche03_presentation.controlleur.utilControlleurs.UtilGuiControlleur;
import static medisys.couche03_presentation.controlleur.utilControlleurs.UtilGuiControlleur.renumeroterLignes;
import medisys.couche03_presentation.controlleur.utilControlleurs.Utilcontrolleur;
import static medisys.couche03_presentation.controlleur.utilControlleurs.Utilcontrolleur.chargerDonneesTable;
import org.jdesktop.swingx.autocomplete.AutoCompleteDecorator;

/**
 *
 * @author HP ELITEBOOK
 */
public class PrincipalDocteurFrame extends javax.swing.JFrame implements IOrdonnanceEntete, IActionMouvement {

    //
    SysUtilisateur su = new SysUtilisateur();

    public SysUtilisateur getSu() {
        return su;
    }

    public void setSu(SysUtilisateur su) {
        this.su = su;
    }

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PrincipalDocteurFrame.class.getName());
    private String statutActuel = "Tous";
    private final int lignesParPage = 15;
    private int pageActuelle = 1;
    private boolean persExist = false;
    private boolean persInclusOrd = false;
    private boolean modifierOrd = false;
    private List<Produits> listProds = new ArrayList<>();
    private List<LigneSorties> listLs = new ArrayList<>();
    private List<IndicationsMed> listInds = new ArrayList<>();
    private Mouvements mvt = null;
    private Personnes patient = null;

    /**
     * Creates new form PrincipalDocteurFrame
     */
    public PrincipalDocteurFrame() {
        initComponents();

        // Juste après initComponents();
        tabOrdDetail.setName("tabOrdDetail"); // Attribution nom table Ordonnance detail
        tabListAgent.setName("tabListAgent"); // Attribution nom table liste agent
        tabDocOrdAttente.setName("tabDocOrdAttente"); // Attribution nom table liste ordonnance
        tabResumeJournalier.setName("tabResumeJournalier");
        tabResumeHebdomadaire.setName("tabResumeHebdomadaire");
        tabResumeMensuel.setName("tabResumeMensuel");
        configurerInterface();  // Tout ce qui concerne le design
        chargerComboOrdonnance();
        rafraichirTableOrdonnance();
        rafraichirTableAgent();
        desactiverBtnDetailOrdonnance();
        AutoCompleteDecorator.decorate(cbxListPers);
        AutoCompleteDecorator.decorate(cbxListProd);
        chargementTableauBord();
        configurerResumeOrdonnanceTabDoubleclick();
        //
        TableHeaderStyle.styleTable(tabDocOrdAttente);
        TableHeaderStyle.styleTable(tabListAgent);
        TableHeaderStyle.styleTable(tabOrdDetail);
        TableHeaderStyle.styleTable(tabResumeHebdomadaire);
        TableHeaderStyle.styleTable(tabResumeJournalier);
        TableHeaderStyle.styleTable(tabResumeMensuel);
        
        
    }

    public void configurerResumeOrdonnanceTabDoubleclick() {
        java.awt.event.MouseAdapter doubleClickAction = new java.awt.event.MouseAdapter() {
            @Override
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    // Récupérer dynamiquement la table qui a reçu le clic
                    javax.swing.JTable sourceTable = (javax.swing.JTable) evt.getSource();

                    voirOrdonnanceResume(sourceTable);

                }
            }
        };
        tabResumeJournalier.addMouseListener(doubleClickAction);
        tabResumeHebdomadaire.addMouseListener(doubleClickAction);
        tabResumeMensuel.addMouseListener(doubleClickAction);
    }

    private void chargementTableauBord() {
        
        appliquerFiltreOrdonnanceParPeriode("Journalier", this.tabResumeJournalier, "Liste des ordonnances de la journée");
        txtMarkerOrdonnanceAttente.setText("" + TableauBord.ordonnanceAttente());
        txtMarkerPersConsulter.setText("" + TableauBord.patientConsulterJour());
        txtMarkerPersConsulterMoi.setText("" + TableauBord.ordonnanceMois());
        txtMarkerPersOrdonnanceTous.setText("" + TableauBord.toutesOrdonnance());
        txtMarkerPersConsulterSemaine.setText("" + TableauBord.patientConsulterSemaine());
        txtMarkerOrdonnanceSemaine.setText("" + TableauBord.ordonnanceSemaine());
    }

    /**
     *
     * @return
     */
    public JLabel getTxtNumOrdonnance() {
        return txtNumOrdonnance;
    }

    public JLabel getTxtNomPatient() {
        return txtNomPatient;
    }

    /**
     *
     * @return
     */
    public JLabel getTxtDateCreation() {
        return txtDateCreation;
    }

    public boolean getPersExist() {
        return persExist;
    }

    private void configurerInterface() {
        txtDateCreation.setText(DateTraitementServiceAutre.DateFrormatageJjMmAaaa(new Date()));
        //txtResumeOrdonnance.setText("Liste des ordonnances de la journée");
        UtilGuiControlleur.preparerTable(tabOrdDetail, actionConsult); // Tableau de l'ordonnance
        UtilGuiControlleur.preparerTable(tabListAgent, actionConsult); // Agents
        UtilGuiControlleur.preparerTable(tabResumeJournalier, actionConsult); // Ordonnance : Resumé TABLEAU DE BORD
        UtilGuiControlleur.preparerTable(tabResumeHebdomadaire, actionConsult); // Ordonnance : Resumé TABLEAU DE BORD
        UtilGuiControlleur.preparerTable(tabResumeMensuel, actionConsult); // Ordonnance : Resumé TABLEAU DE BORD
        UtilGuiControlleur.preparerTable(tabDocOrdAttente, actionConsult); // Ordonnance
    }

    private void chargerComboOrdonnance() {
        try {
            // Chargement des Produits dans le combobox
            Utilcontrolleur.chargerEtInitialiserCombo(cbxListProd, new ProduitsDAO().trouverPlusieurs());

            // Chargement des Patients dans le combobox
            Utilcontrolleur.chargerEtInitialiserCombo(cbxListPers, new PersonnesDAO().trouverPlusieurs());

            // chargerEtInitialiser(jComboBox4, new ServiceDAO().trouverPlusieurs());
            Utilcontrolleur.preparerCombo(cbxListProd, "Choissisez ou taper le nom du produit...");
            Utilcontrolleur.preparerCombo(cbxListPers, "Choissisez ou taper le nom de l'agent...");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Erreur générale de base de données : " + e.getMessage());
        }
    }

    private void rafraichirTableOrdonnance() {

        MouvementsService ms = new MouvementsService();
        Object[][] data = ms.trouverOrdonnanceMedecin();
        chargerDonneesTable(tabDocOrdAttente, data);
        this.txtRechercheTitreListOrdonnance.setText("Liste des ordonnances pour les differents patient (Agents ou stagiaires) :  " + data.length + " item(s) trouvé(s).");
    }

    private void rafraichirTableAgent() {
        // Une seule ligne pour tout charger
        PersonneService ps = new PersonneService();
        chargerDonneesTable(tabListAgent, ps.getDonneesPaginees(pageActuelle, lignesParPage));
        raffraichirAffichagePageListAgent();
    }

    private void reinitInfoProd() {

        cbxListProd.getEditor().setItem("Choissisez ou tapez le nom du médicament..."); // Pour le nom du medicament
        cbxUnitePriz.setSelectedIndex(0); // Pour l'unité de la prise du medicament
        spQtePriz.setValue(0);  //Qte de la prise
        spFreqPriz.setValue(0);  //Freq de la prise
        spQteProdLs.setValue(0);  //Qte de medicament
        spDureePriz.setValue(0);  //Durée de la prise
        tfAutreInfoPriz.setText("RAS");
        txtNomEmb.setText("---"); //Unite
        txtQteStock.setText("---"); //Qte Disponible
    }

    private void effacerTableau(JTable table) {
        DefaultTableModel model = (DefaultTableModel) table.getModel();
        model.setRowCount(0);
    }

    TableActionListener actionConsult = new TableActionListener() {

        @Override
        public void onConsultOrdonnance(Long id, String code, String date, String typeMouv) {

            PrincipalDocteurFrame.this.ajouterProduitALordonnance(id, code, date);
            PrincipalDocteurFrame.this.desactiverBtnDetailOrdonnance();
            PrincipalDocteurFrame.this.afficherButtonExporterDetailOrdonnance();
        }

        @Override
        public void onSupprimerOrdonnance(Object idMouv, Object codeMouv) {

            System.out.print("SUPPRESSION ACCEPTEE");
            MouvementsService ms = new MouvementsService();
            if (ms.supprimerMouvementParId((long) idMouv)) {
                JOptionPane.showMessageDialog(null, "L'ordonnance num. " + codeMouv + " supprimée avec succès...!");
            }
        }

        @Override
        public void onSupprimerPers(Object idPers, String nom) {

            PersonneService service = new PersonneService();
            if (service.supprimerPersonne((long) idPers)) {
                JOptionPane.showMessageDialog(null, "Le patient " + nom + " supprimé avec succès...!");
            }

        }

        @Override
        public void onConsultOrdPers(Long idPers, int nbrOrd) {
            if (nbrOrd == 0) {
                JOptionPane.showMessageDialog(null, "Aucune ordonnance établi pour cet Agent");
                return;
            }

            MouvementsService ms = new MouvementsService();
            chargerDonneesTable(tabDocOrdAttente, ms.trouverOrdonnancePersMedecin(idPers));
            MenuDocteurTabbedPane.setSelectedIndex(2);
            tabDocOrdAttente.requestFocus();
        }

        @Override
        public void onSupprimerLigne() {
            afficherButtonExporterDetailOrdonnance();
        }

    };

    private void afficherButtonExporterDetailOrdonnance() {
        int nbreProduit = PrincipalDocteurFrame.this.tabOrdDetail.getRowCount();
        if (nbreProduit == 0) {
            this.exporterDetailOrd.setVisible(false);
        } else {
            this.exporterDetailOrd.setVisible(true);
        }
    }

    private void desactiverBtnDetailOrdonnance() {
        nouveauPatient.setEnabled(false);
        ajoutLigneSortie.setEnabled(false);
        enregistrerOrdonnance.setEnabled(false);
        viderListOrdonnance.setEnabled(false);
        exporterDetailOrd.setVisible(false);
    }

    private void activerBtnDetailOrdonnance() {
        nouveauPatient.setEnabled(true);
        ajoutLigneSortie.setEnabled(true);
        enregistrerOrdonnance.setEnabled(true);
        viderListOrdonnance.setEnabled(true);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        gbPeriode = new javax.swing.ButtonGroup();
        gbEtatMouv = new javax.swing.ButtonGroup();
        EntetePanel = new javax.swing.JPanel();
        jLabel26 = new javax.swing.JLabel();
        jToolBar1 = new javax.swing.JToolBar();
        jLabel35 = new javax.swing.JLabel();
        nomEtProfilSuLabel = new javax.swing.JLabel();
        deconnexionButton = new javax.swing.JButton();
        MenuDocteurTabbedPane = new javax.swing.JTabbedPane();
        tableauBord = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        txtMarkerOrdonnanceAttente = new javax.swing.JLabel();
        txtResumeOrdonnance = new javax.swing.JLabel();
        txtResumeOrdonnance1 = new javax.swing.JLabel();
        resumerRapideOrdonnance = new javax.swing.JTabbedPane();
        resumeJournalierListe = new javax.swing.JScrollPane();
        tabResumeJournalier = new javax.swing.JTable();
        resumeHebdomadaireListe = new javax.swing.JScrollPane();
        tabResumeHebdomadaire = new javax.swing.JTable();
        resumeMensuelListe = new javax.swing.JScrollPane();
        tabResumeMensuel = new javax.swing.JTable();
        jPanel23 = new javax.swing.JPanel();
        jLabel27 = new javax.swing.JLabel();
        txtMarkerPersOrdonnanceTous = new javax.swing.JLabel();
        jPanel21 = new javax.swing.JPanel();
        jLabel25 = new javax.swing.JLabel();
        txtMarkerPersConsulterMoi = new javax.swing.JLabel();
        jPanel24 = new javax.swing.JPanel();
        jLabel28 = new javax.swing.JLabel();
        txtMarkerPersConsulterSemaine = new javax.swing.JLabel();
        jPanel20 = new javax.swing.JPanel();
        jLabel23 = new javax.swing.JLabel();
        txtMarkerPersConsulter = new javax.swing.JLabel();
        jPanel25 = new javax.swing.JPanel();
        jLabel29 = new javax.swing.JLabel();
        txtMarkerOrdonnanceSemaine = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        miseAJourOrdonnance = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        cbxListPers = new javax.swing.JComboBox<>();
        nouveauPatient = new javax.swing.JButton();
        jPanel6 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txtAutreInfoPers = new javax.swing.JLabel();
        txtNomPers = new javax.swing.JLabel();
        txtGenrePers = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtAgePers = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtNomEmb = new javax.swing.JLabel();
        txtQteStock = new javax.swing.JLabel();
        cbxListProd = new javax.swing.JComboBox<>();
        spQteProdLs = new javax.swing.JSpinner();
        jPanel8 = new javax.swing.JPanel();
        cbxUnitePriz = new javax.swing.JComboBox<>();
        jLabel11 = new javax.swing.JLabel();
        spFreqPriz = new javax.swing.JSpinner();
        spQtePriz = new javax.swing.JSpinner();
        spDureePriz = new javax.swing.JSpinner();
        jLabel12 = new javax.swing.JLabel();
        tfAutreInfoPriz = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        ajoutLigneSortie = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        txtNumOrdonnance = new javax.swing.JLabel();
        txtNomPatient = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        txtDateCreation = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tabOrdDetail = new javax.swing.JTable();
        jLabel22 = new javax.swing.JLabel();
        viderListOrdonnance = new javax.swing.JButton();
        enregistrerOrdonnance = new javax.swing.JButton();
        exporterDetailOrd = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        tfMotifMouv = new javax.swing.JTextPane();
        btnNouvelleOrdonnance = new javax.swing.JButton();
        listOrdonnance = new javax.swing.JPanel();
        jPanel13 = new javax.swing.JPanel();
        navOngletListOrd = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tabDocOrdAttente = new javax.swing.JTable();
        btnPagePrecedentListOrdonnance = new javax.swing.JButton();
        btnPageSuivanteListOrdonnance = new javax.swing.JButton();
        paginationIndicateurListOrdonnance = new javax.swing.JLabel();
        btnExporterPageActuelListOrdonnance = new javax.swing.JButton();
        btnExporterToutListOrdonnance = new javax.swing.JButton();
        txtRechercheTitreListOrdonnance = new javax.swing.JLabel();
        jPanel17 = new javax.swing.JPanel();
        jPanel11 = new javax.swing.JPanel();
        txtRechercheOrdonnance = new javax.swing.JTextField();
        rechercherTextParOrdonnance = new javax.swing.JButton();
        jLabel18 = new javax.swing.JLabel();
        jPanel14 = new javax.swing.JPanel();
        pickerDebut = new com.toedter.calendar.JDateChooser();
        pickerFin = new com.toedter.calendar.JDateChooser();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        rechercherOrdonnanceParDateIntervalle = new javax.swing.JButton();
        jPanel15 = new javax.swing.JPanel();
        actionPeriodJournalier = new javax.swing.JButton();
        actionPeriodeHebdomadaire = new javax.swing.JButton();
        actionPeriodeMensuel = new javax.swing.JButton();
        actionPeriodeTrimestriel = new javax.swing.JButton();
        actionPeriodeSemestre = new javax.swing.JButton();
        actionPeriodeAnnuel = new javax.swing.JButton();
        jPanel16 = new javax.swing.JPanel();
        actionStatutFiltreAttente = new javax.swing.JButton();
        actionStatutFiltreValide = new javax.swing.JButton();
        actualiserOrdonnanceAttente = new javax.swing.JButton();
        jLabel21 = new javax.swing.JLabel();
        listAgent = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        txtTitrerecherche = new javax.swing.JLabel();
        txtRecherchePersonne = new javax.swing.JTextField();
        rechercherTextParAgent = new javax.swing.JButton();
        actualiserListAgent = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        tabListAgent = new javax.swing.JTable();
        jPanel12 = new javax.swing.JPanel();
        txtRechercheTitreListAgent = new javax.swing.JLabel();
        txtTitrerecherche1 = new javax.swing.JLabel();
        jPanel18 = new javax.swing.JPanel();
        btnExporterPageActuelListAgent = new javax.swing.JButton();
        btnExporterToutListAgent = new javax.swing.JButton();
        btnpageSuivanteListAgent = new javax.swing.JButton();
        btnPpagePrecedentListAgent = new javax.swing.JButton();
        paginationIndicateurListAgent = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("GoMed- Docteur");
        setIconImage((new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageTableauBord/GoMed_iconBt.jpg"))).getImage());
        setResizable(false);
        addWindowListener(new java.awt.event.WindowAdapter() {
            public void windowOpened(java.awt.event.WindowEvent evt) {
                formWindowOpened(evt);
            }
        });

        EntetePanel.setBackground(new java.awt.Color(1, 165, 250));
        EntetePanel.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));

        jLabel26.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel26.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageTableauBord/Banniere espace Medecin Gomed.png"))); // NOI18N

        javax.swing.GroupLayout EntetePanelLayout = new javax.swing.GroupLayout(EntetePanel);
        EntetePanel.setLayout(EntetePanelLayout);
        EntetePanelLayout.setHorizontalGroup(
            EntetePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel26, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        EntetePanelLayout.setVerticalGroup(
            EntetePanelLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel26, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jToolBar1.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jToolBar1.setRollover(true);

        jLabel35.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jLabel35.setText("©2026 Direction générale de la dette publique (DGDP) | GoMed");
        jToolBar1.add(jLabel35);

        nomEtProfilSuLabel.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        nomEtProfilSuLabel.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        nomEtProfilSuLabel.setText("---");

        deconnexionButton.setBackground(new java.awt.Color(255, 102, 102));
        deconnexionButton.setFont(new java.awt.Font("Candara", 1, 13)); // NOI18N
        deconnexionButton.setForeground(new java.awt.Color(255, 255, 255));
        deconnexionButton.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/deconnexion_v2.png"))); // NOI18N
        deconnexionButton.setBorder(null);
        deconnexionButton.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        deconnexionButton.setFocusPainted(false);
        deconnexionButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deconnexionButtonActionPerformed(evt);
            }
        });

        MenuDocteurTabbedPane.setBackground(new java.awt.Color(248, 248, 248));
        MenuDocteurTabbedPane.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        MenuDocteurTabbedPane.setFocusable(false);
        MenuDocteurTabbedPane.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        MenuDocteurTabbedPane.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                MenuDocteurTabbedPaneStateChanged(evt);
            }
        });

        tableauBord.setBackground(new java.awt.Color(252, 252, 252));

        jPanel3.setBackground(new java.awt.Color(1, 165, 250));
        jPanel3.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(1, 42, 250)));
        jPanel3.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPanel3.setPreferredSize(new java.awt.Dimension(285, 200));
        jPanel3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                jPanel3MouseReleased(evt);
            }
        });

        jLabel19.setFont(new java.awt.Font("Candara", 1, 13)); // NOI18N
        jLabel19.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel19.setText("ORDONNANCE EN ATTENTE");
        jLabel19.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel19.setMaximumSize(new java.awt.Dimension(14, 176));
        jLabel19.setOpaque(true);

        txtMarkerOrdonnanceAttente.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        txtMarkerOrdonnanceAttente.setForeground(new java.awt.Color(255, 255, 255));
        txtMarkerOrdonnanceAttente.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtMarkerOrdonnanceAttente.setText("0");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtMarkerOrdonnanceAttente, javax.swing.GroupLayout.DEFAULT_SIZE, 271, Short.MAX_VALUE)
                .addContainerGap())
            .addComponent(jLabel19, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addComponent(jLabel19, javax.swing.GroupLayout.PREFERRED_SIZE, 164, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtMarkerOrdonnanceAttente, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        txtResumeOrdonnance.setBackground(new java.awt.Color(1, 165, 250));
        txtResumeOrdonnance.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtResumeOrdonnance.setForeground(new java.awt.Color(255, 255, 255));
        txtResumeOrdonnance.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtResumeOrdonnance.setText("---");
        txtResumeOrdonnance.setOpaque(true);

        txtResumeOrdonnance1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtResumeOrdonnance1.setText("NB : Pour visualiser une ordonnance, veillez doublecliquer sur une ligne de la liste");

        resumerRapideOrdonnance.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(204, 255, 255)));
        resumerRapideOrdonnance.setForeground(new java.awt.Color(255, 255, 255));
        resumerRapideOrdonnance.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        resumerRapideOrdonnance.setFont(new java.awt.Font("Candara", 1, 12)); // NOI18N
        resumerRapideOrdonnance.addChangeListener(new javax.swing.event.ChangeListener() {
            public void stateChanged(javax.swing.event.ChangeEvent evt) {
                resumerRapideOrdonnanceStateChanged(evt);
            }
        });

        resumeJournalierListe.setBackground(new java.awt.Color(255, 255, 255));

        tabResumeJournalier.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tabResumeJournalier.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "id", "n°", "code ordonnance", "nbr produit", "statut", "date creation", "patient", "action"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tabResumeJournalier.setEnabled(false);
        tabResumeJournalier.setName("tabResumeJournalier"); // NOI18N
        tabResumeJournalier.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tabResumeJournalierMouseClicked(evt);
            }
        });
        resumeJournalierListe.setViewportView(tabResumeJournalier);

        resumerRapideOrdonnance.addTab("", new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imagePanel/JOURNALIER_V.jpg")), resumeJournalierListe); // NOI18N

        tabResumeHebdomadaire.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "id", "n°", "code ordonnance", "nbr produit", "statut", "date creation", "patient", "action"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tabResumeHebdomadaire.setName("tabResumeHebdomadaire"); // NOI18N
        resumeHebdomadaireListe.setViewportView(tabResumeHebdomadaire);

        resumerRapideOrdonnance.addTab("", new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imagePanel/HEBDOMADAIRE.jpg")), resumeHebdomadaireListe); // NOI18N

        tabResumeMensuel.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "id", "n°", "code ordonnance", "nbr produit", "statut", "date creation", "patient", "action"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tabResumeMensuel.setName("tabResumeMensuel"); // NOI18N
        resumeMensuelListe.setViewportView(tabResumeMensuel);

        resumerRapideOrdonnance.addTab("", new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imagePanel/MENSUEL.jpg")), resumeMensuelListe); // NOI18N

        jPanel23.setBackground(new java.awt.Color(1, 165, 250));
        jPanel23.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(1, 42, 250)));
        jPanel23.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPanel23.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                jPanel23MouseReleased(evt);
            }
        });

        jLabel27.setFont(new java.awt.Font("Candara", 1, 13)); // NOI18N
        jLabel27.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel27.setText("TOUTES ORDONNANCES");
        jLabel27.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel27.setOpaque(true);

        txtMarkerPersOrdonnanceTous.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        txtMarkerPersOrdonnanceTous.setForeground(new java.awt.Color(255, 255, 255));
        txtMarkerPersOrdonnanceTous.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtMarkerPersOrdonnanceTous.setText("0");

        javax.swing.GroupLayout jPanel23Layout = new javax.swing.GroupLayout(jPanel23);
        jPanel23.setLayout(jPanel23Layout);
        jPanel23Layout.setHorizontalGroup(
            jPanel23Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel27, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 283, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel23Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtMarkerPersOrdonnanceTous, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel23Layout.setVerticalGroup(
            jPanel23Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel23Layout.createSequentialGroup()
                .addComponent(jLabel27, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtMarkerPersOrdonnanceTous, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jPanel21.setBackground(new java.awt.Color(1, 165, 250));
        jPanel21.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(1, 42, 250)));
        jPanel21.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPanel21.setPreferredSize(new java.awt.Dimension(285, 200));
        jPanel21.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                jPanel21MouseReleased(evt);
            }
        });

        jLabel25.setFont(new java.awt.Font("Candara", 1, 13)); // NOI18N
        jLabel25.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel25.setText("CONSULTATION DU MOIS");
        jLabel25.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel25.setOpaque(true);

        txtMarkerPersConsulterMoi.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        txtMarkerPersConsulterMoi.setForeground(new java.awt.Color(255, 255, 255));
        txtMarkerPersConsulterMoi.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtMarkerPersConsulterMoi.setText("0");

        javax.swing.GroupLayout jPanel21Layout = new javax.swing.GroupLayout(jPanel21);
        jPanel21.setLayout(jPanel21Layout);
        jPanel21Layout.setHorizontalGroup(
            jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel21Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtMarkerPersConsulterMoi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addComponent(jLabel25, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 283, Short.MAX_VALUE)
        );
        jPanel21Layout.setVerticalGroup(
            jPanel21Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel21Layout.createSequentialGroup()
                .addComponent(jLabel25, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtMarkerPersConsulterMoi, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jPanel24.setBackground(new java.awt.Color(1, 165, 250));
        jPanel24.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(1, 42, 250)));
        jPanel24.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPanel24.setPreferredSize(new java.awt.Dimension(285, 200));
        jPanel24.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                jPanel24MouseReleased(evt);
            }
        });

        jLabel28.setFont(new java.awt.Font("Candara", 1, 13)); // NOI18N
        jLabel28.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel28.setText("PATIENT DE LA SEMAINE");
        jLabel28.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel28.setOpaque(true);

        txtMarkerPersConsulterSemaine.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        txtMarkerPersConsulterSemaine.setForeground(new java.awt.Color(255, 255, 255));
        txtMarkerPersConsulterSemaine.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtMarkerPersConsulterSemaine.setText("0");

        javax.swing.GroupLayout jPanel24Layout = new javax.swing.GroupLayout(jPanel24);
        jPanel24.setLayout(jPanel24Layout);
        jPanel24Layout.setHorizontalGroup(
            jPanel24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel28, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 283, Short.MAX_VALUE)
            .addGroup(jPanel24Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtMarkerPersConsulterSemaine, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        jPanel24Layout.setVerticalGroup(
            jPanel24Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel24Layout.createSequentialGroup()
                .addComponent(jLabel28, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtMarkerPersConsulterSemaine, javax.swing.GroupLayout.PREFERRED_SIZE, 21, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jPanel20.setBackground(new java.awt.Color(1, 165, 250));
        jPanel20.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(1, 42, 250)));
        jPanel20.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPanel20.setPreferredSize(new java.awt.Dimension(285, 200));
        jPanel20.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                jPanel20MouseReleased(evt);
            }
        });

        jLabel23.setFont(new java.awt.Font("Candara", 1, 13)); // NOI18N
        jLabel23.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel23.setText("CONSULTANTION DU JOUR");
        jLabel23.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel23.setOpaque(true);

        txtMarkerPersConsulter.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        txtMarkerPersConsulter.setForeground(new java.awt.Color(255, 255, 255));
        txtMarkerPersConsulter.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtMarkerPersConsulter.setText("0");

        javax.swing.GroupLayout jPanel20Layout = new javax.swing.GroupLayout(jPanel20);
        jPanel20.setLayout(jPanel20Layout);
        jPanel20Layout.setHorizontalGroup(
            jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel20Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtMarkerPersConsulter, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addComponent(jLabel23, javax.swing.GroupLayout.DEFAULT_SIZE, 301, Short.MAX_VALUE)
        );
        jPanel20Layout.setVerticalGroup(
            jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel20Layout.createSequentialGroup()
                .addComponent(jLabel23, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtMarkerPersConsulter, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jPanel25.setBackground(new java.awt.Color(1, 165, 250));
        jPanel25.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(1, 42, 250)));
        jPanel25.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPanel25.setPreferredSize(new java.awt.Dimension(285, 200));
        jPanel25.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                jPanel25MouseReleased(evt);
            }
        });

        jLabel29.setFont(new java.awt.Font("Candara", 1, 13)); // NOI18N
        jLabel29.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel29.setText("ORDONNANCE DE LA SEMAINE");
        jLabel29.setToolTipText("");
        jLabel29.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        jLabel29.setOpaque(true);

        txtMarkerOrdonnanceSemaine.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        txtMarkerOrdonnanceSemaine.setForeground(new java.awt.Color(255, 255, 255));
        txtMarkerOrdonnanceSemaine.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtMarkerOrdonnanceSemaine.setText("0");

        javax.swing.GroupLayout jPanel25Layout = new javax.swing.GroupLayout(jPanel25);
        jPanel25.setLayout(jPanel25Layout);
        jPanel25Layout.setHorizontalGroup(
            jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel25Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(txtMarkerOrdonnanceSemaine, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addComponent(jLabel29, javax.swing.GroupLayout.DEFAULT_SIZE, 283, Short.MAX_VALUE)
        );
        jPanel25Layout.setVerticalGroup(
            jPanel25Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel25Layout.createSequentialGroup()
                .addComponent(jLabel29, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtMarkerOrdonnanceSemaine, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jLabel24.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel24.setText("GIF");

        javax.swing.GroupLayout tableauBordLayout = new javax.swing.GroupLayout(tableauBord);
        tableauBord.setLayout(tableauBordLayout);
        tableauBordLayout.setHorizontalGroup(
            tableauBordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tableauBordLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(tableauBordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(txtResumeOrdonnance1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(resumerRapideOrdonnance, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtResumeOrdonnance, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, tableauBordLayout.createSequentialGroup()
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel25, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel23, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGroup(tableauBordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(tableauBordLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jPanel20, javax.swing.GroupLayout.DEFAULT_SIZE, 303, Short.MAX_VALUE)
                        .addGap(16, 16, 16)
                        .addComponent(jPanel24, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jPanel21, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(tableauBordLayout.createSequentialGroup()
                        .addGap(297, 297, 297)
                        .addComponent(jLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, 348, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        tableauBordLayout.setVerticalGroup(
            tableauBordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tableauBordLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(tableauBordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel24, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel21, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel20, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel23, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel25, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtResumeOrdonnance, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(tableauBordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(resumerRapideOrdonnance, javax.swing.GroupLayout.DEFAULT_SIZE, 385, Short.MAX_VALUE)
                    .addGroup(tableauBordLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel24, javax.swing.GroupLayout.PREFERRED_SIZE, 349, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txtResumeOrdonnance1, javax.swing.GroupLayout.PREFERRED_SIZE, 15, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        MenuDocteurTabbedPane.addTab("", new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imagePanel/accueil_v2.jpg")), tableauBord); // NOI18N

        miseAJourOrdonnance.setBackground(new java.awt.Color(252, 252, 252));

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(102, 204, 255)));

        cbxListPers.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cbxListPers.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbxListPers.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxListPersActionPerformed(evt);
            }
        });

        nouveauPatient.setBackground(new java.awt.Color(102, 204, 255));
        nouveauPatient.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        nouveauPatient.setForeground(new java.awt.Color(255, 255, 255));
        nouveauPatient.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/NOUVEAU_AGENT.jpg"))); // NOI18N
        nouveauPatient.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(102, 204, 255)));
        nouveauPatient.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        nouveauPatient.setFocusPainted(false);
        nouveauPatient.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nouveauPatientActionPerformed(evt);
            }
        });

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(102, 204, 255)), "Information Patient", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N
        jPanel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel1.setText("Nom complet : ");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel2.setText("Sexe : ");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel3.setText("Autre information : ");

        txtAutreInfoPers.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtAutreInfoPers.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        txtAutreInfoPers.setText("---");

        txtNomPers.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtNomPers.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        txtNomPers.setText("---");

        txtGenrePers.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtGenrePers.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        txtGenrePers.setText("---");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel7.setText("Age :");

        txtAgePers.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtAgePers.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        txtAgePers.setText("---");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtAutreInfoPers, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtNomPers, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addComponent(txtGenrePers, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 66, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtAgePers, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addContainerGap(11, Short.MAX_VALUE)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtNomPers))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtGenrePers)
                    .addComponent(jLabel7)
                    .addComponent(txtAgePers))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtAutreInfoPers))
                .addContainerGap())
        );

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(102, 204, 255)), "Information Patient", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N
        jPanel7.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel4.setText("Recherche");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel5.setText("Quantité");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel6.setText("Unité :");

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel8.setText("Quantité en stock :");

        txtNomEmb.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtNomEmb.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        txtNomEmb.setText("---");

        txtQteStock.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtQteStock.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        txtQteStock.setText("---");

        cbxListProd.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cbxListProd.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        cbxListProd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbxListProdActionPerformed(evt);
            }
        });

        spQteProdLs.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        spQteProdLs.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(215, 238, 250)));

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cbxListProd, javax.swing.GroupLayout.PREFERRED_SIZE, 355, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(spQteProdLs, javax.swing.GroupLayout.PREFERRED_SIZE, 107, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 79, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel8, javax.swing.GroupLayout.DEFAULT_SIZE, 141, Short.MAX_VALUE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtNomEmb, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE)
                    .addComponent(txtQteStock, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(72, 72, 72))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(spQteProdLs, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbxListProd, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtNomEmb)
                    .addComponent(jLabel6))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel8)
                    .addComponent(txtQteStock))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(102, 204, 255)), "Information Patient", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N
        jPanel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        cbxUnitePriz.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cbxUnitePriz.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Choix unité...", "Ampoule", "Capsule", "Comprimé", "Cuillerée", "Flacon", "Gélule", "Goute", "ml", "mg", "Sachet", "Suppositoire" }));

        jLabel11.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel11.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel11.setText("Unité d'indication :");

        spFreqPriz.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        spFreqPriz.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(215, 238, 250)));

        spQtePriz.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        spQtePriz.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(215, 238, 250)));

        spDureePriz.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        spDureePriz.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(215, 238, 250)));

        jLabel12.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel12.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel12.setText("Qté prise : ");

        tfAutreInfoPriz.setText("RAS");

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel13.setText("Pendant : ");

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel14.setText("Par Jour :");

        jLabel15.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel15.setText("Autre info :");

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(jLabel14, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addComponent(spFreqPriz, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(spDureePriz, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addComponent(cbxUnitePriz, 0, 269, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel12)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(spQtePriz, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(tfAutreInfoPriz))
                .addContainerGap())
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel11, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(spQtePriz, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(cbxUnitePriz, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel12, javax.swing.GroupLayout.Alignment.TRAILING))
                .addGap(18, 18, 18)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(spDureePriz, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
                    .addComponent(jLabel14, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel13, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(spFreqPriz))
                .addGap(18, 18, 18)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(tfAutreInfoPriz, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel15))
                .addContainerGap())
        );

        ajoutLigneSortie.setFont(new java.awt.Font("Candara", 1, 13)); // NOI18N
        ajoutLigneSortie.setForeground(new java.awt.Color(255, 255, 255));
        ajoutLigneSortie.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/AJOUTER_SUR_ORDONNANCE.jpg"))); // NOI18N
        ajoutLigneSortie.setBorder(null);
        ajoutLigneSortie.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        ajoutLigneSortie.setFocusPainted(false);
        ajoutLigneSortie.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ajoutLigneSortieActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(cbxListPers, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50, Short.MAX_VALUE)
                        .addComponent(nouveauPatient))
                    .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(ajoutLigneSortie)
                .addGap(171, 171, 171))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(nouveauPatient, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cbxListPers, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ajoutLigneSortie)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(102, 204, 255)));

        jLabel16.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel16.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel16.setText("Numéro de l'ordonnance :");

        jLabel17.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel17.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel17.setText("Nom du patient :");

        txtNumOrdonnance.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtNumOrdonnance.setText("---");

        txtNomPatient.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtNomPatient.setText("---");

        jLabel20.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel20.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel20.setText("Date :");

        txtDateCreation.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtDateCreation.setText("---");

        tabOrdDetail.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tabOrdDetail.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "id", "N°", "PRODUIT", "Qté", "INDICATION MEDICALE", "UNITE", "ACTION"
            }
        ));
        tabOrdDetail.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jScrollPane1.setViewportView(tabOrdDetail);

        jLabel22.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel22.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel22.setText("Motif ou plainte du patient :");

        viderListOrdonnance.setFont(new java.awt.Font("Candara", 1, 13)); // NOI18N
        viderListOrdonnance.setForeground(new java.awt.Color(255, 255, 255));
        viderListOrdonnance.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/EFFACER_LISTE.jpg"))); // NOI18N
        viderListOrdonnance.setBorder(null);
        viderListOrdonnance.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        viderListOrdonnance.setPreferredSize(new java.awt.Dimension(250, 30));
        viderListOrdonnance.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                viderListOrdonnanceActionPerformed(evt);
            }
        });

        enregistrerOrdonnance.setFont(new java.awt.Font("Candara", 1, 13)); // NOI18N
        enregistrerOrdonnance.setForeground(new java.awt.Color(255, 255, 255));
        enregistrerOrdonnance.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/ENREGISTRER_ORDO.jpg"))); // NOI18N
        enregistrerOrdonnance.setBorder(null);
        enregistrerOrdonnance.setBorderPainted(false);
        enregistrerOrdonnance.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        enregistrerOrdonnance.setPreferredSize(new java.awt.Dimension(250, 30));
        enregistrerOrdonnance.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                enregistrerOrdonnanceActionPerformed(evt);
            }
        });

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

        jScrollPane4.setViewportView(tfMotifMouv);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(exporterDetailOrd)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 412, Short.MAX_VALUE)
                        .addComponent(viderListOrdonnance, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(enregistrerOrdonnance, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel16)
                            .addComponent(jLabel17, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtNumOrdonnance, javax.swing.GroupLayout.PREFERRED_SIZE, 212, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtNomPatient, javax.swing.GroupLayout.PREFERRED_SIZE, 303, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(txtDateCreation, javax.swing.GroupLayout.PREFERRED_SIZE, 189, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(jLabel22)
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 445, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel16)
                    .addComponent(txtNumOrdonnance))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel17)
                    .addComponent(txtNomPatient)
                    .addComponent(jLabel20)
                    .addComponent(txtDateCreation))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 449, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel22)
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(enregistrerOrdonnance, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(viderListOrdonnance, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(exporterDetailOrd))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        btnNouvelleOrdonnance.setFont(new java.awt.Font("Candara", 1, 13)); // NOI18N
        btnNouvelleOrdonnance.setForeground(new java.awt.Color(255, 255, 255));
        btnNouvelleOrdonnance.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/CREER_ORDO.jpg"))); // NOI18N
        btnNouvelleOrdonnance.setBorder(null);
        btnNouvelleOrdonnance.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnNouvelleOrdonnance.setFocusPainted(false);
        btnNouvelleOrdonnance.setFocusable(false);
        btnNouvelleOrdonnance.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNouvelleOrdonnanceActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout miseAJourOrdonnanceLayout = new javax.swing.GroupLayout(miseAJourOrdonnance);
        miseAJourOrdonnance.setLayout(miseAJourOrdonnanceLayout);
        miseAJourOrdonnanceLayout.setHorizontalGroup(
            miseAJourOrdonnanceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(miseAJourOrdonnanceLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(miseAJourOrdonnanceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnNouvelleOrdonnance))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        miseAJourOrdonnanceLayout.setVerticalGroup(
            miseAJourOrdonnanceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(miseAJourOrdonnanceLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(miseAJourOrdonnanceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(miseAJourOrdonnanceLayout.createSequentialGroup()
                        .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnNouvelleOrdonnance)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        MenuDocteurTabbedPane.addTab("", new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imagePanel/MISE_A_JOUR_ORDO.jpg")), miseAJourOrdonnance); // NOI18N

        listOrdonnance.setBackground(new java.awt.Color(252, 252, 252));

        jPanel13.setBackground(new java.awt.Color(252, 252, 252));

        javax.swing.GroupLayout jPanel13Layout = new javax.swing.GroupLayout(jPanel13);
        jPanel13.setLayout(jPanel13Layout);
        jPanel13Layout.setHorizontalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 376, Short.MAX_VALUE)
        );
        jPanel13Layout.setVerticalGroup(
            jPanel13Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 21, Short.MAX_VALUE)
        );

        navOngletListOrd.setForeground(new java.awt.Color(255, 255, 255));
        navOngletListOrd.setTabPlacement(javax.swing.JTabbedPane.LEFT);
        navOngletListOrd.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        jPanel1.setBackground(new java.awt.Color(252, 252, 252));
        jPanel1.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(102, 204, 255)));

        tabDocOrdAttente.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tabDocOrdAttente.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "id", "N°", "CODE ORDONNANCE", "NBR PRODUIT", "STATUT", "DATE CREATION", "PATIENT", "ACTION"
            }
        ));
        tabDocOrdAttente.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jScrollPane2.setViewportView(tabDocOrdAttente);

        btnPagePrecedentListOrdonnance.setForeground(new java.awt.Color(255, 255, 255));
        btnPagePrecedentListOrdonnance.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/PRECEDENT.jpg"))); // NOI18N
        btnPagePrecedentListOrdonnance.setBorder(null);
        btnPagePrecedentListOrdonnance.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnPagePrecedentListOrdonnance.setFocusPainted(false);
        btnPagePrecedentListOrdonnance.setFocusable(false);
        btnPagePrecedentListOrdonnance.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPagePrecedentListOrdonnanceActionPerformed(evt);
            }
        });

        btnPageSuivanteListOrdonnance.setForeground(new java.awt.Color(255, 255, 255));
        btnPageSuivanteListOrdonnance.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/SUIVANT.jpg"))); // NOI18N
        btnPageSuivanteListOrdonnance.setBorder(null);
        btnPageSuivanteListOrdonnance.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnPageSuivanteListOrdonnance.setFocusPainted(false);
        btnPageSuivanteListOrdonnance.setFocusable(false);
        btnPageSuivanteListOrdonnance.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPageSuivanteListOrdonnanceActionPerformed(evt);
            }
        });

        paginationIndicateurListOrdonnance.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paginationIndicateurListOrdonnance.setText("---");

        btnExporterPageActuelListOrdonnance.setFont(new java.awt.Font("Candara", 1, 12)); // NOI18N
        btnExporterPageActuelListOrdonnance.setForeground(new java.awt.Color(255, 255, 255));
        btnExporterPageActuelListOrdonnance.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/EXPORTER_LA_PAGE_COURANTE.jpg"))); // NOI18N
        btnExporterPageActuelListOrdonnance.setBorder(null);
        btnExporterPageActuelListOrdonnance.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnExporterPageActuelListOrdonnance.setFocusable(false);
        btnExporterPageActuelListOrdonnance.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExporterPageActuelListOrdonnanceActionPerformed(evt);
            }
        });

        btnExporterToutListOrdonnance.setFont(new java.awt.Font("Candara", 1, 12)); // NOI18N
        btnExporterToutListOrdonnance.setForeground(new java.awt.Color(255, 255, 255));
        btnExporterToutListOrdonnance.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/EXPORTER_TOUT.jpg"))); // NOI18N
        btnExporterToutListOrdonnance.setBorder(null);
        btnExporterToutListOrdonnance.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnExporterToutListOrdonnance.setFocusable(false);
        btnExporterToutListOrdonnance.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExporterToutListOrdonnanceListOrdonnanceActionPerformed(evt);
            }
        });

        txtRechercheTitreListOrdonnance.setBackground(new java.awt.Color(1, 165, 250));
        txtRechercheTitreListOrdonnance.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtRechercheTitreListOrdonnance.setForeground(new java.awt.Color(255, 255, 255));
        txtRechercheTitreListOrdonnance.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        txtRechercheTitreListOrdonnance.setText("---");
        txtRechercheTitreListOrdonnance.setFocusable(false);
        txtRechercheTitreListOrdonnance.setOpaque(true);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addContainerGap(432, Short.MAX_VALUE)
                        .addComponent(btnPagePrecedentListOrdonnance, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(paginationIndicateurListOrdonnance, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnPageSuivanteListOrdonnance, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(184, 184, 184)
                        .addComponent(btnExporterPageActuelListOrdonnance)
                        .addGap(18, 18, 18)
                        .addComponent(btnExporterToutListOrdonnance))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(jScrollPane2))
                    .addComponent(txtRechercheTitreListOrdonnance, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(txtRechercheTitreListOrdonnance, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 547, Short.MAX_VALUE)
                .addGap(21, 21, 21)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnPageSuivanteListOrdonnance, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(paginationIndicateurListOrdonnance, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnPagePrecedentListOrdonnance, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnExporterPageActuelListOrdonnance, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnExporterToutListOrdonnance, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(11, 11, 11))
        );

        navOngletListOrd.addTab("", new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imagePanel/LISTES_DES_ORDONNANCES1.jpg")), jPanel1); // NOI18N

        jPanel17.setBackground(new java.awt.Color(252, 252, 252));
        jPanel17.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(102, 204, 255)));

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));
        jPanel11.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(51, 204, 255)), "RECHERCHE", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N

        txtRechercheOrdonnance.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtRechercheOrdonnanceKeyReleased(evt);
            }
        });

        rechercherTextParOrdonnance.setBackground(new java.awt.Color(1, 165, 250));
        rechercherTextParOrdonnance.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        rechercherTextParOrdonnance.setForeground(new java.awt.Color(255, 255, 255));
        rechercherTextParOrdonnance.setText("OK");
        rechercherTextParOrdonnance.setBorderPainted(false);
        rechercherTextParOrdonnance.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        rechercherTextParOrdonnance.setFocusable(false);
        rechercherTextParOrdonnance.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rechercherTextParOrdonnanceActionPerformed(evt);
            }
        });

        jLabel18.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel18.setText("Effectuer recherche par nom du patient, medicament, code ordonnance, par statut");

        javax.swing.GroupLayout jPanel11Layout = new javax.swing.GroupLayout(jPanel11);
        jPanel11.setLayout(jPanel11Layout);
        jPanel11Layout.setHorizontalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel11Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel11Layout.createSequentialGroup()
                        .addComponent(txtRechercheOrdonnance)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(rechercherTextParOrdonnance, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel11Layout.setVerticalGroup(
            jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel11Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel18)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 19, Short.MAX_VALUE)
                .addGroup(jPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtRechercheOrdonnance, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(rechercherTextParOrdonnance, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(4, 4, 4))
        );

        jPanel14.setBackground(new java.awt.Color(255, 255, 255));
        jPanel14.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(51, 204, 255)), "RECHERCHE", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N

        pickerDebut.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(215, 238, 250)));
        pickerDebut.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        pickerFin.setBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(215, 238, 250)));
        pickerFin.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N

        jLabel9.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel9.setText("Date début");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel10.setText("Date fin");

        rechercherOrdonnanceParDateIntervalle.setBackground(new java.awt.Color(1, 165, 250));
        rechercherOrdonnanceParDateIntervalle.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        rechercherOrdonnanceParDateIntervalle.setForeground(new java.awt.Color(255, 255, 255));
        rechercherOrdonnanceParDateIntervalle.setText("OK");
        rechercherOrdonnanceParDateIntervalle.setBorderPainted(false);
        rechercherOrdonnanceParDateIntervalle.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        rechercherOrdonnanceParDateIntervalle.setFocusable(false);
        rechercherOrdonnanceParDateIntervalle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rechercherOrdonnanceParDateIntervalleActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel14Layout = new javax.swing.GroupLayout(jPanel14);
        jPanel14.setLayout(jPanel14Layout);
        jPanel14Layout.setHorizontalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel14Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pickerDebut, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel14Layout.createSequentialGroup()
                        .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 77, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(130, 130, 130))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel14Layout.createSequentialGroup()
                        .addComponent(pickerFin, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel14Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(rechercherOrdonnanceParDateIntervalle, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(200, 200, 200))
        );
        jPanel14Layout.setVerticalGroup(
            jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel14Layout.createSequentialGroup()
                .addGroup(jPanel14Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel14Layout.createSequentialGroup()
                        .addComponent(jLabel9)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pickerDebut, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel14Layout.createSequentialGroup()
                        .addComponent(jLabel10)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(pickerFin, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(30, 30, 30)
                .addComponent(rechercherOrdonnanceParDateIntervalle, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(21, 21, 21))
        );

        jPanel15.setBackground(new java.awt.Color(255, 255, 255));
        jPanel15.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(51, 204, 255)), "RECHERCHE", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N

        actionPeriodJournalier.setBackground(new java.awt.Color(102, 204, 255));
        actionPeriodJournalier.setFont(new java.awt.Font("Candara", 1, 12)); // NOI18N
        actionPeriodJournalier.setForeground(new java.awt.Color(255, 255, 255));
        actionPeriodJournalier.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/journaliere.jpg"))); // NOI18N
        actionPeriodJournalier.setBorderPainted(false);
        actionPeriodJournalier.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        actionPeriodJournalier.setFocusable(false);
        actionPeriodJournalier.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                actionPeriodJournalierActionPerformed(evt);
            }
        });

        actionPeriodeHebdomadaire.setBackground(new java.awt.Color(102, 204, 255));
        actionPeriodeHebdomadaire.setFont(new java.awt.Font("Candara", 1, 12)); // NOI18N
        actionPeriodeHebdomadaire.setForeground(new java.awt.Color(255, 255, 255));
        actionPeriodeHebdomadaire.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/hebdomadaire.jpg"))); // NOI18N
        actionPeriodeHebdomadaire.setBorderPainted(false);
        actionPeriodeHebdomadaire.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        actionPeriodeHebdomadaire.setFocusable(false);
        actionPeriodeHebdomadaire.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                actionPeriodeHebdomadaireActionPerformed(evt);
            }
        });

        actionPeriodeMensuel.setBackground(new java.awt.Color(102, 204, 255));
        actionPeriodeMensuel.setFont(new java.awt.Font("Candara", 1, 12)); // NOI18N
        actionPeriodeMensuel.setForeground(new java.awt.Color(255, 255, 255));
        actionPeriodeMensuel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/MENSUELLE.jpg"))); // NOI18N
        actionPeriodeMensuel.setBorderPainted(false);
        actionPeriodeMensuel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        actionPeriodeMensuel.setFocusable(false);
        actionPeriodeMensuel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                actionPeriodeMensuelActionPerformed(evt);
            }
        });

        actionPeriodeTrimestriel.setBackground(new java.awt.Color(102, 204, 255));
        actionPeriodeTrimestriel.setFont(new java.awt.Font("Candara", 1, 12)); // NOI18N
        actionPeriodeTrimestriel.setForeground(new java.awt.Color(255, 255, 255));
        actionPeriodeTrimestriel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/TRIMESTRIELE.jpg"))); // NOI18N
        actionPeriodeTrimestriel.setBorderPainted(false);
        actionPeriodeTrimestriel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        actionPeriodeTrimestriel.setFocusable(false);
        actionPeriodeTrimestriel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                actionPeriodeTrimestrielActionPerformed(evt);
            }
        });

        actionPeriodeSemestre.setBackground(new java.awt.Color(102, 204, 255));
        actionPeriodeSemestre.setFont(new java.awt.Font("Candara", 1, 12)); // NOI18N
        actionPeriodeSemestre.setForeground(new java.awt.Color(255, 255, 255));
        actionPeriodeSemestre.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/SEMESTRIELE.jpg"))); // NOI18N
        actionPeriodeSemestre.setBorderPainted(false);
        actionPeriodeSemestre.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        actionPeriodeSemestre.setFocusable(false);
        actionPeriodeSemestre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                actionPeriodeSemestreActionPerformed(evt);
            }
        });

        actionPeriodeAnnuel.setBackground(new java.awt.Color(102, 204, 255));
        actionPeriodeAnnuel.setFont(new java.awt.Font("Candara", 1, 12)); // NOI18N
        actionPeriodeAnnuel.setForeground(new java.awt.Color(255, 255, 255));
        actionPeriodeAnnuel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/ANNUELLE.jpg"))); // NOI18N
        actionPeriodeAnnuel.setBorderPainted(false);
        actionPeriodeAnnuel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        actionPeriodeAnnuel.setFocusable(false);
        actionPeriodeAnnuel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                actionPeriodeAnnuelActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel15Layout = new javax.swing.GroupLayout(jPanel15);
        jPanel15.setLayout(jPanel15Layout);
        jPanel15Layout.setHorizontalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addGap(39, 39, 39)
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(actionPeriodJournalier, javax.swing.GroupLayout.PREFERRED_SIZE, 1, Short.MAX_VALUE)
                    .addComponent(actionPeriodeTrimestriel, javax.swing.GroupLayout.PREFERRED_SIZE, 163, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(actionPeriodeSemestre, javax.swing.GroupLayout.PREFERRED_SIZE, 165, Short.MAX_VALUE)
                    .addComponent(actionPeriodeHebdomadaire, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel15Layout.createSequentialGroup()
                        .addGap(3, 3, 3)
                        .addComponent(actionPeriodeMensuel, javax.swing.GroupLayout.PREFERRED_SIZE, 1, Short.MAX_VALUE))
                    .addComponent(actionPeriodeAnnuel, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(52, Short.MAX_VALUE))
        );
        jPanel15Layout.setVerticalGroup(
            jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel15Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(actionPeriodeHebdomadaire, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(actionPeriodJournalier, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(actionPeriodeMensuel, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addGroup(jPanel15Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(actionPeriodeSemestre, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(actionPeriodeTrimestriel, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(actionPeriodeAnnuel, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jPanel16.setBackground(new java.awt.Color(255, 255, 255));
        jPanel16.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(51, 204, 255)), "RECHERCHE", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N

        actionStatutFiltreAttente.setFont(new java.awt.Font("Candara", 1, 12)); // NOI18N
        actionStatutFiltreAttente.setForeground(new java.awt.Color(255, 255, 255));
        actionStatutFiltreAttente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/EN_ATTENTE.jpg"))); // NOI18N
        actionStatutFiltreAttente.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        actionStatutFiltreAttente.setFocusable(false);
        actionStatutFiltreAttente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                actionStatutFiltreAttenteActionPerformed(evt);
            }
        });

        actionStatutFiltreValide.setBackground(new java.awt.Color(102, 204, 255));
        actionStatutFiltreValide.setFont(new java.awt.Font("Candara", 1, 12)); // NOI18N
        actionStatutFiltreValide.setForeground(new java.awt.Color(255, 255, 255));
        actionStatutFiltreValide.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/VALIDER.jpg"))); // NOI18N
        actionStatutFiltreValide.setBorderPainted(false);
        actionStatutFiltreValide.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        actionStatutFiltreValide.setFocusable(false);
        actionStatutFiltreValide.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                actionStatutFiltreValideActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel16Layout = new javax.swing.GroupLayout(jPanel16);
        jPanel16.setLayout(jPanel16Layout);
        jPanel16Layout.setHorizontalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel16Layout.createSequentialGroup()
                .addContainerGap(72, Short.MAX_VALUE)
                .addComponent(actionStatutFiltreAttente, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(37, 37, 37)
                .addComponent(actionStatutFiltreValide, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(59, 59, 59))
        );
        jPanel16Layout.setVerticalGroup(
            jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel16Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jPanel16Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(actionStatutFiltreValide, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(actionStatutFiltreAttente, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        actualiserOrdonnanceAttente.setFont(new java.awt.Font("Candara", 1, 12)); // NOI18N
        actualiserOrdonnanceAttente.setForeground(new java.awt.Color(255, 255, 255));
        actualiserOrdonnanceAttente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/ACTUALISER_LISTE.jpg"))); // NOI18N
        actualiserOrdonnanceAttente.setBorder(null);
        actualiserOrdonnanceAttente.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        actualiserOrdonnanceAttente.setFocusable(false);
        actualiserOrdonnanceAttente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                actualiserOrdonnanceAttenteActionPerformed(evt);
            }
        });

        jLabel21.setBackground(new java.awt.Color(1, 165, 250));
        jLabel21.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(255, 255, 255));
        jLabel21.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel21.setText("RECHERCHES AVANCEES AVEC DIFFERENTES OPTIONS (NOM PATITIENT, ETAT D'UNE ORDONNANCE PERIODIQUES...)");
        jLabel21.setOpaque(true);

        javax.swing.GroupLayout jPanel17Layout = new javax.swing.GroupLayout(jPanel17);
        jPanel17.setLayout(jPanel17Layout);
        jPanel17Layout.setHorizontalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel17Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel21, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(jPanel17Layout.createSequentialGroup()
                        .addGap(0, 131, Short.MAX_VALUE)
                        .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jPanel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jPanel15, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(186, 186, 186)
                        .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jPanel16, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(actualiserOrdonnanceAttente))
                        .addGap(0, 132, Short.MAX_VALUE)))
                .addContainerGap())
        );
        jPanel17Layout.setVerticalGroup(
            jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel17Layout.createSequentialGroup()
                .addComponent(jLabel21)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 104, Short.MAX_VALUE)
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel11, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel16, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(70, 70, 70)
                .addGroup(jPanel17Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel15, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel14, javax.swing.GroupLayout.PREFERRED_SIZE, 168, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(127, 127, 127)
                .addComponent(actualiserOrdonnanceAttente)
                .addGap(28, 28, 28))
        );

        navOngletListOrd.addTab("", new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imagePanel/RECHERCHES_AVANCEES.jpg")), jPanel17); // NOI18N

        javax.swing.GroupLayout listOrdonnanceLayout = new javax.swing.GroupLayout(listOrdonnance);
        listOrdonnance.setLayout(listOrdonnanceLayout);
        listOrdonnanceLayout.setHorizontalGroup(
            listOrdonnanceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(listOrdonnanceLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(navOngletListOrd)
        );
        listOrdonnanceLayout.setVerticalGroup(
            listOrdonnanceLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(listOrdonnanceLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(navOngletListOrd, javax.swing.GroupLayout.PREFERRED_SIZE, 661, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(jPanel13, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        MenuDocteurTabbedPane.addTab("", new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imagePanel/LISTE_ORDONNANCE.jpg")), listOrdonnance); // NOI18N

        listAgent.setBackground(new java.awt.Color(255, 255, 255));

        jPanel10.setBackground(new java.awt.Color(255, 255, 255));
        jPanel10.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(102, 204, 255)), "REPORTING", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N

        txtTitrerecherche.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        txtTitrerecherche.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        txtTitrerecherche.setText("<html><center>Rechercher patient par ( nom de , sexe, age, nombre des ordonnances, nom d'un medicament prescrit sur une ordonnance)</center></html>");

        txtRecherchePersonne.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtRecherchePersonne.setPreferredSize(new java.awt.Dimension(549, 35));
        txtRecherchePersonne.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txtRecherchePersonneKeyReleased(evt);
            }
        });

        rechercherTextParAgent.setFont(new java.awt.Font("Candara", 1, 12)); // NOI18N
        rechercherTextParAgent.setForeground(new java.awt.Color(255, 255, 255));
        rechercherTextParAgent.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/RECHERCHE.jpg"))); // NOI18N
        rechercherTextParAgent.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        rechercherTextParAgent.setFocusPainted(false);
        rechercherTextParAgent.setFocusable(false);
        rechercherTextParAgent.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rechercherTextParAgentActionPerformed(evt);
            }
        });

        actualiserListAgent.setFont(new java.awt.Font("Candara", 1, 12)); // NOI18N
        actualiserListAgent.setForeground(new java.awt.Color(255, 255, 255));
        actualiserListAgent.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/ACTUALISER_LISTE.jpg"))); // NOI18N
        actualiserListAgent.setBorder(null);
        actualiserListAgent.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        actualiserListAgent.setFocusPainted(false);
        actualiserListAgent.setFocusable(false);
        actualiserListAgent.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                actualiserListAgentActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel10Layout = new javax.swing.GroupLayout(jPanel10);
        jPanel10.setLayout(jPanel10Layout);
        jPanel10Layout.setHorizontalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel10Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(actualiserListAgent, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(rechercherTextParAgent, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(178, 178, 178))
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtTitrerecherche, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(txtRecherchePersonne, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel10Layout.setVerticalGroup(
            jPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel10Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(txtTitrerecherche, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(txtRecherchePersonne, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(rechercherTextParAgent, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(actualiserListAgent, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        tabListAgent.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tabListAgent.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "id", "N°", "NOM DU PATIENT", "SEXE", "AGE", "NBR. ORD", "ACTION"
            }
        ));
        tabListAgent.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jScrollPane3.setViewportView(tabListAgent);

        jPanel12.setBackground(new java.awt.Color(255, 255, 255));

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 367, Short.MAX_VALUE)
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 28, Short.MAX_VALUE)
        );

        txtRechercheTitreListAgent.setBackground(new java.awt.Color(255, 255, 255));
        txtRechercheTitreListAgent.setFont(new java.awt.Font("Candara", 1, 12)); // NOI18N
        txtRechercheTitreListAgent.setForeground(new java.awt.Color(102, 204, 255));
        txtRechercheTitreListAgent.setText("---");

        txtTitrerecherche1.setBackground(new java.awt.Color(1, 165, 250));
        txtTitrerecherche1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtTitrerecherche1.setForeground(new java.awt.Color(255, 255, 255));
        txtTitrerecherche1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        txtTitrerecherche1.setText("-----");
        txtTitrerecherche1.setOpaque(true);

        jPanel18.setBackground(new java.awt.Color(255, 255, 255));
        jPanel18.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createMatteBorder(1, 1, 1, 1, new java.awt.Color(102, 204, 255)), "REPORTING", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N

        btnExporterPageActuelListAgent.setFont(new java.awt.Font("Candara", 1, 12)); // NOI18N
        btnExporterPageActuelListAgent.setForeground(new java.awt.Color(255, 255, 255));
        btnExporterPageActuelListAgent.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/EXPORTER_LA_PAGE_COURANTE.jpg"))); // NOI18N
        btnExporterPageActuelListAgent.setBorder(null);
        btnExporterPageActuelListAgent.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnExporterPageActuelListAgent.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExporterPageActuelListAgentActionPerformed(evt);
            }
        });

        btnExporterToutListAgent.setBackground(new java.awt.Color(0, 204, 51));
        btnExporterToutListAgent.setFont(new java.awt.Font("Candara", 1, 12)); // NOI18N
        btnExporterToutListAgent.setForeground(new java.awt.Color(255, 255, 255));
        btnExporterToutListAgent.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/EXPORTER_TOUT.jpg"))); // NOI18N
        btnExporterToutListAgent.setBorder(null);
        btnExporterToutListAgent.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnExporterToutListAgent.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnExporterToutListAgentActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel18Layout = new javax.swing.GroupLayout(jPanel18);
        jPanel18.setLayout(jPanel18Layout);
        jPanel18Layout.setHorizontalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel18Layout.createSequentialGroup()
                .addGap(142, 142, 142)
                .addGroup(jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnExporterPageActuelListAgent)
                    .addComponent(btnExporterToutListAgent))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel18Layout.setVerticalGroup(
            jPanel18Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel18Layout.createSequentialGroup()
                .addContainerGap(20, Short.MAX_VALUE)
                .addComponent(btnExporterPageActuelListAgent, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnExporterToutListAgent)
                .addGap(19, 19, 19))
        );

        btnpageSuivanteListAgent.setFont(new java.awt.Font("Candara", 1, 12)); // NOI18N
        btnpageSuivanteListAgent.setForeground(new java.awt.Color(255, 255, 255));
        btnpageSuivanteListAgent.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/SUIVANT.jpg"))); // NOI18N
        btnpageSuivanteListAgent.setBorder(null);
        btnpageSuivanteListAgent.setBorderPainted(false);
        btnpageSuivanteListAgent.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnpageSuivanteListAgent.setFocusPainted(false);
        btnpageSuivanteListAgent.setFocusable(false);
        btnpageSuivanteListAgent.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnpageSuivanteListAgentActionPerformed(evt);
            }
        });

        btnPpagePrecedentListAgent.setFont(new java.awt.Font("Candara", 1, 12)); // NOI18N
        btnPpagePrecedentListAgent.setForeground(new java.awt.Color(255, 255, 255));
        btnPpagePrecedentListAgent.setIcon(new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imageBouton/PRECEDENT.jpg"))); // NOI18N
        btnPpagePrecedentListAgent.setBorder(null);
        btnPpagePrecedentListAgent.setBorderPainted(false);
        btnPpagePrecedentListAgent.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnPpagePrecedentListAgent.setFocusPainted(false);
        btnPpagePrecedentListAgent.setFocusable(false);
        btnPpagePrecedentListAgent.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPpagePrecedentListAgentActionPerformed(evt);
            }
        });

        paginationIndicateurListAgent.setBackground(new java.awt.Color(102, 204, 255));
        paginationIndicateurListAgent.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        paginationIndicateurListAgent.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        paginationIndicateurListAgent.setText("---");

        javax.swing.GroupLayout listAgentLayout = new javax.swing.GroupLayout(listAgent);
        listAgent.setLayout(listAgentLayout);
        listAgentLayout.setHorizontalGroup(
            listAgentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(listAgentLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(listAgentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, listAgentLayout.createSequentialGroup()
                        .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, listAgentLayout.createSequentialGroup()
                        .addGroup(listAgentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(listAgentLayout.createSequentialGroup()
                                .addComponent(btnPpagePrecedentListAgent)
                                .addGap(18, 18, 18)
                                .addComponent(paginationIndicateurListAgent, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnpageSuivanteListAgent, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(66, 66, 66))
                            .addGroup(listAgentLayout.createSequentialGroup()
                                .addGroup(listAgentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(jPanel10, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jPanel18, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(18, 18, 18)
                                .addGroup(listAgentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtTitrerecherche1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 1220, Short.MAX_VALUE))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                .addComponent(txtRechercheTitreListAgent, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        listAgentLayout.setVerticalGroup(
            listAgentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, listAgentLayout.createSequentialGroup()
                .addGroup(listAgentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(listAgentLayout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(paginationIndicateurListAgent, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(listAgentLayout.createSequentialGroup()
                        .addGroup(listAgentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(listAgentLayout.createSequentialGroup()
                                .addGap(96, 96, 96)
                                .addComponent(txtRechercheTitreListAgent))
                            .addGroup(listAgentLayout.createSequentialGroup()
                                .addGap(18, 18, 18)
                                .addComponent(txtTitrerecherche1, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(listAgentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(listAgentLayout.createSequentialGroup()
                                        .addComponent(jPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(jPanel18, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jPanel12, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(listAgentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnpageSuivanteListAgent)
                            .addGroup(listAgentLayout.createSequentialGroup()
                                .addGap(2, 2, 2)
                                .addComponent(btnPpagePrecedentListAgent)))))
                .addGap(14, 14, 14))
        );

        MenuDocteurTabbedPane.addTab("", new javax.swing.ImageIcon(getClass().getResource("/medisys/couche03_presentation/imagePanel/LISTE_AGENTS.jpg")), listAgent); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(nomEtProfilSuLabel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(18, 18, 18)
                        .addComponent(deconnexionButton, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(MenuDocteurTabbedPane, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(EntetePanel, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jToolBar1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(EntetePanel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(deconnexionButton)
                    .addComponent(nomEtProfilSuLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(MenuDocteurTabbedPane, javax.swing.GroupLayout.PREFERRED_SIZE, 718, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jToolBar1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void cbxListPersActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxListPersActionPerformed

        txtDateCreation.setText(DateTraitementServiceAutre.DateFrormatageJjMmAaaa(new Date()));
        txtNumOrdonnance.setText(genererCodeUnique("SOR"));
        cbxListPers.setEditable(true);

        Personnes pers = SortiePanelControlleur.gererSelectionPersonne((JComboBox<Object>) (Object) cbxListPers);
        this.patient = pers;

        if (pers != null) {

            Utilcontrolleur.affichageInfoPersonneDocteur(pers, txtNomPers, txtGenrePers, txtAutreInfoPers, txtAgePers);
            txtNomPatient.setText(pers.getNomPers());
            this.persExist = true;
            this.persInclusOrd = true;
        } else {
            // Optionnel : Que faire si personne n'est sélectionné ?
            txtNomPatient.setText("");
            this.persExist = false;
            this.persInclusOrd = false;

        }

    }//GEN-LAST:event_cbxListPersActionPerformed

    private void ajoutLigneSortieActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ajoutLigneSortieActionPerformed
        // TODO add your handling code here:
        Produits p = new Produits();
        IndicationsMed ind = new IndicationsMed();

        DefaultTableModel model = (DefaultTableModel) tabOrdDetail.getModel();

        int qteLs = (int) spQteProdLs.getValue();
        int qtePriz = (int) spQtePriz.getValue();
        int frqPriz = (int) spFreqPriz.getValue();
        int durePriz = (int) spDureePriz.getValue();
        String unitePriz = "";
        String autreInfoPriz = tfAutreInfoPriz.getText();

        if (cbxUnitePriz.getSelectedItem() != null) {
            unitePriz = cbxUnitePriz.getSelectedItem().toString();
        }

        try {

            String testSelectProd = cbxListProd.getSelectedItem().toString();
            if (cbxListProd.getSelectedIndex() <= 0 && !testSelectProd.equals("Choissisez ou tapez le nom du médicament...")) {
                JOptionPane.showMessageDialog(this, "Veillez choissisez ou tapez le nom du médicament...!");
                return;
            }

            if (qteLs <= 0) {
                JOptionPane.showMessageDialog(this, "La quantité doit être supérieure à zéro.");
                return;
            }

            String testSelectUnit = cbxUnitePriz.getSelectedItem().toString(); //Choix unité...
            if (testSelectUnit.equals("Choix unité...")) {
                JOptionPane.showMessageDialog(this, "INDICATION MEDICALE \n====================\nChoississez une unité pour la prise du ");
                return; // On arrête tout
            }

            if (qtePriz <= 0) {
                JOptionPane.showMessageDialog(this, "INDICATION MEDICALE \n====================\nLa quantité de la prise du médicament doit être supérieure à zéro.");
                return;
            }

            if (frqPriz <= 0) {
                JOptionPane.showMessageDialog(this, "INDICATION MEDICALE \n=================\nLa fréquence de la prise du médicament doit être supérieure à zéro.");
                return;
            }
            if (durePriz <= 0) {
                JOptionPane.showMessageDialog(this, "INDICATION MEDICALE \n=================\nLa durée de la prise du médicament doit être supérieure à zéro.");
                return;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Erreur : La quantité doit être un nombre entier valide.");
            return;
        }

        //Initialisation de l'instance IndicationsMed
        ind.setAutreInfoIm(autreInfoPriz);
        ind.setDureeIm(durePriz);
        ind.setQuantiteIm(qtePriz);
        ind.setFrequenceIm(frqPriz);
        ind.setUniteQteIm(unitePriz);

        Object selection = cbxListProd.getSelectedItem();
        if (selection instanceof Produits) {
            Produits prd = (Produits) selection;
            prd.setQuantiteStockProd(qteLs);

            int numLigne = model.getRowCount() + 1;

            //Ajout dans la liste pour la reutilisation
            this.listProds.add(prd);
            this.listInds.add(ind);

            model.addRow(new Object[]{
                null, // ID (souvent caché ou auto-incrémenté)
                numLigne, // N°
                prd.getNomProd(), // Désignation du médicament
                qteLs, // Quantité saisie (convertie en int)
                ind.toString(),
                prd.getNomEmballage(), // Date du jour
                "Supprimer" // Texte pour la colonne action
            });

            this.reinitInfoProd();

        } else {
            JOptionPane.showMessageDialog(this, "Veuillez sélectionner un produit valide.");
        }

        afficherButtonExporterDetailOrdonnance();

    }//GEN-LAST:event_ajoutLigneSortieActionPerformed

    private void cbxListProdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbxListProdActionPerformed
        // TODO add your handling code here:

        Produits produitSelection = SortiePanelControlleur.gererSelectionProduit((JComboBox<Object>) (Object) cbxListProd);
        affichageInfoProduitDocteur(produitSelection, txtNomEmb, txtQteStock);
    }//GEN-LAST:event_cbxListProdActionPerformed

    private void enregistrerOrdonnanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_enregistrerOrdonnanceActionPerformed
        Object selectionPatient = cbxListPers.getSelectedItem();
        Personnes patient = null;
        Mouvements mv = new Mouvements();

        mv.setCodeMouv(txtNumOrdonnance.getText());
        mv.setEtatMouv("attente");
        mv.setInitiateur("medecin");
        mv.setTypeMouv("SORTIE");
        mv.setMotifMouv(tfMotifMouv.getText());

        if (!(selectionPatient instanceof Personnes)) {
            JOptionPane.showMessageDialog(this, "Veuillez sélectionner un patient.");
            return;
        }

        if (!this.persInclusOrd) {
            JOptionPane.showMessageDialog(null, "Choisissez un patient dans la liste ou inserez un nouveau... : ");
            return;
        }

        DefaultTableModel model = (DefaultTableModel) tabOrdDetail.getModel();
        if (model.getRowCount() == 0) {
            JOptionPane.showMessageDialog(null, "La liste est vide.");
            return;
        }

        if (this.getPersExist()) {

            patient = (Personnes) selectionPatient;
            long idPers = (long) patient.getIdPers();

            MouvementsService ms = new MouvementsService();
            Mouvements mvt = ms.insererNouveau(mv, patient);
            mv.setIdMouv(mvt.getIdMouv());
        } else {
            MouvementsService ms = new MouvementsService();
            Mouvements mvt = ms.insererNouveau(mv, this.patient);
        }

        int i = 0;
        try {

            LigneSortiesService lss = new LigneSortiesService();

            lss.insertLordonnance(listProds, listInds, mv.getIdMouv());
            // 1. Avant d'utiliser 'patient', vérifie s'il existe
            if (this.patient != null) {
                String nomPatient = this.patient.getNomPers();
                // ... le reste de ton code qui utilise le patient
            } else {
                // 2. Si c'est null, affiche un message d'alerte au lieu de faire planter le programme
                javax.swing.JOptionPane.showMessageDialog(this,
                        "Erreur : Aucun patient n'est sélectionné pour cette ordonnance.",
                        "Patient introuvable",
                        javax.swing.JOptionPane.ERROR_MESSAGE);
            }
            model.setRowCount(0);

        } catch (NumberFormatException nfe) {
            JOptionPane.showMessageDialog(this, "Erreur quantité ligne " + (i + 1));
        } catch (HeadlessException e) {
            JOptionPane.showMessageDialog(this, "Erreur : " + e.getMessage());
        }
        rafraichirTableOrdonnance();
        this.persInclusOrd = false;
        this.persExist = false;
        this.listInds.clear();
        this.listProds.clear();
        this.patient = null;
        this.reinitInfoPers();
        this.desactiverBtnDetailOrdonnance();
        this.chargementTableauBord();
    }//GEN-LAST:event_enregistrerOrdonnanceActionPerformed

    private void afficheInfoPers(Personnes p) {
        if (p == null) {
            return;
        }

        this.txtNomPers.setText(p.getNomPers());
        this.txtAgePers.setText(DateTraitementServiceAutre.dateAge(p.getAgePers()) + " ans");
        this.txtAutreInfoPers.setText(p.getAutreInfoPers());

        PersonneService service = new PersonneService();
        List<Personnes> persList = service.listerToutesLesPersonnes();
        Utilcontrolleur.chargerEtInitialiserCombo(cbxListPers, persList);

        this.cbxListPers.setSelectedItem(p);
    }

    private void reinitInfoPers() {
        this.txtNomPers.setText("---");
        this.txtAgePers.setText("---");
        this.txtGenrePers.setText("---");
        this.txtAutreInfoPers.setText("---");
        cbxListPers.getEditor().setItem("Choissisez le nom de l'agent...");
    }

    private void formWindowOpened(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowOpened
        // TODO add your handling code here:
        AccueilControleur.afficheInfoUser(nomEtProfilSuLabel, su);
    }//GEN-LAST:event_formWindowOpened

    private void deconnexionButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deconnexionButtonActionPerformed
        // TODO add your handling code here:
        this.dispose();
        ConnexionFrame connexionFrame = new ConnexionFrame();
        connexionFrame.setVisible(true);
    }//GEN-LAST:event_deconnexionButtonActionPerformed

    private void nouveauPatientActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nouveauPatientActionPerformed
        // TODO add your handling code here:
        txtNumOrdonnance.setText(genererCodeUnique("SOR"));
        cbxListPers.getEditor().setItem("Choissisez ou tapez le nom du patient...");
        PersonneDialog dial = new PersonneDialog(null, true);
        dial.setLocationRelativeTo(this);
        dial.setVisible(true);
        if (dial.isValide()) {
            this.persInclusOrd = true;
            this.persExist = false;
            JOptionPane.showMessageDialog(this, "Personne creee : " + dial.getPatient().getNomPers());

            this.patient = dial.getPatient();
            Utilcontrolleur.affichageInfoPersonneDocteur(this.patient, txtNomPers, txtGenrePers, txtAutreInfoPers, txtAgePers);
        }
    }//GEN-LAST:event_nouveauPatientActionPerformed

    private void txtRecherchePersonneKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtRecherchePersonneKeyReleased

    }//GEN-LAST:event_txtRecherchePersonneKeyReleased

    private void MenuDocteurTabbedPaneStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_MenuDocteurTabbedPaneStateChanged
        // TODO add your handling code here:
        if (MenuDocteurTabbedPane.getSelectedIndex() == 2) {
            //rafraichirTableOrdonnance();
        }
        if (MenuDocteurTabbedPane.getSelectedIndex() == 1) {
            //rafraichirTableAgent();
        }
    }//GEN-LAST:event_MenuDocteurTabbedPaneStateChanged

    private void actualiserOrdonnanceAttenteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_actualiserOrdonnanceAttenteActionPerformed
        // TODO add your handling code here:

        this.txtRechercheTitreListOrdonnance.setText("Liste des ordonnances pour les differents patient (Agents ou stagiaires)");
        rafraichirTableOrdonnance();

        navOngletListOrd.setSelectedIndex(0);
    }//GEN-LAST:event_actualiserOrdonnanceAttenteActionPerformed

    private void btnpageSuivanteListAgentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnpageSuivanteListAgentActionPerformed
        // TODO add your handling code here:// 1. Calculer le nombre total de pages via le service
        PersonneService ps = new PersonneService();
        int totalPages = ps.getTotalPages(lignesParPage);

        // On n'augmente la page QUE SI on n'est pas déjà au maximum
        if (pageActuelle < totalPages) {
            pageActuelle++;
            raffraichirAffichagePageListAgent();
        }
    }//GEN-LAST:event_btnpageSuivanteListAgentActionPerformed

    private void btnPpagePrecedentListAgentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPpagePrecedentListAgentActionPerformed
        // TODO add your handling code here:
        if (pageActuelle > 1) {
            pageActuelle--; // On recule d'une page

            // 2. Mettre à jour l'affichage (Table + Label Page X/Y)
            raffraichirAffichagePageListAgent();
        } else {
            // Optionnel : Message si on clique alors qu'on est à la page 1
            // JOptionPane.showMessageDialog(this, "Vous êtes déjà à la première page.");
        }
    }//GEN-LAST:event_btnPpagePrecedentListAgentActionPerformed

    private void btnPageSuivanteListOrdonnanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPageSuivanteListOrdonnanceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnPageSuivanteListOrdonnanceActionPerformed

    private void btnPagePrecedentListOrdonnanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPagePrecedentListOrdonnanceActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnPagePrecedentListOrdonnanceActionPerformed

    private void actualiserListAgentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_actualiserListAgentActionPerformed
        // TODO add your handling code here:
        rafraichirTableAgent();
        txtRecherchePersonne.setText("");
    }//GEN-LAST:event_actualiserListAgentActionPerformed

    private void btnNouvelleOrdonnanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNouvelleOrdonnanceActionPerformed
        // TODO add your handling code here:
        effacerTableau(tabOrdDetail);
        activerBtnDetailOrdonnance();
        reinitialiserEntete();
        this.reinitInfoPers();
        this.reinitInfoProd();
        afficherButtonExporterDetailOrdonnance();
    }//GEN-LAST:event_btnNouvelleOrdonnanceActionPerformed

    private void reinitialiserEntete() {
        txtDateCreation.setText(DateTraitementServiceAutre.DateFrormatageJjMmAaaa(new Date()));
        txtNumOrdonnance.setText(genererCodeUnique("SOR"));
        txtNomPatient.setText("xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx");
        afficherButtonExporterDetailOrdonnance();
    }

    private void viderListOrdonnanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_viderListOrdonnanceActionPerformed
        // TODO add your handling code here:
        effacerTableau(tabOrdDetail);
        reinitialiserEntete();
        afficherButtonExporterDetailOrdonnance();
        this.reinitInfoPers();
        this.reinitInfoProd();

    }//GEN-LAST:event_viderListOrdonnanceActionPerformed

    private void appliquerFiltreOrdonnanceParPeriode(String type, JTable tab, String titreTab) {

        this.pageActuelle = 1; // On revient à la page 1 lors d'un changement de filtre
        MouvementsService ms = new MouvementsService();
        Object[][] data = null;
        if (type.equals("Tous")) {
            data = ms.trouverParOrdonnanceMedecinTous();
        } else {
            data = ms.trouverOrdonnanceParPeriode(type, pageActuelle, lignesParPage);
        }

        chargerDonneesTable(tab, data);
        
        if (tab.getName().equals("tabResumeJournalier") || tab.getName().equals("tabResumeHebdomadaire") || tab.getName().equals("tabResumeMensuel")) {
            txtResumeOrdonnance.setText(titreTab + " " + data.length + " items trouvé(s).");
        } else {
            txtRechercheTitreListOrdonnance.setText(titreTab + " " + data.length + " items trouvé(s).");
        }
        
        paginationIndicateurListOrdonnance.setText(ms.getTextePagination(pageActuelle, lignesParPage));
        int totalPages = ms.getTotalPages(lignesParPage);
        btnPageSuivanteListOrdonnance.setEnabled(pageActuelle < totalPages);
        btnPagePrecedentListOrdonnance.setEnabled(pageActuelle > 1);
    }

    private void appliquerFiltrePatientParPeriode(String type, JTable tab, String titreTable) {

        this.pageActuelle = 1; // On revient à la page 1 lors d'un changement de filtre
        PersonneService ps = new PersonneService();
        Object[][] data = ps.trouverPatientConsulteParPeriode(type, pageActuelle, lignesParPage);
        if (data.length == 0) {
            JOptionPane.showMessageDialog(this, "Aucune consultaion éffectuée jusque là");
            return;
        }
        chargerDonneesTable(tab, data);

        this.txtTitrerecherche1.setText(titreTable + " " + data.length + " items trouvé(s)");
        paginationIndicateurListAgent.setText(ps.getTextePagination(pageActuelle, lignesParPage));
        int totalPages = ps.getTotalPages(lignesParPage);
        btnpageSuivanteListAgent.setEnabled(pageActuelle < totalPages);
        btnPpagePrecedentListAgent.setEnabled(pageActuelle > 1);
        MenuDocteurTabbedPane.setSelectedIndex(3);
    }

    private void txtRechercheOrdonnanceKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txtRechercheOrdonnanceKeyReleased

    }//GEN-LAST:event_txtRechercheOrdonnanceKeyReleased

    private void actionPeriodJournalierActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_actionPeriodJournalierActionPerformed
        // TODO add your handling code here:
        String periode = "Journalier";
        this.appliquerFiltreOrdonnanceParPeriode(periode, tabDocOrdAttente, "Liste des ordonnances de la journée :  ");

        navOngletListOrd.setSelectedIndex(0);
    }//GEN-LAST:event_actionPeriodJournalierActionPerformed

    private void actionPeriodeHebdomadaireActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_actionPeriodeHebdomadaireActionPerformed
        // TODO add your handling code here:
        String periode = "Hebdomadaire";
        this.appliquerFiltreOrdonnanceParPeriode(periode, tabDocOrdAttente, "Liste des ordonnances de la semaine :  ");

        navOngletListOrd.setSelectedIndex(0);
    }//GEN-LAST:event_actionPeriodeHebdomadaireActionPerformed

    private void actionPeriodeMensuelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_actionPeriodeMensuelActionPerformed
        // TODO add your handling code here:
        String periode = "Mensuel";
        this.appliquerFiltreOrdonnanceParPeriode(periode, tabDocOrdAttente, "Liste des ordonnances du mois :  ");
        navOngletListOrd.setSelectedIndex(0);
    }//GEN-LAST:event_actionPeriodeMensuelActionPerformed

    private void actionPeriodeTrimestrielActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_actionPeriodeTrimestrielActionPerformed
        // TODO add your handling code here:
        String periode = "Trimestriel";
        this.appliquerFiltreOrdonnanceParPeriode(periode, tabDocOrdAttente, "Liste des ordonnances du trimestre :  ");
        navOngletListOrd.setSelectedIndex(0);
    }//GEN-LAST:event_actionPeriodeTrimestrielActionPerformed

    private void actionPeriodeSemestreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_actionPeriodeSemestreActionPerformed
        // TODO add your handling code here:
        String periode = "Semestriel";
        this.appliquerFiltreOrdonnanceParPeriode(periode, tabDocOrdAttente, "Liste des ordonnances du semestre. ");
        navOngletListOrd.setSelectedIndex(0);
    }//GEN-LAST:event_actionPeriodeSemestreActionPerformed

    private void actionPeriodeAnnuelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_actionPeriodeAnnuelActionPerformed
        // TODO add your handling code here:
        String periode = "Annuel";
        this.appliquerFiltreOrdonnanceParPeriode(periode, tabDocOrdAttente,"Liste des ordonnances de l'année :  ");
        navOngletListOrd.setSelectedIndex(0);
    }//GEN-LAST:event_actionPeriodeAnnuelActionPerformed

    private void actionStatutFiltreAttenteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_actionStatutFiltreAttenteActionPerformed
        // TODO add your handling code here:
        filtrerOrdonnanceParStatut("attente");
        navOngletListOrd.setSelectedIndex(0);
    }//GEN-LAST:event_actionStatutFiltreAttenteActionPerformed

    private void actionStatutFiltreValideActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_actionStatutFiltreValideActionPerformed
        // TODO add your handling code here:
        filtrerOrdonnanceParStatut("valide");
        navOngletListOrd.setSelectedIndex(0);
    }//GEN-LAST:event_actionStatutFiltreValideActionPerformed

    private void rechercherOrdonnanceParDateIntervalleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rechercherOrdonnanceParDateIntervalleActionPerformed
        // TODO add your handling code here:

        Date dateD = pickerDebut.getDate();
        Date dateF = pickerFin.getDate();
        if (dateD == null || dateF == null) {
            JOptionPane.showMessageDialog(this, "Veuillez sélectionner les deux dates de l'intervalle.");
            return;
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String d = sdf.format(dateD);
        String f = sdf.format(dateF);

        // 2. Vérification de la cohérence
        if (dateD != null && dateF != null) {
            if (dateD.after(dateF)) {
                JOptionPane.showMessageDialog(this,
                        "Erreur : La date de début ne peut pas être après la date de fin.",
                        "Intervalle de date invalide",
                        JOptionPane.ERROR_MESSAGE);
                return; // On arrête tout ici
            }
        }

        MouvementsService ms = new MouvementsService();
        // Appel du service
        Object[][] data = ms.trouverOrdonnanceIntervalleDate(d, f, pageActuelle, lignesParPage);

        this.txtRechercheTitreListOrdonnance.setText("Liste des ordonnances triées par intervalle de date : [" + DateTraitementServiceAutre.DateFrormatageJjMmAaaa(dateD) + "  -  " + DateTraitementServiceAutre.DateFrormatageJjMmAaaa(dateF) + "], soit "+data.length+" item(s) trouvé(s).");
        chargerDonneesTable(tabDocOrdAttente, data);
        paginationIndicateurListOrdonnance.setText(ms.getTextePagination(pageActuelle, lignesParPage));
        int totalPages = ms.getTotalPages(lignesParPage);
        btnpageSuivanteListAgent.setEnabled(pageActuelle < totalPages);
        btnPpagePrecedentListAgent.setEnabled(pageActuelle > 1);

        navOngletListOrd.setSelectedIndex(0);
    }//GEN-LAST:event_rechercherOrdonnanceParDateIntervalleActionPerformed

    private void btnExporterPageActuelListOrdonnanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExporterPageActuelListOrdonnanceActionPerformed
        // TODO add your handling code here:
        // 1. Vérifier si la table n'est pas vide (optionnel mais conseillé)
        if (tabDocOrdAttente.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "La table est vide, rien à exporter !");
            return;
        }

        // 2. Appeler la méthode de ton contrôleur
        // Remplace "jTableAgents" par le nom de ta JTable dans NetBeans
        String nomDuFichier = "Rapport_Medisys_Ordonnances";

        // On appelle la méthode statique que nous avons créée
        ExcelManipulationService.genererUnFichierExcelDepuisJTable(tabDocOrdAttente, nomDuFichier);

        JOptionPane.showMessageDialog(this, "Exportation Réussie avec succès. Le nom de fichier est : " + nomDuFichier);
    }//GEN-LAST:event_btnExporterPageActuelListOrdonnanceActionPerformed

    private void btnExporterToutListOrdonnanceListOrdonnanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExporterToutListOrdonnanceListOrdonnanceActionPerformed
        // TODO add your handling code here:
        MouvementsService ms = new MouvementsService();
        Object[][] data = ms.trouverOrdonnanceMedecin();
        if (data.length == 0) {
            JOptionPane.showMessageDialog(this, "La table est vide, rien à exporter !");
            return;
        }

        String nomDuFichier = "Rapport_Medisys_Ordonnances_Tous";

        ExcelManipulationService.genererUnFichierExcelAvecTab(data, nomDuFichier);

        JOptionPane.showMessageDialog(this, "Exportation réussie avec succès. Le nom de fichier est : " + nomDuFichier);
    }//GEN-LAST:event_btnExporterToutListOrdonnanceListOrdonnanceActionPerformed

    private void btnExporterPageActuelListAgentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExporterPageActuelListAgentActionPerformed
        // TODO add your handling code here:
        if (tabListAgent.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "La table est vide, rien à exporter !");
            return;
        }

        // 2. Appeler la méthode de ton contrôleur
        // Remplace "jTableAgents" par le nom de ta JTable dans NetBeans
        String nomDuFichier = "Rapport_Medisys_Agents";

        // On appelle la méthode statique que nous avons créée
        ExcelManipulationService.genererUnFichierExcelDepuisJTable(tabListAgent, nomDuFichier);

        JOptionPane.showMessageDialog(this, "Exportation réussie avec succès. Le nom de fichier est : " + nomDuFichier);
    }//GEN-LAST:event_btnExporterPageActuelListAgentActionPerformed

    private void btnExporterToutListAgentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExporterToutListAgentActionPerformed
        // TODO add your handling code here:

        PersonneService ms = new PersonneService();
        Object[][] data = ms.trouverPlusieursPersonnesAvecOrdonnance();
        if (data.length == 0) {
            JOptionPane.showMessageDialog(this, "La table est vide, rien à exporter !");
            return;
        }

        String nomDuFichier = "Rapport_Medisys_Agents_Tous";

        ExcelManipulationService.genererUnFichierExcelAvecTab(data, nomDuFichier);

        JOptionPane.showMessageDialog(this, "Exportation réussie avec succès. Le nom de fichier est : " + nomDuFichier);
    }//GEN-LAST:event_btnExporterToutListAgentActionPerformed

    private void exporterDetailOrdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exporterDetailOrdActionPerformed
        // TODO add your handling code here:
        if (tabOrdDetail.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "Impossible d'exporter, car l'ordonnance est vide : Aucun produit sur la liste !");
            return;
        }

        // 2. Appeler la méthode de ton contrôleur
        // Remplace "jTableAgents" par le nom de ta JTable dans NetBeans
        String nomDuFichier = "Rapport_Medisys_Details_ordonnance";

        // On appelle la méthode statique que nous avons créée
        ExcelManipulationService.genererUnFichierExcelDepuisJTable(tabOrdDetail, nomDuFichier);

        JOptionPane.showMessageDialog(this, "Exportation Réussie avec succès. Le nom de fichier est : " + nomDuFichier);
    }//GEN-LAST:event_exporterDetailOrdActionPerformed

    private void rechercherTextParOrdonnanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rechercherTextParOrdonnanceActionPerformed
        // TODO add your handling code here:
        String rechercherText = txtRechercheOrdonnance.getText();
        String titreRecherche = "Liste des ordonnances recherchées par nom du produit, soit code ordonnance, soit status, soit nom du patient, nom d'un medicament dans l'ordonannce : ";
        if (rechercherText == null || rechercherText.equals("")) {
            JOptionPane.showMessageDialog(this, "Veillez écrire un motif pour éffectuer la recherche");
            return;
        }
        rechercheTextOrdonnance(rechercherText, titreRecherche);
        txtRechercheOrdonnance.setText("");
        navOngletListOrd.setSelectedIndex(0);
    }//GEN-LAST:event_rechercherTextParOrdonnanceActionPerformed

    private void rafraichirTableauAvecRecherche(String textSaisi, String titreRecherche) {
        // Appel au service
        PersonneService ps = new PersonneService();

        Object[][] data = ps.rechercherContextPersonnne(textSaisi, pageActuelle, lignesParPage);
        chargerDonneesTable(tabListAgent, data);

        int totalPages = ps.getTotalPages(lignesParPage);

        this.txtTitrerecherche1.setText(titreRecherche + " " + data.length + " items trouvé(s) pour --- " + textSaisi + " ---");
        paginationIndicateurListAgent.setText(ps.getTextePagination(pageActuelle, lignesParPage));
        btnPpagePrecedentListAgent.setEnabled(pageActuelle < totalPages);
        btnpageSuivanteListAgent.setEnabled(pageActuelle > 1);

    }

    private void rechercherTextParAgentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rechercherTextParAgentActionPerformed
        // TODO add your handling code here:
        String saisie = txtRecherchePersonne.getText();
        String titreRecherche = "Liste des patients triés par nom de Patient, sexe, age, nombre d'ordonnances, nom d'un produit prescrit :  ";

        rafraichirTableauAvecRecherche(saisie, titreRecherche);

    }//GEN-LAST:event_rechercherTextParAgentActionPerformed

    private void jPanel3MouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel3MouseReleased
        // TODO add your handling code here:
        filtrerOrdonnanceParStatut("attente");
    }//GEN-LAST:event_jPanel3MouseReleased

    private void jPanel20MouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel20MouseReleased
        // TODO add your handling code here:

        String titreRecherche = "Liste d'agents consultés aujourd'hui :  ";
        String periode = "Journalier";
        this.appliquerFiltrePatientParPeriode(periode, this.tabListAgent, titreRecherche);
    }//GEN-LAST:event_jPanel20MouseReleased

    private void jPanel21MouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel21MouseReleased
        // TODO add your handling code here:

        String periode = "Mensuel";
        this.appliquerFiltreOrdonnanceParPeriode(periode, tabDocOrdAttente, "Liste des ordonnances du mois actuel : ");
        MenuDocteurTabbedPane.setSelectedIndex(2);
    }//GEN-LAST:event_jPanel21MouseReleased


    private void tabResumeJournalierMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tabResumeJournalierMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_tabResumeJournalierMouseClicked

    private void resumerRapideOrdonnanceStateChanged(javax.swing.event.ChangeEvent evt) {//GEN-FIRST:event_resumerRapideOrdonnanceStateChanged
        // TODO add your handling code here:
        MouvementsService ms = new MouvementsService();
        if (resumerRapideOrdonnance.getSelectedIndex() == 0) {
            appliquerFiltreOrdonnanceParPeriode("Journalier", this.tabResumeJournalier, "Liste des ordonnances de la journée :  ");
        }
        if (resumerRapideOrdonnance.getSelectedIndex() == 1) {
            appliquerFiltreOrdonnanceParPeriode("Hebdomadaire", this.tabResumeHebdomadaire, "Liste des ordonnances de la semaine :  ");
        }
        if (resumerRapideOrdonnance.getSelectedIndex() == 2) {
            appliquerFiltreOrdonnanceParPeriode("Mensuel", this.tabResumeMensuel, "Liste des ordonnances du mois  :  ");
        }
    }//GEN-LAST:event_resumerRapideOrdonnanceStateChanged

    private void jPanel23MouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel23MouseReleased
        // TODO add your handling code here:

        String periode = "Tous";
        this.appliquerFiltreOrdonnanceParPeriode(periode, tabDocOrdAttente, "Liste de toutes les ordonnances prescrites :  ");
        MenuDocteurTabbedPane.setSelectedIndex(2);
    }//GEN-LAST:event_jPanel23MouseReleased

    private void jPanel24MouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel24MouseReleased
        // TODO add your handling code here:
        String periode = "Hebdomadaire";
        String titreRecherche = "Liste d'agents consultés la semaine en cours :  ";
        this.appliquerFiltrePatientParPeriode(periode, this.tabListAgent, titreRecherche);
    }//GEN-LAST:event_jPanel24MouseReleased

    private void jPanel25MouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel25MouseReleased
        // TODO add your handling code here:

        String periode = "Hebdomadaire";
        this.appliquerFiltreOrdonnanceParPeriode(periode, tabDocOrdAttente, "Liste des ordonnances de la semaine :  ");
        MenuDocteurTabbedPane.setSelectedIndex(2);
    }//GEN-LAST:event_jPanel25MouseReleased

    private void voirOrdonnanceResume(JTable sourceTable) {
        int confirm = JOptionPane.showConfirmDialog(null, "Vous voulez voir le detail de l'ordonannce ?", "Confirmation", JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (confirm == JOptionPane.YES_OPTION) {
            int row = sourceTable.getSelectedRow();
            if (row != -1) {
                int modelRow = sourceTable.convertRowIndexToModel(row);
                Object idMouv = sourceTable.getModel().getValueAt(modelRow, 0);
                Object codeMouv = sourceTable.getModel().getValueAt(modelRow, 2);
                Object dateMouv = sourceTable.getModel().getValueAt(modelRow, 4);
                PrincipalDocteurFrame.this.ajouterProduitALordonnance((Long) idMouv, String.valueOf(codeMouv), String.valueOf(dateMouv));

            }
        }
    }

    private void rechercheTextOrdonnance(String textSaisie, String titreRecherche) {
        MouvementsService ms = new MouvementsService();

        Object[][] data = ms.rechercherMouvementsPagine(textSaisie, pageActuelle, lignesParPage);

        this.txtRechercheTitreListOrdonnance.setText(titreRecherche + " " + data.length + " items trouvé(s) pour --- " + textSaisie + " ---");
        chargerDonneesTable(tabDocOrdAttente, data);

        paginationIndicateurListOrdonnance.setText(ms.getTextePagination(pageActuelle, lignesParPage));

        // 3. Activer ou désactiver les boutons
        int totalPages = ms.getTotalPages(lignesParPage);
        btnPagePrecedentListOrdonnance.setEnabled(pageActuelle < totalPages);
        btnPageSuivanteListOrdonnance.setEnabled(pageActuelle > 1);

    }

    private void filtrerOrdonnanceParStatut(String statut) {
        this.statutActuel = statut;

        this.txtRechercheTitreListOrdonnance.setText("Liste des ordonnances triées de statut : [" + statutActuel + "], ");
        this.pageActuelle = 1; // Toujours reset à la page 1 lors d'un changement de filtre
        chargerOrdonnanceParStatut();
    }

    private void chargerOrdonnanceParStatut() {
        MouvementsService ms = new MouvementsService();
        Object[][] data = ms.getListeParStatut(statutActuel, pageActuelle, lignesParPage);

        if (data.length == 0) {
            JOptionPane.showMessageDialog(null, "Aucune ordonnance en attende!");
            return;
        }

        paginationIndicateurListOrdonnance.setText(ms.getTextePagination(pageActuelle, lignesParPage));
        chargerDonneesTable(tabDocOrdAttente, data);

        // Gestion de l'activation des boutons suivant/précédent
        btnPageSuivanteListOrdonnance.setEnabled(data.length == lignesParPage);
        btnPagePrecedentListOrdonnance.setEnabled(pageActuelle > 1);
        MenuDocteurTabbedPane.setSelectedIndex(2);
    }

    public void raffraichirAffichagePageListAgent() {

        PersonneService ps = new PersonneService();
        Object[][] data = ps.getDonneesPaginees(pageActuelle, lignesParPage);
        chargerDonneesTable(tabListAgent, data);

        paginationIndicateurListAgent.setText(ps.getTextePagination(pageActuelle, lignesParPage));

        this.txtTitrerecherche1.setText("Liste des patients  :  " + data.length + " item(s) trouvé(s).");

        int totalPages = ps.getTotalPages(lignesParPage);
        btnpageSuivanteListAgent.setEnabled(pageActuelle < totalPages);
        btnPpagePrecedentListAgent.setEnabled(pageActuelle > 1);
    }

    public void raffaichirAffichagePageListOrdonnance() {

        MouvementsService ms = new MouvementsService();
        Object[][] data = ms.getDonneesPaginees(pageActuelle, lignesParPage);

        this.txtRechercheTitreListOrdonnance.setText("Liste des ordonnances pour les differents patient (Agents ou stagiaires) :  " + data.length + " item(s) trouvé(s).");
        chargerDonneesTable(tabDocOrdAttente, data);
        paginationIndicateurListAgent.setText(ms.getTextePagination(pageActuelle, lignesParPage));

        int totalPages = ms.getTotalPages(lignesParPage);
        btnpageSuivanteListAgent.setEnabled(pageActuelle < totalPages);
        btnPpagePrecedentListAgent.setEnabled(pageActuelle > 1);
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
//        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
//        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
//         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
//         */
//        try {
//            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
//                if ("Nimbus".equals(info.getName())) {
//                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
//                    break;
//                }
//            }
//        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
//            logger.log(java.util.logging.Level.SEVERE, null, ex);
//        }
//        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new PrincipalDocteurFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel EntetePanel;
    public javax.swing.JTabbedPane MenuDocteurTabbedPane;
    private javax.swing.JButton actionPeriodJournalier;
    private javax.swing.JButton actionPeriodeAnnuel;
    private javax.swing.JButton actionPeriodeHebdomadaire;
    private javax.swing.JButton actionPeriodeMensuel;
    private javax.swing.JButton actionPeriodeSemestre;
    private javax.swing.JButton actionPeriodeTrimestriel;
    private javax.swing.JButton actionStatutFiltreAttente;
    private javax.swing.JButton actionStatutFiltreValide;
    private javax.swing.JButton actualiserListAgent;
    private javax.swing.JButton actualiserOrdonnanceAttente;
    private javax.swing.JButton ajoutLigneSortie;
    private javax.swing.JButton btnExporterPageActuelListAgent;
    private javax.swing.JButton btnExporterPageActuelListOrdonnance;
    private javax.swing.JButton btnExporterToutListAgent;
    private javax.swing.JButton btnExporterToutListOrdonnance;
    private javax.swing.JButton btnNouvelleOrdonnance;
    private javax.swing.JButton btnPagePrecedentListOrdonnance;
    private javax.swing.JButton btnPageSuivanteListOrdonnance;
    private javax.swing.JButton btnPpagePrecedentListAgent;
    private javax.swing.JButton btnpageSuivanteListAgent;
    private javax.swing.JComboBox<String> cbxListPers;
    private javax.swing.JComboBox<String> cbxListProd;
    private javax.swing.JComboBox<String> cbxUnitePriz;
    private javax.swing.JButton deconnexionButton;
    private javax.swing.JButton enregistrerOrdonnance;
    private javax.swing.JButton exporterDetailOrd;
    private javax.swing.ButtonGroup gbEtatMouv;
    private javax.swing.ButtonGroup gbPeriode;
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
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel18;
    private javax.swing.JPanel jPanel20;
    private javax.swing.JPanel jPanel21;
    private javax.swing.JPanel jPanel23;
    private javax.swing.JPanel jPanel24;
    private javax.swing.JPanel jPanel25;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JToolBar jToolBar1;
    private javax.swing.JPanel listAgent;
    private javax.swing.JPanel listOrdonnance;
    private javax.swing.JPanel miseAJourOrdonnance;
    private javax.swing.JTabbedPane navOngletListOrd;
    private javax.swing.JLabel nomEtProfilSuLabel;
    private javax.swing.JButton nouveauPatient;
    private javax.swing.JLabel paginationIndicateurListAgent;
    private javax.swing.JLabel paginationIndicateurListOrdonnance;
    private com.toedter.calendar.JDateChooser pickerDebut;
    private com.toedter.calendar.JDateChooser pickerFin;
    private javax.swing.JButton rechercherOrdonnanceParDateIntervalle;
    private javax.swing.JButton rechercherTextParAgent;
    private javax.swing.JButton rechercherTextParOrdonnance;
    private javax.swing.JScrollPane resumeHebdomadaireListe;
    private javax.swing.JScrollPane resumeJournalierListe;
    private javax.swing.JScrollPane resumeMensuelListe;
    private javax.swing.JTabbedPane resumerRapideOrdonnance;
    private javax.swing.JSpinner spDureePriz;
    private javax.swing.JSpinner spFreqPriz;
    private javax.swing.JSpinner spQtePriz;
    private javax.swing.JSpinner spQteProdLs;
    private javax.swing.JTable tabDocOrdAttente;
    private javax.swing.JTable tabListAgent;
    private javax.swing.JTable tabOrdDetail;
    private javax.swing.JTable tabResumeHebdomadaire;
    private javax.swing.JTable tabResumeJournalier;
    private javax.swing.JTable tabResumeMensuel;
    private javax.swing.JPanel tableauBord;
    private javax.swing.JTextField tfAutreInfoPriz;
    private javax.swing.JTextPane tfMotifMouv;
    private javax.swing.JLabel txtAgePers;
    private javax.swing.JLabel txtAutreInfoPers;
    public javax.swing.JLabel txtDateCreation;
    private javax.swing.JLabel txtGenrePers;
    private javax.swing.JLabel txtMarkerOrdonnanceAttente;
    private javax.swing.JLabel txtMarkerOrdonnanceSemaine;
    private javax.swing.JLabel txtMarkerPersConsulter;
    private javax.swing.JLabel txtMarkerPersConsulterMoi;
    private javax.swing.JLabel txtMarkerPersConsulterSemaine;
    private javax.swing.JLabel txtMarkerPersOrdonnanceTous;
    private javax.swing.JLabel txtNomEmb;
    public javax.swing.JLabel txtNomPatient;
    private javax.swing.JLabel txtNomPers;
    public javax.swing.JLabel txtNumOrdonnance;
    private javax.swing.JLabel txtQteStock;
    private javax.swing.JTextField txtRechercheOrdonnance;
    private javax.swing.JTextField txtRecherchePersonne;
    private javax.swing.JLabel txtRechercheTitreListAgent;
    private javax.swing.JLabel txtRechercheTitreListOrdonnance;
    private javax.swing.JLabel txtResumeOrdonnance;
    private javax.swing.JLabel txtResumeOrdonnance1;
    private javax.swing.JLabel txtTitrerecherche;
    private javax.swing.JLabel txtTitrerecherche1;
    private javax.swing.JButton viderListOrdonnance;
    // End of variables declaration//GEN-END:variables

    @Override
    public void ajouterProduitALordonnance(Long idMouv, String codeMouv, String dateMouv) {

        LigneSortiesService service = new LigneSortiesService();
        Map<LigneSorties, IndicationsMed> map = service.getDetailOrdonnance((long) idMouv);

        this.listInds = new ArrayList<>(map.values());

// --- Exemple d'utilisation simple après récupération ---
        System.out.println("Nombre d'indications : " + this.listInds.size());

        // Affichage simple pour tester
        map.forEach((ls, im) -> {
            System.out.println("Produit : " + ls.getNomProduit() + " -> Posologie : " + im.toString());
        });

        Object[][] data = Utilcontrolleur.genererDataDepuisMap(map, tabOrdDetail);

        MouvementsService mss = new MouvementsService();
        Mouvements mvt = mss.trouverParId(idMouv);
        String dateOrd = DateTraitementServiceAutre.formaterDateSimple(mvt.getDateMouv());

        PersonneService serviceP = new PersonneService();
        Personnes pers = serviceP.obtenirPersonne((long) idMouv);

        if (data == null || data.length == 0) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "L'ordonnance ne contient aucun produit.",
                    "Détails vides",
                    javax.swing.JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        System.out.print("CODE  ORDONNANCE : " + mvt.getCodeMouv());
        chargerDonneesTable(tabOrdDetail, data);
        OrdonnanceControleur.afficherEntete(this, String.valueOf(mvt.getCodeMouv()), String.valueOf(pers.getNomPers()), String.valueOf(dateOrd));
        Utilcontrolleur.affichageInfoPersonneDocteur(pers, this.txtNomPers, this.txtGenrePers, this.txtAutreInfoPers, this.txtAgePers);
        //
        MenuDocteurTabbedPane.setSelectedIndex(1);
        tabOrdDetail.requestFocus();
    }

}
