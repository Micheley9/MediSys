/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche02_service.autreService;

import java.awt.Component;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableCellRenderer;
import javax.swing.table.TableColumn;
import javax.swing.table.TableColumnModel;

/**
 *
 * @author HP ELITEBOOK
 */
public class RedimentionnerColonne {
    public static void redimensionnerTable(JTable table) {

        // Désactiver le redimensionnement automatique
//        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        // Centrer les en-têtes
        DefaultTableCellRenderer headerRenderer =
                (DefaultTableCellRenderer) table.getTableHeader().getDefaultRenderer();
        headerRenderer.setHorizontalAlignment(JLabel.CENTER);

        // Centrer le contenu des cellules
        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer();
        cellRenderer.setHorizontalAlignment(JLabel.CENTER);

        for (int col = 0; col < table.getColumnCount(); col++) {
            TableColumn column = table.getColumnModel().getColumn(col);

            int width = 50; // largeur minimale

            // largeur selon l'en-tête
            TableCellRenderer headerCellRenderer = column.getHeaderRenderer();
            if (headerCellRenderer == null) {
                headerCellRenderer = table.getTableHeader().getDefaultRenderer();
            }
            Component headerComp = headerCellRenderer.getTableCellRendererComponent(
                    table, column.getHeaderValue(), false, false, 0, col);
            width = Math.max(width, headerComp.getPreferredSize().width);

            // largeur selon les cellules
            for (int row = 0; row < table.getRowCount(); row++) {
                TableCellRenderer cellRendererTemp = table.getCellRenderer(row, col);
                Component comp = cellRendererTemp.getTableCellRendererComponent(
                        table, table.getValueAt(row, col), false, false, row, col);
                width = Math.max(width, comp.getPreferredSize().width);
            }

            // marge
            width += 15;

            column.setPreferredWidth(width);
            column.setCellRenderer(cellRenderer);
        }
    }
     public static void redimensionnerTableManuel(JTable table) {

        // Désactiver le redimensionnement automatique
       table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        // Centrer les en-têtes
        DefaultTableCellRenderer headerRenderer =
                (DefaultTableCellRenderer) table.getTableHeader().getDefaultRenderer();
        headerRenderer.setHorizontalAlignment(JLabel.CENTER);
        

        // Centrer le contenu
        DefaultTableCellRenderer cellRenderer = new DefaultTableCellRenderer();
        cellRenderer.setHorizontalAlignment(JLabel.CENTER);

        // 🔹 Largeurs définies MANUELLEMENT
        int[] largeurs = {
            30,   // N°
            150,  // Nom
            100,  // EMBALLAGE
            50,  // QUANTITE
            80,   // QUANTITE MOUV
            110,  // DATE FABRICATION
            110,  // DATE EXPIRATION
            80,  // ACTION
         };

        TableColumnModel columnModel = table.getColumnModel();

        for (int i = 0; i < columnModel.getColumnCount(); i++) {
            TableColumn column = columnModel.getColumn(i);

            if (i < largeurs.length) {
                column.setPreferredWidth(largeurs[i]);
                column.setMinWidth(largeurs[i]);
            }

            column.setCellRenderer(cellRenderer);
        }
    }
}
