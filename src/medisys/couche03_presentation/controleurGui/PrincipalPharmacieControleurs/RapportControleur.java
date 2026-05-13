/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche03_presentation.controleurGui.PrincipalPharmacieControleurs;

import com.toedter.calendar.JDateChooser;
import com.toedter.calendar.JMonthChooser;
import com.toedter.calendar.JYearChooser;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JRadioButton;
import javax.swing.JTable;
import medisys.couche01_dao.entite.LigneEntree;
import medisys.couche01_dao.entite.Mouvement;
import medisys.couche01_dao.entite.Produit;
import medisys.couche02_service.autreService.DateTraitement;
import medisys.couche02_service.autreService.ExcelManipulationService;
import medisys.couche02_service.entitesServices.LigneEntreeService;
import medisys.couche02_service.entitesServices.MouvementService;
import medisys.couche02_service.entitesServices.ProduitService;

/**
 *
 * @author HP ELITEBOOK
 */
public class RapportControleur {

    public static void rechercheProdParEtaStock(JTable listeEtatProduitsTable, JLabel titreListeProLabel, JComboBox etatProdComboBox) {
        ProduitService produitService = new ProduitService();
        List<Produit> listProd = new ArrayList<>();
        //
        String type = etatProdComboBox.getSelectedItem().toString();

        // Choix des données
        switch (type) {
            case "TOUS LES PRODUITS":
                listProd = produitService.afficherTousProduits();
                titreListeProLabel.setText("LISTE DES  " + type);
                break;

            case "SEUIL CRITIQUE":
                listProd = produitService.produitAtteintSeuilMinFiltre();
                titreListeProLabel.setText("LISTE DES PRODUIT AYANT ATTEINT LE" + type);
                break;

            case "RUPTURE":
                listProd = produitService.produitRuptureFiltre();
                titreListeProLabel.setText("LISTE DES PRODUIT EN " + type + " DE STOCK");
                break;
        }
        //
        int ligne = listProd.size();
        int colonne = 9;
        Object dataProd[][] = new Object[ligne][colonne];

        // Remplir le tableau
        int cpt = 0;
        for (Produit prodO : listProd) {
            dataProd[cpt][0] = cpt + 1;
            dataProd[cpt][1] = prodO;
            dataProd[cpt][2] = prodO.getIdEmballageProd();
            dataProd[cpt][3] = prodO.getNomEmbPtProd();
            dataProd[cpt][4] = prodO.getNbrPcEmbPtProd();
            dataProd[cpt][5] = prodO.getQteStockProd();
            dataProd[cpt][6] = prodO.getSeuilMaxProd();
            dataProd[cpt][7] = prodO.getSeuilMinProd();
            dataProd[cpt][8] = prodO.getDateMajProd();
            cpt++;
        }

        // Appliquer le modèle au tableau
        listeEtatProduitsTable.setModel(new javax.swing.table.DefaultTableModel(
                dataProd,
                new String[]{
                    "N°", "Nom", "EMBALLAGE", "Unité/ Enb", "Nbr. Pièce", "Qté Stock", "S. Max", "S.Min", "Date MAJ"
                }
        ));

    }

    public static void AfficherToutProduit(JTable listeEtatProduitsTable) {
        //
        ProduitService prodService = new ProduitService();
        List<Produit> listProd = prodService.afficherTousProduits();

        // Préparer le tableau avec la bonne taille
        int ligne = listProd.size();
        int colonne = 10;
        Object dataProd[][] = new Object[ligne][colonne];

        // Remplir le tableau
        int cpt = 0;
        for (Produit prodO : listProd) {
            dataProd[cpt][0] = cpt + 1;
            dataProd[cpt][1] = prodO; // Affichera prodO.toString()
            dataProd[cpt][2] = prodO.getIdEmballageProd(); // Affichera getIdEmballageProd().toString()
            dataProd[cpt][3] = prodO.getNomEmbPtProd();
            dataProd[cpt][4] = prodO.getNbrPcEmbPtProd();
            dataProd[cpt][5] = prodO.getQteStockProd();
            dataProd[cpt][6] = prodO.getSeuilMaxProd();
            dataProd[cpt][7] = prodO.getSeuilMinProd();
            dataProd[cpt][8] = prodO.getDateMajProd();
            dataProd[cpt][9] = prodO.getDescriptionProd();
            cpt++;
        }

        // Appliquer le modèle au tableau
        listeEtatProduitsTable.setModel(new javax.swing.table.DefaultTableModel(
                dataProd,
                new String[]{
                    "N°", "Nom", "EMBALLAGE", "Unité/ Enb", "Nbr. Pièce", "Qté Stock", "S. Max", "S.Min", "Date MAJ"
                }
        ));
    }
    //

    public static void genererUnFichierExcelPourTousProduit(JTable contratListTable, JLabel titreLabel) {
        //
        int colNbre = contratListTable.getModel().getColumnCount();
        int ligNbre = contratListTable.getRowCount();
        Object[][] data = new Object[ligNbre + 1][colNbre];
        //
        for (int i = 0; i < data[0].length; i++) {
            data[0][i] = contratListTable.getModel().getColumnName(i);
        }
        //
        for (int i = 0; i < contratListTable.getRowCount(); i++) {
            //
            for (int j = 0; j < contratListTable.getColumnCount(); j++) {
                data[i + 1][j] = contratListTable.getValueAt(i, j).toString();
            }
            //
        }
        String dateJour = DateTraitement.dateToStringDdMmYyyyHhMmSs(new Date());
        //
        String titre = "L_Etat_de_Produits";
        System.out.println(titre);
        ExcelManipulationService.genererUnFichierExcelAvecTab(data, titre);
    }

    //
    public static void AfficherProduitRuptureFiltre(JTable listeEtatProduitsTable, JLabel titreListeProLabel) {
        //
        ProduitService prodService = new ProduitService();

        List<Produit> expireBientot = prodService.produitRuptureFiltre();

        // Préparer le tableau
        int ligne = expireBientot.size();
        int colonne = 9;
        Object dataProd[][] = new Object[ligne][colonne];

        // Remplir le tableau
        int cpt = 0;
        for (Produit prodO : expireBientot) {
            dataProd[cpt][0] = cpt + 1;
            dataProd[cpt][1] = prodO;
            dataProd[cpt][2] = prodO.getIdEmballageProd();
            dataProd[cpt][3] = prodO.getNomEmbPtProd();
            dataProd[cpt][4] = prodO.getNbrPcEmbPtProd();
            dataProd[cpt][5] = prodO.getQteStockProd();
            dataProd[cpt][6] = prodO.getSeuilMaxProd();
            dataProd[cpt][7] = prodO.getSeuilMinProd();
            dataProd[cpt][8] = prodO.getDateMajProd();
            cpt++;
        }

        // Appliquer le modèle au tableau
        listeEtatProduitsTable.setModel(new javax.swing.table.DefaultTableModel(
                dataProd,
                new String[]{
                    "N°", "Nom", "EMBALLAGE", "Unité/ Enb", "Nbr. Pièce", "Qté Stock", "S. Max", "S.Min", "Date MAJ"
                }
        ));
        titreListeProLabel.setText("LISTE DES PRODUIT EN RUPTURE DE STOCK");
    }

    public static void AfficherProduitAtteintSeuilMinFiltre(JTable listeEtatProduitsTable, JLabel titreListeProLabel) {
        //
        ProduitService prodService = new ProduitService();

        List<Produit> expireBientot = prodService.produitAtteintSeuilMinFiltre();

        // Préparer le tableau
        int ligne = expireBientot.size();
        int colonne = 10;
        Object dataProd[][] = new Object[ligne][colonne];

        // Remplir le tableau
        int cpt = 0;
        for (Produit prodO : expireBientot) {
            dataProd[cpt][0] = cpt + 1;
            dataProd[cpt][1] = prodO;
            dataProd[cpt][2] = prodO.getIdEmballageProd();
            dataProd[cpt][3] = prodO.getNomEmbPtProd();
            dataProd[cpt][4] = prodO.getNbrPcEmbPtProd();
            dataProd[cpt][5] = prodO.getQteStockProd();
            dataProd[cpt][6] = prodO.getSeuilMaxProd();
            dataProd[cpt][7] = prodO.getSeuilMinProd();
            dataProd[cpt][8] = prodO.getDateMajProd();
            cpt++;
        }

        // Appliquer le modèle au tableau
        listeEtatProduitsTable.setModel(new javax.swing.table.DefaultTableModel(
                dataProd,
                new String[]{
                    "N°", "Nom", "EMBALLAGE", "Unité/ Enb", "Nbr. Pièce", "Qté Stock", "S. Max", "S.Min", "Date MAJ"
                }
        ));
        titreListeProLabel.setText("LISTE DES PRODUIT AYANT ATTEINT LE SEUIL CRITIQUE");
    }

    //
    public static void produitExpireFiltre(JTable listePeremptionProdTable, JLabel titreRechecheLotsLabel) {
        LigneEntreeService leService = new LigneEntreeService();
        List<LigneEntree> leList = leService.produitExpireFiltre();
        //
        int row = leList.size();
        int col = 7;
        Object[][] data = new Object[row][col];
        int cpt = 0;
        //
        for (LigneEntree leO : leList) {
            data[cpt][0] = cpt + 1;
            data[cpt][1] = leO.getIdProduitLgnEntree();
            data[cpt][2] = leO.getIdMouvementLgnEntree();
            data[cpt][3] = leO.getQteLgnEntreeMouv();
            data[cpt][4] = leO.getDateFabProdEntree();
            data[cpt][5] = leO.getDateExpProdEntree();
            data[cpt][6] = leO.getIdMouvementLgnEntree().getDateMouv();
            //
            cpt++;
        }
        //
        listePeremptionProdTable.setModel(new javax.swing.table.DefaultTableModel(
                data,
                new String[]{
                    "N°", "Produit", "Code Mouv", "Qte Rst", "Date Fab", "Date Exp", "Date Entree"
                }
        ) {
            boolean[] canEdit = new boolean[]{
                false, false, false, false, false, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        });
        titreRechecheLotsLabel.setText("LISTE DES LOTS  PRODUITS EXPIRES, [ " + leList.size() + "] LIGNES TROUVEES");
    }

    public static void produitExpireEtBientotFiltre(JTable listePeremptionProdTable) {
        LigneEntreeService leService = new LigneEntreeService();
        List<LigneEntree> leList = leService.produitExpireEtBientotFiltre();
        //
        int row = leList.size();
        int col = 7;
        Object[][] data = new Object[row][col];
        int cpt = 0;
        //
        for (LigneEntree leO : leList) {
            data[cpt][0] = cpt + 1;
            data[cpt][1] = leO.getIdProduitLgnEntree();
            data[cpt][2] = leO.getIdMouvementLgnEntree();
            data[cpt][3] = leO.getQteLgnEntreeMouv();
            data[cpt][4] = leO.getDateFabProdEntree();
            data[cpt][5] = leO.getDateExpProdEntree();
            data[cpt][6] = leO.getIdMouvementLgnEntree().getDateMouv();
            //
            cpt++;
        }
        //
        listePeremptionProdTable.setModel(new javax.swing.table.DefaultTableModel(
                data,
                new String[]{
                    "N°", "Produit", "Code Mouv", "Qte Rst", "Date Fab", "Date Exp", "Date Entree"
                }
        ) {
            boolean[] canEdit = new boolean[]{
                false, false, false, false, false, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        });
    }

    public static void produitExpireBientotFiltre(JTable listePeremptionProdTable, JLabel titreRechecheLotsLabel) {
        LigneEntreeService leService = new LigneEntreeService();
        List<LigneEntree> leList = leService.produitExpireBientotFiltre();
        //
        int row = leList.size();
        int col = 7;
        Object[][] data = new Object[row][col];
        int cpt = 0;
        //
        for (LigneEntree leO : leList) {
            data[cpt][0] = cpt + 1;
            data[cpt][1] = leO.getIdProduitLgnEntree();
            data[cpt][2] = leO.getIdMouvementLgnEntree();
            data[cpt][3] = leO.getQteLgnEntreeMouv();
            data[cpt][4] = leO.getDateFabProdEntree();
            data[cpt][5] = leO.getDateExpProdEntree();
            data[cpt][6] = leO.getIdMouvementLgnEntree().getDateMouv();
            //
            cpt++;
        }
        //
        listePeremptionProdTable.setModel(new javax.swing.table.DefaultTableModel(
                data,
                new String[]{
                    "N°", "Produit", "Code Mouv", "Qte Rst", "Date Fab", "Date Exp", "Date Entree"
                }
        ) {
            boolean[] canEdit = new boolean[]{
                false, false, false, false, false, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        });
        titreRechecheLotsLabel.setText("LISTE DES LOTS  PRODUITS QUI EXPIRENT DANS 1 à 30 JOURS, [ " + leList.size() + "] LIGNES TROUVEES");
    }

    //
    public static void chargerLesEntrees(JTable rapportMouvTable) {
        //
        MouvementService serviceProd = new MouvementService();
        //
        List<Mouvement> mouvList = serviceProd.trouverTousEntrees();
        //
        Object[][] dataList = new Object[mouvList.size()][6];
        //
        int i = 0;
        for (Mouvement mouvO : mouvList) {
            dataList[i][0] = (i + 1);
            dataList[i][1] = mouvO;
            dataList[i][2] = mouvO.getNbLigneEntree();
            dataList[i][3] = mouvO.getTypeMouv();
            dataList[i][4] = mouvO.getDateMouv();
            dataList[i][5] = mouvO.getEtatMouv();
            i++;
        }
        rapportMouvTable.setModel(new javax.swing.table.DefaultTableModel(
                dataList,
                new String[]{
                    "N°", "CODE", "Nbr Prod", "TYPE", "DATE", "ETAT"
                }
        ));
    }

    public static void chargerLesSortie(JTable rapportMouvTable) {
        //
        MouvementService serviceProd = new MouvementService();
        //
        List<Mouvement> mouvList = serviceProd.trouverTousSorties();
        //
        Object[][] dataList = new Object[mouvList.size()][6];
        //
        int i = 0;
        for (Mouvement mouvO : mouvList) {
            dataList[i][0] = (i + 1);
            dataList[i][1] = mouvO;
            dataList[i][2] = mouvO.getNbLigneEntree();
            dataList[i][3] = mouvO.getTypeMouv();
            dataList[i][4] = mouvO.getDateMouv();
            dataList[i][5] = mouvO.getEtatMouv();
            i++;
        }
        rapportMouvTable.setModel(new javax.swing.table.DefaultTableModel(
                dataList,
                new String[]{
                    "N°", "CODE", "Nbr Prod", "TYPE", "DATE", "ETAT"
                }
        ));
    }

    public static void chargerTousMouv(JTable rapportMouvTable) {
        //
        MouvementService serviceProd = new MouvementService();
        //
        List<Mouvement> mouvList = serviceProd.chargerListMouv();

        //
        Object[][] dataList = new Object[mouvList.size()][6];
        //
        int i = 0;
        for (Mouvement mouvO : mouvList) {
            dataList[i][0] = (i + 1);
            dataList[i][1] = mouvO;
            dataList[i][2] = mouvO.getNbLigneEntree();
            dataList[i][3] = mouvO.getTypeMouv();
            dataList[i][4] = mouvO.getDateMouv();
            dataList[i][5] = mouvO.getEtatMouv();
            i++;
        }
        rapportMouvTable.setModel(new javax.swing.table.DefaultTableModel(
                dataList,
                new String[]{
                    "N°", "CODE", "Nbr Prod", "TYPE", "DATE", "ETAT"
                }
        ));

    }
//

    public static void chargerTouParTypeMouv(JTable rapportMouvTable, JComboBox typeMouvement, JLabel resutatRechLabel) {

        MouvementService serviceProd = new MouvementService();
        List<Mouvement> mouvList = new ArrayList<>();

        String type = typeMouvement.getSelectedItem().toString();

        // Choix des données
        switch (type) {
            case "TOUS LES MOUVEMENT":
                mouvList = serviceProd.chargerListMouv();
                break;

            case "ENTREE":
                mouvList = serviceProd.trouverTousEntrees();
                break;

            case "SORTIE":
                mouvList = serviceProd.trouverTousSorties();
                break;
        }

        // Construction du tableau
        Object[][] dataList = new Object[mouvList.size()][6];

        int i = 0;
        for (Mouvement mouvO : mouvList) {
            dataList[i][0] = i + 1;
            dataList[i][1] = mouvO;
            dataList[i][2] = mouvO.getNbLigneEntree();
            dataList[i][3] = mouvO.getTypeMouv();
            dataList[i][4] = mouvO.getDateMouv();
            dataList[i][5] = mouvO.getEtatMouv();
            i++;
        }

        // Mise à jour du JTable
        rapportMouvTable.setModel(new javax.swing.table.DefaultTableModel(
                dataList,
                new String[]{
                    "N°", "CODE", "Nbr Prod", "TYPE", "DATE", "ETAT"
                }
        ));
        resutatRechLabel.setText("RESULTAT DE LA RECHERCHE SUR " + type);
    }
//

    public static void rechercherParMoisAnne(JTable rapportMouvTable, JComboBox typeCombo, JMonthChooser moisChooser, JYearChooser anneeChooser, JLabel resutatRechLabel) {

        MouvementService serviceMouv = new MouvementService();
        List<Mouvement> mouvList = new ArrayList<>();
        //
        String type = (String) typeCombo.getSelectedItem();
        int mois = moisChooser.getMonth() + 1; // JMonthChooser renvoie 0-11 donc +1
        int annee = anneeChooser.getYear();
        //

        //
        switch (type) {
            case "TOUS LES MOUVEMENT":
                mouvList = serviceMouv.trouverMouvementSansType(mois, annee);
                break;
            default:
                mouvList = serviceMouv.trouverMouvements(type, mois, annee);
        }
        //
        Object[][] dataList = new Object[mouvList.size()][6];

        int i = 0;
        for (Mouvement mouvO : mouvList) {
            dataList[i][0] = i + 1;
            dataList[i][1] = mouvO;
            dataList[i][2] = mouvO.getNbLigneEntree();
            dataList[i][3] = mouvO.getTypeMouv();
            dataList[i][4] = mouvO.getDateMouv();
            dataList[i][5] = mouvO.getEtatMouv();
            i++;
        }
        // Mise à jour du JTable
        rapportMouvTable.setModel(new javax.swing.table.DefaultTableModel(
                dataList,
                new String[]{
                    "N°", "CODE", "Nbr Prod", "TYPE", "DATE", "ETAT"
                }
        ));
        resutatRechLabel.setText("RESULTAT DE LA RECHERCHE SUR " + type + " DU MOIS " + mois + " DE L'ANNEE " + annee);
    }

    public static void rechercherParIntervalaDade(JTable rapportMouvTable, JComboBox typeCombo, JDateChooser debutChooser, JDateChooser finDateChooser, JLabel resutatRechLabel) {

        MouvementService serviceMouv = new MouvementService();
        List<Mouvement> mouvList = new ArrayList<>();
        //
        String type = (String) typeCombo.getSelectedItem();
        Date debut = debutChooser.getDate();// JMonthChooser renvoie 0-11 donc +1
        Date fin = finDateChooser.getDate();
        //

        //
        switch (type) {
            case "TOUS LES MOUVEMENT":
                mouvList = serviceMouv.trouverMouvementSansTypeBetweenSrv(debut, fin);
                break;
            default:
                mouvList = serviceMouv.trouverMouvementTypeBetweenSrv(type, debut, fin);
        }
        //
        Object[][] dataList = new Object[mouvList.size()][6];

        int i = 0;
        for (Mouvement mouvO : mouvList) {
            dataList[i][0] = i + 1;
            dataList[i][1] = mouvO;
            dataList[i][2] = mouvO.getNbLigneEntree();
            dataList[i][3] = mouvO.getTypeMouv();
            dataList[i][4] = mouvO.getDateMouv();
            dataList[i][5] = mouvO.getEtatMouv();
            i++;
        }
        // Mise à jour du JTable
        rapportMouvTable.setModel(new javax.swing.table.DefaultTableModel(
                dataList,
                new String[]{
                    "N°", "CODE", "Nbr Prod", "TYPE", "DATE", "ETAT"
                }
        ));
        resutatRechLabel.setText("RESULTAT DE LA RECHERCHE SUR " + type + ", DU " + DateTraitement.dateToStringDdMmYyyyAffichage(debut) + " AU " + DateTraitement.dateToStringDdMmYyyyAffichage(fin));

    }
}
