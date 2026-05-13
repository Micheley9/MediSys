/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche03_presentation.controlleur;

import java.time.format.DateTimeFormatter;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import medisys.couche01_dao.entites.Personnes;
import medisys.couche01_dao.entites.Produits;

/**
 *
 * @author imanikalumuna
 */
public class SortiePanelControlleur {

    public static Produits gererSelectionProduit(JComboBox<Object> ps) {
        // 1. On récupère l'élément sélectionné
        Object selection = ps.getSelectedItem();

        // 2. Vérification : est-ce bien une instance de ta classe Produits ? 
        if (selection instanceof Produits p) {
            p = (Produits) selection;

            // Test de debug
            System.out.println("Produit sélectionné : " + p.getNomProd());

            return p;

            // C'est ici que tu appelleras ton dialogue ou ton ajout au tableau
            // ex: ouvrirDialogueQuantite(p);
        }
        return null;
    }

    public static void affichageInfoProduit(Produits p, JLabel nom, JLabel emballage, JLabel qteStock, JLabel dateFab, JLabel dateExp, JTextField qte) {

        DateTimeFormatter formatage = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String expdate = p.getDateMajProd().format(formatage);
        String fabdate = p.getDateMajProd().format(formatage);

        qte.setText(p.getQuantiteStockProd() + "");
        nom.setText(p.getNomProd());
        emballage.setText(p.getNomEmballage());
        qteStock.setText(p.getQuantiteStockProd() + "");
        dateFab.setText(fabdate);
        dateExp.setText(expdate);
    }

public static void affichageInfoProduitDocteur(Produits p, JLabel emballage, JLabel qteStock) {

        if (p == null) {
            // On arrête la méthode ici si le produit est null pour éviter le crash
            return;
        }
        
        DateTimeFormatter formatage = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        emballage.setText(p.getNomEmballage());
        qteStock.setText(p.getQuantiteStockProd() < 0 ? "Pas disponible" : "Disponible");
    }

   public static Personnes gererSelectionPersonne(JComboBox<Object> prs) {

        Object selection = prs.getSelectedItem();

        if (selection instanceof Personnes p) {
            p = (Personnes) selection;

            return p;

        }
        return null;
    }

    // Dans ta classe SortiePanel.java
    public static void affichageInfoPersonne(Personnes p, JTextField nom, JComboBox<String> genre, JTextField autreInfo) {
        String genrePersonne = "";

        if (p != null) {
            // Exemple de remplissage
            genrePersonne = "F".equals(p.getGenrePers()) ? "F (Fémin)" : "M (Masculin)";
            nom.setText(p.getNomPers());
            autreInfo.setText(p.getAutreInfoPers());
            // Pour le combo (si tu veux lui donner une valeur)
            genre.setSelectedItem(genrePersonne);
        }
    }

    // Dans ta classe SortiePanel.java
    public static void affichageInfoPersonne(Personnes p, JLabel nom, JLabel genre, JLabel autreInfo) {
        String genrePersonne = "";

        if (p != null) {
            // Exemple de remplissage
            genrePersonne = "F".equals(p.getGenrePers()) ? "F (Fémin)" : "M (Masculin)";
            nom.setText(p.getNomPers());
            autreInfo.setText(p.getAutreInfoPers());
            // Pour le combo (si tu veux lui donner une valeur)
            genre.setText(genrePersonne);
        }
    }

    public void ajouterPanierDocteur(JComboBox<Object> prs, JComboBox<Object> prod) {
        // On récupère l'élément sélectionné
        Object persSelect = prs.getSelectedItem();
        Object prodSelect = prod.getSelectedItem();

        // Vérification : est-ce un Produits ? 
        // (L'auto-complétion peut parfois renvoyer un String pendant la frappe, on l'ignore)
        if (persSelect instanceof Personnes p && prodSelect instanceof Produits prd) {
            p = (Personnes) persSelect;
            prd = (Produits) prodSelect;
            this.ajouterLigneSortie(prd);
        }

    }

    private void ajouterLigneSortie(Produits p) {
        System.out.print("Ajouter une ligne de sortie");
    }

    private void ajouterProduitAuTableau(Produits p) {
        // 1. Vérification du stock
        if (p.getQuantiteStockProd() <= 0) {
            JOptionPane.showMessageDialog(null, "Stock épuisé pour " + p.getNomProd(), "Attention", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JOptionPane.showInputDialog(null,
                "Produit : " + p.getNomProd()
                + "\nEn stock : " + p.getQuantiteStockProd()
                + "\n\nQuantité à sortir :" + p.getQuantiteStockProd());

    }

//    public static void chargerDonneesTable(JTable table, Object[][] data) {
//        System.out.print("CHARGEMENT DONNEES TABLEAU :" + data.length);
//        if (data.length == 0) {
//            javax.swing.JOptionPane.showMessageDialog(null,
//                    "Aucun élément trouvé.",
//                    "Liste vide",
//                    javax.swing.JOptionPane.INFORMATION_MESSAGE);
//            return;
//        }
//        
//        DefaultTableModel model = (DefaultTableModel) table.getModel();
//
//        // 1. Vider proprement la table
//        model.setRowCount(0);
//
//        // 2. Vérifier si on a des données à insérer
//        int i = 0;
//        if (data != null && data.length > 0) {
//            for (Object[] row : data) {
//                model.addRow(row);
//            }
//        }
//        //On force la JTable à se redessiner physiquement
//        table.revalidate();
//        table.repaint();
//    }
//    
}
