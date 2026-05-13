/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche03_presentation.controleurGui.PrincipalPharmacieControleurs;

import com.toedter.calendar.JDateChooser;
import java.awt.Image;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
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
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import medisys.couche01_dao.entite.LigneEntree;
import medisys.couche01_dao.entite.Mouvement;
import medisys.couche01_dao.entite.PieceJointe;
import medisys.couche01_dao.entite.Produit;
import medisys.couche01_dao.entiteSys.SysUtilisateur;
import medisys.couche02_service.autreService.DateTraitement;
import medisys.couche02_service.autreService.GenerateurCode;
import medisys.couche02_service.autreService.RedimentionnerColonne;
import medisys.couche02_service.entitesServices.LigneEntreeService;
import medisys.couche02_service.entitesServices.MouvementService;
import medisys.couche02_service.entitesServices.PieceJointeService;
import medisys.couche02_service.entitesServices.ProduitService;
import medisys.couche02_service.sysService.SysJournalOperationService;

/**
 *
 * @author HP ELITEBOOK
 */
public class EntreeControleur {

    public static void chargerProduit(JComboBox<Produit> prodComboBox) {
        //
        ProduitService serviceProd = new ProduitService();
        //
        List<Produit> prodList = serviceProd.afficherTousProduits();
        //
        for (Produit prodO : prodList) {
            prodComboBox.addItem(prodO);
        }
    }

    public static void selectedProduit(JComboBox<Produit> prodComboBox, JLabel emballageProd, JLabel quantiteStockLabel) {
        Produit selectedPro = (Produit) prodComboBox.getSelectedItem();
        //
        emballageProd.setText(selectedPro.getIdEmballageProd().getNomEmb());
        quantiteStockLabel.setText("" + selectedPro.getQteStockProd());
    }

    public static Mouvement ajouterDansPanier(JTable panierProdTable, JComboBox<Produit> prodComboBox, JSpinner quantiteStockSpinner, JLabel quantiteStockLabel, JDateChooser dateFabricationDateChooser,
            JDateChooser dateExpirationDateChooser, JLabel emballageLabel, Mouvement mouvement) {
        //
        int quantiteEntree = Integer.parseInt("" + quantiteStockSpinner.getValue());
        int quntiteStock = Integer.parseInt("" + quantiteStockLabel.getText());

        //On crée le mouvement
        if (mouvement == null) {
            long idMouv = new Date().getTime();
            mouvement = new Mouvement();
            mouvement.setIdMouv(idMouv);
            mouvement.setTypeMouv(null);
            mouvement.setDateMouv(new Date());
            mouvement.setMotifMouv(null);
            mouvement.setEtatMouv(null);
            mouvement.setIntiateurMouv(null);
            mouvement.setAutreInfoMouv(null);
        }
        // On crée le produit
        Produit prodO = new Produit();
        //
        //
        List<LigneEntree> ligneEntreeList = mouvement.getLigneEntreeList();
        //
        if (ligneEntreeList == null) {
            ligneEntreeList = new ArrayList<>();
        }
        //
        LigneEntree le = new LigneEntree();
        //
        if (quantiteEntree <= 0) {
            JOptionPane.showMessageDialog(null, "Quantité saisie est negative ! ");
        } else if (dateFabricationDateChooser.getDate() == null || dateExpirationDateChooser.getDate() == null) {
            //
            JOptionPane.showMessageDialog(null, "Les dates sont vodes !");
            //
        } else if (dateFabricationDateChooser.getDate().after(dateExpirationDateChooser.getDate())) {
            //
            JOptionPane.showMessageDialog(null, "Verifiez les dates !");
            //
        } else {

            le.setIdMouvementLgnEntree(mouvement);
            long idlgnEtr = new Date().getTime() + 1;
            le.setIdLgnEntree(idlgnEtr);
            le.setQteLgnEntree(quantiteEntree);
            le.setQteLgnEntreeMouv(quantiteEntree);
            le.setDateExpProdEntree(dateExpirationDateChooser.getDate());
            le.setDateFabProdEntree(dateFabricationDateChooser.getDate());
            le.setIdProduitLgnEntree((Produit) prodComboBox.getSelectedItem());
            //
            ligneEntreeList.add(le);
            mouvement.setLigneEntreeList(ligneEntreeList);
            //
            List<LigneEntree> listLigneEntrees = mouvement.getLigneEntreeList();
            //
            int nLigne = listLigneEntrees.size();
            int nColonne = 8;

            Object dataListing[][] = new Object[nLigne][nColonne];
            //
            int i = 0;
            for (LigneEntree leO : listLigneEntrees) {
                dataListing[i][0] = (i + 1);
                dataListing[i][1] = leO.getIdProduitLgnEntree().getNomProd();
                dataListing[i][2] = leO.getIdProduitLgnEntree().getIdEmballageProd().getNomEmb();
                dataListing[i][3] = leO;
                dataListing[i][4] = leO.getQteLgnEntreeMouv();
                dataListing[i][5] = DateTraitement.dateToStringDdMmYyyy(leO.getDateFabProdEntree());
                dataListing[i][6] = DateTraitement.dateToStringDdMmYyyy(leO.getDateExpProdEntree());
                dataListing[i][7] = false;

                i++;
            }
            //
            panierProdTable.setModel(new javax.swing.table.DefaultTableModel(
                    dataListing,
                    new String[]{
                        "N°", "NOM PRODUIT", "EMBALLAGE", "Qte", "Qte Mouv", "DATE FAB", "DATE EXP", "ACTION"
                    }
            ) {
                Class[] types = new Class[]{
                    java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Boolean.class
                };
                boolean[] canEdit = new boolean[]{
                    false, false, false, true, false, false, false, true
                };

                public Class getColumnClass(int columnIndex) {
                    return types[columnIndex];
                }

                public boolean isCellEditable(int rowIndex, int columnIndex) {
                    return canEdit[columnIndex];
                }
            });
        }

        return mouvement;
    }

    //
    public static Mouvement enregistrerPanierEntree(JTable panierProdTable, Mouvement mouvement, JTextField autreInfoTextField, JLabel codeMouvementLabel, SysUtilisateur su) {

        if (panierProdTable.getRowCount() == 0) {
            JOptionPane.showMessageDialog(null, "La table est vide. Aucun produit à valider.");
            return mouvement;
        }
//
        if (!codeMouvementLabel.getText().equals("---")) {

            int rep = JOptionPane.showConfirmDialog(null, "JUSTE LA VISUALISATION EST AUTORISEE!\n\n"
                    + "Voulez-vous ajouter d'autres lignes sur cette ENTREE ?", "Attention ", JOptionPane.YES_NO_OPTION);
            //
            if (rep == JOptionPane.YES_OPTION) {
                codeMouvementLabel.setText("---");
                mouvement.getLigneEntreeList().clear();
            }

        } else {
            if (mouvement == null || mouvement.getLigneEntreeList() == null || mouvement.getLigneEntreeList().isEmpty()) {
                JOptionPane.showMessageDialog(null, "Erreur : La liste de mouvements est nulle. Opération annulée.");
                //
                return mouvement;
            }

            try {
                MouvementService mouvService = new MouvementService();
                LigneEntreeService leService = new LigneEntreeService();
                ProduitService prodService = new ProduitService();
                SysJournalOperationService sjos = new SysJournalOperationService();
                String opertion = "enregistrer Panier Entree";
                //
                String codeUnique = GenerateurCode.genererCodeMouvement();
                //
                mouvService.insertionMouvement(mouvement.getIdMouv(), "ENTREE", "ENT-" + codeUnique, mouvement.getDateMouv(), "Ordonnance validée", "Validé", "PHARMACIEN", autreInfoTextField.getText(), 17);

                //  
                leService.insertionPlusieurs(mouvement.getLigneEntreeList());

                //  Mettre à jour la quantité de chaque produit (modifierEntree)
                for (LigneEntree ligne : mouvement.getLigneEntreeList()) {
                    long idProd = ligne.getIdProduitLgnEntree().getIdProd();
                    int qteAjout = ligne.getQteLgnEntree();
                    // 
                    prodService.modificationEntree(idProd, qteAjout, new Date());
                }

                JOptionPane.showMessageDialog(null, "L' OPERATION REUSSIE AVEC SUCCES!\nCode du Mouvement : " + mouvement.getIdMouv() + "\nNombre de Produit : " + mouvement.getLigneEntreeList().size());
                sjos.journalisationOperation(opertion, su);
                // 
                return null;

            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Erreur lors de l'enregistrement : " + e.getMessage());
                return mouvement;
            }

        }
        // 
        return mouvement;
    }
    //

    public static Mouvement supprimerDansOrdonnance(JTable panierTable, Mouvement mouvement) {
        List<Integer> listIndexSuppr = new ArrayList<>();
        //
        int nlt = panierTable.getRowCount();
        //
        //
        for (int i = 0; i < nlt; i++) {
            if (((boolean) panierTable.getValueAt(i, 7)) == true) {
                listIndexSuppr.add(i);
            }
        }
        //
        if (listIndexSuppr.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Aucune ligne selectonnée!!");
        } else {
            int rep = JOptionPane.showConfirmDialog(null, "Voulez-vous supprimer cette(ces) " + listIndexSuppr.size() + " ligne(s)", "Attention ", JOptionPane.YES_NO_OPTION);
            //
            if (rep == JOptionPane.YES_OPTION) {
                List<LigneEntree> ligneEntreeList = mouvement.getLigneEntreeList();
                //
                HashMap<Integer, LigneEntree> hmListLe = new HashMap<>();
                //
                int icpt = 0;
                for (LigneEntree lCh : ligneEntreeList) {
                    hmListLe.put(icpt, lCh);
                    icpt++;
                }
                //
                for (int idx : listIndexSuppr) {
                    hmListLe.remove(idx);
                }
                //
                //
                ligneEntreeList = new ArrayList<>();
                if (!hmListLe.isEmpty()) {
                    for (LigneEntree lc : hmListLe.values()) {
                        ligneEntreeList.add(lc);
                    }
                }
                mouvement.setLigneEntreeList(ligneEntreeList);
                //
                List<LigneEntree> listLigneEntrees = mouvement.getLigneEntreeList();
                //
                int nLigne = listLigneEntrees.size();
                int nColonne = 8;

                Object dataListing[][] = new Object[nLigne][nColonne];
                //
                int i = 0;
                for (LigneEntree leList : listLigneEntrees) {
                    dataListing[i][0] = (i + 1);
                    dataListing[i][1] = leList.getIdProduitLgnEntree().getNomProd();
                    dataListing[i][2] = leList.getIdProduitLgnEntree().getIdEmballageProd().getNomEmb();
                    dataListing[i][3] = leList;
                    dataListing[i][4] = leList.getQteLgnEntreeMouv();
                    dataListing[i][5] = DateTraitement.dateToStringDdMmYyyy(leList.getDateFabProdEntree());
                    dataListing[i][6] = DateTraitement.dateToStringDdMmYyyy(leList.getDateExpProdEntree());
                    dataListing[i][7] = false;

                    i++;
                }
                //
                panierTable.setModel(new javax.swing.table.DefaultTableModel(
                        dataListing,
                        new String[]{
                            "N°", "NOM", "EMBALLAGE ", "Qté", "Qte MOUV", "DATE FAB", "DATE D'EXP", "ACTION"
                        }
                ) {
                    Class[] types = new Class[]{
                        java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Boolean.class
                    };
                    boolean[] canEdit = new boolean[]{
                        false, false, false, false, false, false, false, true
                    };

                    public Class getColumnClass(int columnIndex) {
                        return types[columnIndex];
                    }

                    public boolean isCellEditable(int rowIndex, int columnIndex) {
                        return canEdit[columnIndex];
                    }
                });
            }
        }
        RedimentionnerColonne.redimensionnerTable(panierTable);
        return mouvement;
    }
    //

    public static Mouvement viderPanierTable(JTable panierTable, Mouvement mouvement, JLabel codeMouvLabel, JButton validerPanierButton, JLabel titreLabel) {

        // 1️⃣ Vider la liste source
        if (mouvement != null && mouvement.getLigneEntreeList() != null) {
            mouvement.getLigneEntreeList().clear();
        }
        codeMouvLabel.setText("---");
        if (codeMouvLabel.getText().equals("---")) {
            validerPanierButton.setEnabled(true);
        } else {
            validerPanierButton.setEnabled(false);
        }
        titreLabel.setText("PANIER");
        //
        if (panierTable.getModel() instanceof DefaultTableModel) {
            DefaultTableModel model = (DefaultTableModel) panierTable.getModel();
            model.setRowCount(0);
        }
        return null;
    }

    //
    public static void panierProdClicked(JTable panierTable, JLabel idLigneEntreeLabel, JLabel emballageProdLabel, JDateChooser dateFabDateChooser, JDateChooser dateExpDateChooser,
            JComboBox<Produit> prodComboBox, JSpinner quantiteSpinner) {
        //
        int ligne = panierTable.getSelectedRow();
        //
        if (ligne < 0) {
            JOptionPane.showMessageDialog(null, "La table est vide !");
        }
        //
        try {
            LigneEntree le = (LigneEntree) panierTable.getValueAt(ligne, 3);
            if (le != null) {
                idLigneEntreeLabel.setText(String.valueOf(le.getIdLgnEntree()));
                emballageProdLabel.setText("" + le.getIdProduitLgnEntree().getIdEmballageProd());
                dateExpDateChooser.setDate(le.getDateExpProdEntree());
                dateFabDateChooser.setDate(le.getDateFabProdEntree());
                prodComboBox.setSelectedItem(le.getIdProduitLgnEntree());
                quantiteSpinner.setValue(le.getQteLgnEntree());
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, " Erreur lors de la récupérationde la ligne :\n" + e.getMessage());
        }

    }

    //
    public static Mouvement chargerDetailMouvementDepuisTable(JTabbedPane tabbedPane, JTable tableMouvements, JTable panierProdTable, JLabel codeMouvLabel, JButton validerPanierButton, JLabel titreLabel) {

        //  Vérifier la sélection
        int row = tableMouvements.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(null, "Veuillez sélectionner un mouvement.");
            return null;
        }

        // Initialiser l'objet qui sera retourné une seule fois
        Mouvement mouvO = null;

        try {
            // Récupération de l'objet mouvement depuis la table source
            Mouvement MouvSelect = (Mouvement) tableMouvements.getValueAt(row, 1);

            MouvementService mouvService = new MouvementService();
            LigneEntreeService leService = new LigneEntreeService();

            // Chargement des données (Appels Services/DAO)
            mouvO = mouvService.trouverUn(MouvSelect.getIdMouv());

            if (mouvO != null) {
                List<LigneEntree> listLigneEntrees = leService.trouverPlusieursParCle(MouvSelect.getIdMouv());
                mouvO.setLigneEntreeList(listLigneEntrees);
                //
                codeMouvLabel.setText("" + MouvSelect.getIdMouv());
                if (codeMouvLabel.getText().equals("---")) {
                    validerPanierButton.setEnabled(true);
                } else {
                    validerPanierButton.setEnabled(false);
                }
                titreLabel.setText("Détail du mouvement sous le code :" + MouvSelect.getCodeMouv());
                if (listLigneEntrees == null || listLigneEntrees.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Aucun détail trouvé pour ce mouvement.");
                } else {
                    // Construction de l'affichage JTable
                    int nLigne = listLigneEntrees.size();
                    Object[][] data = new Object[nLigne][8];
                    int i = 0;
                    for (LigneEntree leO : listLigneEntrees) {

                        data[i][0] = i + 1;
                        data[i][1] = leO.getIdProduitLgnEntree().getNomProd();
                        data[i][2] = leO.getIdProduitLgnEntree().getIdEmballageProd().getNomEmb();
                        data[i][3] = leO;
                        data[i][4] = leO.getQteLgnEntreeMouv();
                        data[i][5] = DateTraitement.dateToStringDdMmYyyy(leO.getDateFabProdEntree());
                        data[i][6] = DateTraitement.dateToStringDdMmYyyy(leO.getDateExpProdEntree());
                        data[i][7] = false;

                        i++;
                    }

                    // Mise à jour du modèle
                    panierProdTable.setModel(new DefaultTableModel(data,
                            new String[]{"N°", "NOM", "EMBALLAGE", "Qté", "Qte MOUV", "DATE FAB", "DATE EXP", "ACTION"}) {
                        @Override
                        public Class getColumnClass(int c) {
                            return (c == 7) ? Boolean.class : Object.class;
                        }

                        @Override
                        public boolean isCellEditable(int r, int c) {
                            return c == 7;
                        }
                    });

                    // Permutation d'onglet (Navigation)
                    tabbedPane.setSelectedIndex(0);
                }

            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur de chargement : " + e.getMessage());
        }

        // RETOUR UNIQUE DE L'OBJET COMPLET
        return mouvO;
    }

    public static void chargerHistoriqueEntrees(JTable listeMouvementTable) {
        //
        MouvementService serviceProd = new MouvementService();
        //
        List<Mouvement> mouvList = serviceProd.trouverTous2();
        //
        Object[][] dataList = new Object[mouvList.size()][5];
        //
        int i = 0;
        for (Mouvement mouvO : mouvList) {
            dataList[i][0] = (i + 1);
            dataList[i][1] = mouvO;
            dataList[i][2] = mouvO.getNbLigneEntree();
            dataList[i][3] = mouvO.getDateMouv();
            dataList[i][4] = mouvO.getIdMouv();
            i++;
        }
        listeMouvementTable.setModel(new javax.swing.table.DefaultTableModel(
                dataList,
                new String[]{
                    "N°", "CODE ", "Nbr PROD", "DATE ", "IDENTIFIANT"
                }
        ) {
            boolean[] canEdit = new boolean[]{
                false, true, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        });
    }

    //
    public static void rechercheMouvement(JTable listeMouvementTable, JTextField rechercheTextField) {

        DefaultTableModel model = (DefaultTableModel) listeMouvementTable.getModel();
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);

        listeMouvementTable.setRowSorter(sorter);

        String texte = rechercheTextField.getText();

        if (texte.trim().length() == 0) {
            sorter.setRowFilter(null);
        } else {
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + texte));
        }
    }

    //
    public static void rechercheMouvementParNomPagination(JTable listeMouvementTable, JLabel pageMouvLabel, JButton precedantMouvButton, JButton suivantMouvButton,
            int pageMouv, JTextField rechercheMouvementTextField, JLabel titreHistoriqueLabel) {
        //

        //
        int TAILLE_PAGE = 22;
        MouvementService mouvService = new MouvementService();
        String nomProd = rechercheMouvementTextField.getText();

        // 1. Calcul total des mouvements avec le même filtre que l'affichage
        int totalMouv = mouvService.compterMouvementsAvecFiltre(nomProd);
        System.out.println("=== DÉBOGAGE ===");
        System.out.println("Mot recherché : '" + nomProd + "'");
        System.out.println("Total mouvements trouvés : " + totalMouv);
        System.out.println("Taille page : " + TAILLE_PAGE);

        // 2. Calcul du nombre total de pages
        int totalPages = (int) Math.ceil((double) totalMouv / TAILLE_PAGE);
        if (totalPages == 0) {
            totalPages = 1;
        }
        System.out.println("Total pages : " + totalPages);

        // 3. Sécurisation de la page demandée
        int pageCourante = pageMouv;
        if (pageCourante < 1) {
            pageCourante = 1;
        }
        if (pageCourante > totalPages) {
            pageCourante = totalPages;
        }

        // 4. Gestion de l'activation des boutons
        precedantMouvButton.setEnabled(pageCourante > 1);
        suivantMouvButton.setEnabled(pageCourante < totalPages);

        System.out.println("Page courante : " + pageCourante);
        System.out.println("Bouton précédent activé : " + (pageCourante > 1));
        System.out.println("Bouton suivant activé : " + (pageCourante < totalPages));

        // 5. Chargement des données
        List<Mouvement> listMouv = mouvService.rechercherParCodeEtPagination(nomProd, pageCourante, TAILLE_PAGE);
        System.out.println("Nombre de mouvements chargés : " + listMouv.size());

        // 6. Préparation des données pour le tableau
        Object[][] dataList = new Object[listMouv.size()][5];
        int cpt = 0;
        for (Mouvement mouv : listMouv) {
            dataList[cpt][0] = ((pageCourante - 1) * TAILLE_PAGE) + cpt + 1;
            dataList[cpt][1] = mouv;  // CODE
            dataList[cpt][2] = mouv.getNbLigneEntree();  // Nbr PROD
            dataList[cpt][3] = mouv.getDateMouv();  // DATE
            dataList[cpt][4] = mouv.getIdMouv();  // IDENTIFIANT
            cpt++;
        }

        // 7. Mise à jour du tableau
        listeMouvementTable.setModel(new javax.swing.table.DefaultTableModel(
                dataList,
                new String[]{"N°", "CODE", "Nbr PROD", "DATE", "IDENTIFIANT"}
        ) {
            boolean[] canEdit = new boolean[]{false, false, false, false, false};

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        });
        //ajuster la taille

        // 8. Mise à jour du label de page
        pageMouvLabel.setText("Page " + pageCourante + "/" + totalPages);

        // 9. Mise à jour du titre
        if (nomProd.isEmpty()) {
            titreHistoriqueLabel.setText("LISTE DES MOUVEMENTS");
        } else {
            titreHistoriqueLabel.setText("RÉSULTAT DE LA RECHERCHE AVEC : " + nomProd + ", " + listMouv.size() + " LIGNES TROUVÉES");
        }

        System.out.println("=== FIN DÉBOGAGE ===");

    }

    //
    public static void chargerEtAfficherImages(JLabel lblImage, JLabel lblUrl,
            List<File> images, int index) {

        JFileChooser chooser = new JFileChooser();
        chooser.setMultiSelectionEnabled(true);
        chooser.setFileSelectionMode(JFileChooser.FILES_ONLY);

        int resultat = chooser.showOpenDialog(null);

        if (resultat == JFileChooser.APPROVE_OPTION) {

            images.clear();
            images.addAll(Arrays.asList(chooser.getSelectedFiles()));
            index = 0;

            if (!images.isEmpty()) {
                File file = images.get(index);

                // afficher chemin
                lblUrl.setText(file.getAbsolutePath());

                ImageIcon icon = new ImageIcon(file.getAbsolutePath());

                //  récupérer taille du JLabel
                int largeur = lblImage.getWidth();
                int hauteur = lblImage.getHeight();

                // si JLabel pas encore affiché → taille par défaut
                if (largeur <= 0 || hauteur <= 0) {
                    largeur = lblImage.getPreferredSize().width;
                    hauteur = lblImage.getPreferredSize().height;

                    // si encore 0 → valeur fixe de secours
                    if (largeur <= 0) {
                        largeur = 725;
                    }
                    if (hauteur <= 0) {
                        hauteur = 835;
                    }
                }

                // redimensionnement propre
                Image img = icon.getImage().getScaledInstance(largeur, hauteur, Image.SCALE_SMOOTH);

                lblImage.setIcon(new ImageIcon(img));
            }
        }
    }
    //

    public static int supprimerImageCourante(JLabel lblImage, JLabel lblUrl, List<File> images, int index) {

        if (images != null && !images.isEmpty()) {

            // supprimer l'image actuelle
            images.remove(index);

            // vérifier s'il reste des images
            if (!images.isEmpty()) {

                // ajuster index si nécessaire
                if (index >= images.size()) {
                    index = images.size() - 1;
                }

                File file = images.get(index);

                // afficher chemin
                lblUrl.setText(file.getAbsolutePath());

                ImageIcon icon = new ImageIcon(file.getAbsolutePath());

                //  récupérer taille du JLabel
                int largeur = lblImage.getWidth();
                int hauteur = lblImage.getHeight();

                //  sécurité si JLabel pas encore affiché
                if (largeur <= 0 || hauteur <= 0) {
                    largeur = lblImage.getPreferredSize().width;
                    hauteur = lblImage.getPreferredSize().height;

                    if (largeur <= 0) {
                        largeur = 725;
                    }
                    if (hauteur <= 0) {
                        hauteur = 835;
                    }
                }

                // redimensionner image
                Image img = icon.getImage().getScaledInstance(largeur, hauteur, Image.SCALE_SMOOTH);

                lblImage.setIcon(new ImageIcon(img));

            } else {
                // plus d'images
                lblImage.setIcon(null);
                lblUrl.setText("Aucune image");
                index = -1;
            }
        }

        return index;
    }
//-------------------------------------------------------
    public static void ajouterImage(JLabel urlLabel, JComboBox nomFichier, Mouvement idMouv) {
        //
        PieceJointe pjO= new PieceJointe();
        PieceJointeService pjs = new PieceJointeService();
        
        long idPj = new Date().getTime();
        //
        String nomImage = nomFichier.getSelectedItem().toString();
        String urlImage = urlLabel.getText();
        //
        pjO.setIdPcJ(idPj);
        pjO.setNomPcJ(nomImage);
        pjO.setUrlPcJ(urlImage);
        pjO.setIdMouvementPcj(idMouv);
        //
        pjs.enregistrerPieceJointe(pjO, urlImage);

    }
    
    public static void  afficherLesFichier(JLabel urlJlabel, JLabel imageLabel, JComboBox nomFichierComboBox){
        
    }
}
