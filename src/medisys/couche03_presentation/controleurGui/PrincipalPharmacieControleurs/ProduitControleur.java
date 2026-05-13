/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche03_presentation.controleurGui.PrincipalPharmacieControleurs;

import java.awt.Image;
import java.io.File;
import java.util.Date;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JSpinner;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import medisys.couche01_dao.entite.EmballageProduit;
import medisys.couche01_dao.entite.Produit;
import medisys.couche01_dao.entite.Rayon;
import medisys.couche02_service.autreService.DateTraitement;
import medisys.couche02_service.autreService.ExcelManipulationService;
import medisys.couche02_service.entitesServices.EmballageServise;
import medisys.couche02_service.entitesServices.ProduitService;
import medisys.couche02_service.entitesServices.RayonService;

/**
 *
 * @author HP ELITEBOOK
 */
public class ProduitControleur {

    public static void AfficherToutProduit(JTable listeEtatProduitsTable) {
        //
        ProduitService prodService = new ProduitService();
        //
        List<Produit> listProd = prodService.afficherTousProduits();
        //
        int ligne = listProd.size();
        int colonne = 10;
        Object dataProd[][] = new Object[ligne][colonne];
        //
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
            dataProd[cpt][9] = prodO.getDescriptionProd();
            cpt++;
        }
        //
        listeEtatProduitsTable.setModel(new javax.swing.table.DefaultTableModel(
                dataProd,
                new String[]{
                    "N°", "Nom", "EMBALLAGE", "Unité/ Enb", "Nbr. Pièce", "Qté Stock", "S. Max", "S.Min", "Date MAJ", "Déscription"
                }
        ));

    }

    public static void AfficherProduit(JTable listeProdTable) {
        //
        ProduitService prodService = new ProduitService();
        //
        List<Produit> listProd = prodService.afficherTousProduits();
        //
        int ligne = listProd.size();
        int colonne = 8;
        Object dataProd[][] = new Object[ligne][colonne];
        //
        int cpt = 0;

        for (Produit prodO : listProd) {
            dataProd[cpt][0] = cpt + 1;
            dataProd[cpt][1] = prodO;
            dataProd[cpt][2] = prodO.getIdEmballageProd();
            dataProd[cpt][3] = prodO.getNomEmbPtProd();
            dataProd[cpt][4] = prodO.getQteStockProd();
            dataProd[cpt][5] = prodO.getSeuilMaxProd();
            dataProd[cpt][6] = prodO.getSeuilMinProd();
            dataProd[cpt][7] = prodO.getIdRayonProd();

            cpt++;
        }
        //
        listeProdTable.setModel(new javax.swing.table.DefaultTableModel(
                dataProd,
                new String[]{
                    "N°", "NOM PRODUIT", "EMBALLAGE", "UNITE EMBALLAGE", "Qte STOCK", "SEUIL MAX", "SEIL MIN", "RAYON"
                }
        ) {
            boolean[] canEdit = new boolean[]{
                false, true, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        });

    }

    //
    public static void rechercheProduit(JTable listeProduitTable, JTextField rechercheTextField) {

        DefaultTableModel model = (DefaultTableModel) listeProduitTable.getModel();
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);

        listeProduitTable.setRowSorter(sorter);

        String texte = rechercheTextField.getText();

        if (texte.trim().length() == 0) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + texte));
        }
    }

    //
    public static void chargerEmballageProd(JComboBox<EmballageProduit> emballageProdComboBox) {
        //
        EmballageServise emblService = new EmballageServise();
        List<EmballageProduit> listEmbl = emblService.listeEmballage();
        //
        for (EmballageProduit emblO : listEmbl) {
            emballageProdComboBox.addItem(emblO);
        }
    }

    //
    public static void chargerRayonProd(JComboBox<Rayon> rayonProdComboBox) {

        //
        RayonService rayonService = new RayonService();
        List<Rayon> listRyn = rayonService.touverTous();
        //
        for (Rayon emblO : listRyn) {
            rayonProdComboBox.addItem(emblO);
        }
    }

    public static void insererUnProduitPrep(JTextField nomProTextField, JTextArea descriptionTextArea, JComboBox<EmballageProduit> idEmComboBox, JComboBox<Rayon> idRynComboBox, JComboBox nomUniteComboBox,
            JSpinner seuilMaxSpinner, JSpinner seuilMinSpinner, JSpinner nombrPcSpinner, JLabel urlLabel) {
        Produit prodO = new Produit();
        ProduitService prodOService = new ProduitService();
        //
        long idProd = new Date().getTime();
        //
        int seuilMax = Integer.parseInt("" + seuilMaxSpinner.getValue());
        int seuilMin = Integer.parseInt("" + seuilMinSpinner.getValue());
        int nbrPc = Integer.parseInt("" + nombrPcSpinner.getValue());
        String nomProd = nomProTextField.getText();
        String description = descriptionTextArea.getText();
        String nomUnite = nomUniteComboBox.getSelectedItem().toString();
        String urlImage = urlLabel.getText();
        //
        Date dateMaj = new Date();
        String etatProd = "Actif";
        int quantiteStockProd = 0;
        //
        EmballageProduit emb = (EmballageProduit) idEmComboBox.getSelectedItem();
        Rayon ryn = (Rayon) idRynComboBox.getSelectedItem();
        //
        prodO.setIdProd(idProd);
        prodO.setNomProd(nomProd);
        prodO.setQteStockProd(quantiteStockProd);
        prodO.setDateMajProd(dateMaj);
        prodO.setSeuilMaxProd(seuilMax);
        prodO.setSeuilMinProd(seuilMin);
        prodO.setNomEmbPtProd(nomUnite);
        prodO.setNbrPcEmbPtProd(nbrPc);
        prodO.setDescriptionProd(description);
        prodO.setEtatProd(etatProd);
        prodO.setIdEmballageProd(emb);
        prodO.setIdRayonProd(ryn);

        prodOService.enregistrerProduit(prodO, urlImage);
    }

    //
    public static void chargermentImage(JLabel imageLabel, JLabel urlLabel) {
        try {
            JFileChooser chooser = new JFileChooser();

            javax.swing.filechooser.FileFilter filtreImg = new javax.swing.filechooser.FileFilter() {
                @Override
                public boolean accept(File f) {
                    return f.isDirectory() || f.getName().toLowerCase().endsWith(".jpg")
                            || f.getName().toLowerCase().endsWith(".png");
                }

                @Override
                public String getDescription() {
                    return "Images (*.jpg, *.png)";
                }
            };

            chooser.addChoosableFileFilter(filtreImg);
            chooser.setFileFilter(filtreImg);
            // On stocke aussi le résultat (Approuver ou Annuler)
            int resultat = chooser.showOpenDialog(null);

            // On vérifie si l'utilisateur a bien choisi un fichier
            if (resultat == JFileChooser.APPROVE_OPTION) {
                File fichierSelectionne = chooser.getSelectedFile();
                String path = fichierSelectionne.getAbsolutePath();

                // Mise à jour de l'URL
                urlLabel.setText(path);

                // Préparation du chemin pour Windows/Linux (optionnel mais propre)
                String picAdresse = path.replace("\\", "/");

                // Chargement et redimensionnement de l'image
                // Note : getWidth() et getHeight() doivent être > 0
                Image img1 = new ImageIcon(picAdresse).getImage()
                        .getScaledInstance(imageLabel.getWidth(), imageLabel.getHeight(), 0);

                imageLabel.setIcon(new ImageIcon(img1));
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur : " + e.getMessage());
        }
    }

    public static void suppressionProduit(JTable listeProdTable, JTabbedPane tabbedPane) {

        int row = listeProdTable.getSelectedRow();

        Produit prodO = (Produit) listeProdTable.getValueAt(row, 1);
        //

        long idProd = prodO.getIdProd();
        String etatProd = "Non-actif";

        ProduitService serviseProd = new ProduitService();
        //
        Produit prodOO = serviseProd.surpprimerProduitMod(idProd, etatProd);

        if (prodOO != null) {
            JOptionPane.showMessageDialog(null, "La suppression reussie");
        } else {
            JOptionPane.showMessageDialog(null, "Echec");
        }
        tabbedPane.setSelectedIndex(0);
    }

    //
    public static void modificationProd(JLabel idProdLabel, JTextField nomProTextField,
            JComboBox<EmballageProduit> emballageComboBox, JComboBox<Rayon> rayonComboBox, JSpinner seuilMaxSpinner, JSpinner seuilMinSpinner,
            JSpinner nombrePcSpinner, JComboBox nomPtuniteComboBox, JComboBox etatProdComboBox, JTextArea descriptionProdTextArea
    ) {
// SERVICE
        ProduitService serviceProd = new ProduitService();
        Produit prodO = new Produit();
        //
        long idProd = Long.parseLong(idProdLabel.getText());
        String nomProd = nomProTextField.getText();
        String nomEmbPtProd = nomPtuniteComboBox.getSelectedItem().toString();
        int nbrPcEmbPtProd = Integer.parseInt("" + nombrePcSpinner.getValue().toString());
        int seuilMaxProd = Integer.parseInt("" + seuilMaxSpinner.getValue());
        int seuilMinProd = Integer.parseInt("" + seuilMinSpinner.getValue());
        Date dateMajProd = new Date();
        EmballageProduit idEmballageProd = (EmballageProduit) emballageComboBox.getSelectedItem();
        Rayon idRayonProd = (Rayon) rayonComboBox.getSelectedItem();
        String etatProd = etatProdComboBox.getSelectedItem().toString();
        String descriptionProd = descriptionProdTextArea.getText();
        //
        prodO.setIdProd(idProd);
        prodO.setNomProd(nomProd);
        prodO.setDateMajProd(dateMajProd);
        prodO.setSeuilMaxProd(seuilMaxProd);
        prodO.setSeuilMinProd(seuilMinProd);
        prodO.setNomEmbPtProd(nomEmbPtProd);
        prodO.setNbrPcEmbPtProd(nbrPcEmbPtProd);
        prodO.setDescriptionProd(descriptionProd);
        prodO.setEtatProd(etatProd);
        prodO.setIdEmballageProd(idEmballageProd);
        prodO.setIdRayonProd(idRayonProd);
        //
        Produit prodOO = serviceProd.modifierProduit(idProd, nomProd, nomEmbPtProd, nbrPcEmbPtProd, seuilMaxProd, seuilMinProd, dateMajProd, etatProd, descriptionProd, idEmballageProd, idRayonProd);
        if (prodOO != null) {
            JOptionPane.showMessageDialog(null, "La modification reussie !");
        } else {
            JOptionPane.showMessageDialog(null, "echecc !");
        }

    }

    //
    public static void tableProduitClicked(JTable listeProduitTable, JLabel imageLabel, JLabel idProdLabel, JTextField nomProTextField,
            JComboBox<EmballageProduit> emballageComboBox, JComboBox<Rayon> rayonComboBox, JSpinner seuilMaxSpinner, JSpinner seuilMinSpinner,
            JSpinner nombrePcSpinner, JComboBox nomPtuniteComboBox, JComboBox etatProdComboBox, JTextArea descriptionProdTextArea, JTabbedPane tabbedPane
    ) {

        int row = listeProduitTable.getSelectedRow();
        if (row == -1) {
            return;
        }

        Produit prodO = (Produit) listeProduitTable.getValueAt(row, 1);
        if (prodO == null) {
            return;
        }

        Object cleO = prodO.getIdProd();

        // SERVICE
        ProduitService serviceProd = new ProduitService();

        idProdLabel.setText("" + prodO.getIdProd());
        nomProTextField.setText(prodO.getNomProd());
        emballageComboBox.setSelectedItem(prodO.getIdEmballageProd().toString());
        rayonComboBox.setSelectedItem(prodO.getIdRayonProd().toString());
        seuilMaxSpinner.setValue(prodO.getSeuilMaxProd());
        seuilMinSpinner.setValue(prodO.getSeuilMinProd());
        nombrePcSpinner.setValue(prodO.getNbrPcEmbPtProd());
        nomPtuniteComboBox.setSelectedItem(prodO.getNomEmbPtProd());
        etatProdComboBox.setSelectedItem(prodO.getEtatProd());
        descriptionProdTextArea.setText(prodO.getDescriptionProd());

        ImageIcon icon = serviceProd.chargerImagePourLabel(cleO, imageLabel);

        if (icon != null) {
            imageLabel.setIcon(icon);
        }

        tabbedPane.setSelectedIndex(1);

        tabbedPane.setSelectedIndex(1);

    }

    //
    public static void modifierUnProduitPrep(JLabel idProdExistant, JTextField nomProTextField, JTextArea descriptionTextArea, JComboBox<EmballageProduit> idEmComboBox, JComboBox<Rayon> idRynComboBox, JComboBox nomUniteComboBox,
            JComboBox etatProdComboBox, JSpinner seuilMaxSpinner, JSpinner seuilMinSpinner, JSpinner nombrPcSpinner, JLabel urlLabel) {

        Produit prodO = new Produit();
        ProduitService prodOService = new ProduitService();

        // 1. On récupère l'ID existant passé en paramètre (au lieu d'en créer un nouveau)
        long idProd = Long.parseLong(idProdExistant.getText());

        // 2. Récupération des valeurs des composants UI
        int seuilMax = Integer.parseInt("" + seuilMaxSpinner.getValue());
        int seuilMin = Integer.parseInt("" + seuilMinSpinner.getValue());
        int nbrPc = Integer.parseInt("" + nombrPcSpinner.getValue());
        String nomProd = nomProTextField.getText();
        String description = descriptionTextArea.getText();
        String nomUnite = nomUniteComboBox.getSelectedItem().toString();
        String urlImage = urlLabel.getText();

        // 3. Données de mise à jour
        Date dateMaj = new Date();
        String etatProd = etatProdComboBox.getSelectedItem().toString();

        // Note : On ne remet généralement pas la quantité à 0 lors d'un update 
        // pour ne pas écraser le stock actuel.
        // 4. Récupération des objets liés
        EmballageProduit emb = (EmballageProduit) idEmComboBox.getSelectedItem();
        Rayon ryn = (Rayon) idRynComboBox.getSelectedItem();

        // 5. Remplissage de l'objet Produit
        prodO.setIdProd(idProd);
        prodO.setNomProd(nomProd);
        // prodO.setQteStockProd(...); // À ne modifier que si nécessaire
        prodO.setDateMajProd(dateMaj);
        prodO.setSeuilMaxProd(seuilMax);
        prodO.setSeuilMinProd(seuilMin);
        prodO.setNomEmbPtProd(nomUnite);
        prodO.setNbrPcEmbPtProd(nbrPc);
        prodO.setDescriptionProd(description);
        prodO.setEtatProd(etatProd);
        prodO.setIdEmballageProd(emb);
        prodO.setIdRayonProd(ryn);

        // 6. Appel de la méthode de mise à jour dans le service
        prodOService.modifierProduit(prodO, urlImage);
    }

    //
    //
    public static void AfficherProduit(JTable listeProdTable, int page) {

        int taillePage = 23;

        ProduitService prodService = new ProduitService();
        List<Produit> listProd = prodService.afficherProduitsParPage(page, taillePage);

        int ligne = listProd.size();
        int colonne = 8;

        Object dataProd[][] = new Object[ligne][colonne];

        int cpt = 0;

        for (Produit prodO : listProd) {

            dataProd[cpt][0] = ((page - 1) * taillePage) + cpt + 1;
            dataProd[cpt][1] = prodO;
            dataProd[cpt][2] = prodO.getIdEmballageProd();
            dataProd[cpt][3] = prodO.getNomEmbPtProd();
            dataProd[cpt][4] = prodO.getQteStockProd();
            dataProd[cpt][5] = prodO.getSeuilMaxProd();
            dataProd[cpt][6] = prodO.getSeuilMinProd();
            dataProd[cpt][7] = prodO.getIdRayonProd().getCodeRyn();

            cpt++;
        }

        listeProdTable.setModel(new DefaultTableModel(
                dataProd,
                new String[]{
                    "N°", "NOM PRODUIT", "EMBALLAGE", "UNITE EMBALLAGE", "Qte STOCK", "SEUIL MAX", "SEIL MIN", "RAYON"
                }
        ));
    }

    //
    public static void afficherProduitParPagination(JTable listeProdTable, JLabel PageLabel, JButton PrecedentButton, JButton SuivantButton, int page) {
        //
        int taillePage = 23;
        ProduitService prodService = new ProduitService();

        // 1. Calcul total produits et pages
        int totalProduits = prodService.compterProduitsActifs();
        int totalPages = (int) Math.ceil((double) totalProduits / taillePage);
        if (totalPages == 0) {
            totalPages = 1;
        }

        // 2. Sécurisation page demandée
        if (page < 1) {
            page = 1;
        }
        if (page > totalPages) {
            page = totalPages;
        }

        // 3. Gestion de l'activation des boutons (La logique demandée)
        // Désactiver 'Précédent' si on est sur la première page
        PrecedentButton.setEnabled(page > 1);

        // Désactiver 'Suivant' si on est sur la dernière page
        SuivantButton.setEnabled(page < totalPages);

        // 4. Charger données
        List<Produit> listProd = prodService.afficherProduitsParPage(page, taillePage);
        int ligne = listProd.size();
        Object dataProd[][] = new Object[ligne][8];

        int cpt = 0;
        for (Produit prodO : listProd) {
            dataProd[cpt][0] = ((page - 1) * taillePage) + cpt + 1;
            dataProd[cpt][1] = prodO;
            dataProd[cpt][2] = prodO.getIdEmballageProd();
            dataProd[cpt][3] = prodO.getNomEmbPtProd();
            dataProd[cpt][4] = prodO.getQteStockProd();
            dataProd[cpt][5] = prodO.getSeuilMaxProd();
            dataProd[cpt][6] = prodO.getSeuilMinProd();
            dataProd[cpt][7] = prodO.getIdRayonProd().getCodeRyn();
            cpt++;
        }

        listeProdTable.setModel(new DefaultTableModel(
                dataProd,
                new String[]{"N°", "NOM PRODUIT", "EMBALLAGE", "UNITE EMBALLAGE", "Qte STOCK", "SEUIL MAX", "SEUIL MIN", "RAYON"}
        ));

        PageLabel.setText("Page " + page + " / " + totalPages);
    }

    //
    //
    public static void rechercheProduit2(JTable table, JTextField txtRecherche) {

        DefaultTableModel model = (DefaultTableModel) table.getModel();

        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);

        table.setRowSorter(sorter);

        String texte = txtRecherche.getText().trim();

        if (texte.isEmpty()) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + texte));
        }
    }

    //
    public static void genererUnFichierExcelPourTousContratsTrouves(JTable contratListTable, JLabel titreLabel) {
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
        String titre = "ListeContratRecherche";
        System.out.println(titre);
        ExcelManipulationService.genererUnFichierExcelAvecTab(data, titre);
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

    public static void rechercheProduitParNomPagination(JTable listeProdTable, JLabel PageLabel,
            JButton PrecedentButton, JButton SuivantButton, int page, JTextField rechercheProdTextField, JLabel titreListeProdLabel) {
        //
        int taillePage = 23;
        ProduitService prodService = new ProduitService();
        String nomProd = rechercheProdTextField.getText();
        // 1. Calcul total produits et pages
        int totalProduits = prodService.compterProduitsActifs();
        int totalPages = (int) Math.ceil((double) totalProduits / taillePage);
        if (totalPages == 0) {
            totalPages = 1;
        }

        // 2. Sécurisation page demandée
        if (page < 1) {
            page = 1;
        }
        if (page > totalPages) {
            page = totalPages;
        }

        // 3. Gestion de l'activation des boutons (La logique demandée)
        // Désactiver 'Précédent' si on est sur la première page
        PrecedentButton.setEnabled(page > 1);

        // Désactiver 'Suivant' si on est sur la dernière page
        SuivantButton.setEnabled(page < totalPages);

        // 4. Charger données
        List<Produit> listProd = prodService.rechercheProduitsParNomPagination(page, taillePage, nomProd);
        int ligne = listProd.size();
        Object dataProd[][] = new Object[ligne][8];

        int cpt = 0;
        for (Produit prodO : listProd) {
            dataProd[cpt][0] = ((page - 1) * taillePage) + cpt + 1;
            dataProd[cpt][1] = prodO;
            dataProd[cpt][2] = prodO.getIdEmballageProd();
            dataProd[cpt][3] = prodO.getNomEmbPtProd();
            dataProd[cpt][4] = prodO.getQteStockProd();
            dataProd[cpt][5] = prodO.getSeuilMaxProd();
            dataProd[cpt][6] = prodO.getSeuilMinProd();
            dataProd[cpt][7] = prodO.getIdRayonProd().getCodeRyn();
            cpt++;
        }

        listeProdTable.setModel(new DefaultTableModel(
                dataProd,
                new String[]{"N°", "NOM PRODUIT", "EMBALLAGE", "UNITE EMBALLAGE", "Qte STOCK", "SEUIL MAX", "SEUIL MIN", "RAYON"}
        ));

        PageLabel.setText("Page " + page + " / " + totalPages);
        if (nomProd.isEmpty()) {
            titreListeProdLabel.setText("LISTE DES PRODUITS");
        } else {
            titreListeProdLabel.setText("RESULTAT DE LA RECHECHE AVEC : " + nomProd + " , " + listProd.size() + " LIGNES TROUVEES");
        }
    }
}
