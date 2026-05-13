/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche03_presentation.controlleur.utilControlleurs;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import medisys.couche01_dao.entites.IndicationsMed;
import medisys.couche01_dao.entites.LigneSorties;
import medisys.couche01_dao.entites.Personnes;
import medisys.couche02_service.autreService.DateTraitementServiceAutre;
/**
 *
 * @author imanikalumuna
 */
public class Utilcontrolleur {

    public static void rechercherMotifTable(JTextField field, JTable table) {
        // On récupère le modèle de la table
        DefaultTableModel model = (DefaultTableModel) table.getModel();

        // On récupère ou on crée le Sorter
        TableRowSorter<DefaultTableModel> sorter = (TableRowSorter<DefaultTableModel>) table.getRowSorter();
        if (sorter == null) {
            sorter = new TableRowSorter<>(model);
            table.setRowSorter(sorter);
        }

        // Récupération du texte et application du filtre
        String texte = field.getText();
        if (texte.trim().length() == 0) {
            sorter.setRowFilter(null);
        } else {
            // (?i) : insensible à la casse
            // Pattern.quote : permet de chercher des caractères spéciaux comme ( ) [ ] sans bug
            sorter.setRowFilter(RowFilter.regexFilter("(?i)" + java.util.regex.Pattern.quote(texte)));
        }
    }

    private static <T> void initialiserComboGenerique(JComboBox<?> combo, List<T> liste) {
        // Force le cast en JComboBox<Object> si tes autres méthodes l'exigent
        JComboBox<Object> c = (JComboBox<Object>) combo;
        remplirComboAutoCompletion(c, liste);
        //UtilGuiControlleur.rechercheInstantane(c, liste);
    }

    /**
     * Remplit n'importe quel JComboBox avec une liste d'objets
     *
     * @param <T> Le type de l'objet (Produit, Personne, etc.)
     * @param combo Le JComboBox à remplir
     * @param liste La liste des données provenant du DAO
     */
    public static <T> void remplirComboAutoCompletion(JComboBox<Object> combo, List<T> liste) {
        DefaultComboBoxModel<Object> model = new DefaultComboBoxModel<>();

        for (T item : liste) {
            model.addElement(item);
        }

        combo.setModel(model);
    }

    /**
     * Configure l'éditeur d'un JComboBox avec un texte d'aide
     */
    public static void preparerCombo(JComboBox combo, String messageAide) {
        combo.getEditor().setItem(messageAide);
        // Optionnel : On peut ajouter ici d'autres styles (couleur, font, etc.)
    }

    // Dans ta classe SortiePanel.java
    public static void affichageInfoPersonneDocteur(Personnes p, JLabel nom, JLabel genre, JLabel autreInfo, JLabel age) {
        String genrePersonne = "";
        if (p == null) {
            // On arrête la méthode ici si le produit est null pour éviter le crash
            return;
        }

        // Exemple de remplissage
        genrePersonne = "F".equals(p.getGenrePers()) ? "F (Femme)" : "M (Homme)";
        nom.setText(p.getNomPers());
        autreInfo.setText(p.getAutreInfoPers());
        // Pour le combo (si tu veux lui donner une valeur)
        genre.setText(p.getGenrePers() == null ? "---" : genrePersonne);
        int ageDate = DateTraitementServiceAutre.dateAge(p.getAgePers());
        age.setText(ageDate == 0 ? "---" : ageDate + " ans");

    }

    public static <T> void chargerEtInitialiserCombo(JComboBox<?> combo, List<T> liste) {
        try {
            if (liste != null) {
                initialiserComboGenerique(combo, liste);
            }
        } catch (Exception e) {
            // ... ton code ...
            System.err.println("Erreur sur le combo " + combo.getName() + " : " + e.getMessage());
        }
    }

    public static void chargerDonneesTable(JTable table, Object[][] data) {

        DefaultTableModel model = (DefaultTableModel) table.getModel();

        model.setRowCount(0);

        for (Object[] row : data) {
            model.addRow(row);
        }

        table.revalidate();
        table.repaint();
    }

    /**
     * Transforme une Map existante en données pour JTable
     *
     * @param ordonnanceMap
     */
    public static Object[][] genererDataDepuisMap(Map<LigneSorties, IndicationsMed> ordonnanceMap, JTable tab) {
        if (ordonnanceMap == null || ordonnanceMap.isEmpty()) {
            return new Object[0][6];
        }

        List<Object[]> rows = new ArrayList<>();
        final int[] index = {1};

        ordonnanceMap.forEach((ls, im) -> {
            if (tab.getName().equals("tabOrdDetailPhar")) {
                rows.add(new Object[]{
                    ls.getIdProdLs(),
                    index[0]++,
                    ls.getNomProduit(),
                    ls.getQteLs(),
                    ls.getNomEmballage(),
                    "Supprimer"
                });
            } else {
                rows.add(new Object[]{
                    ls.getIdProdLs(),
                    index[0]++,
                    ls.getNomProduit(),
                    ls.getQteLs(),
                    im.toString(),
                    ls.getNomEmballage(),
                    "Supprimer"
                });

            }
        });

        return rows.toArray(new Object[0][]);
        
    }

    
}
