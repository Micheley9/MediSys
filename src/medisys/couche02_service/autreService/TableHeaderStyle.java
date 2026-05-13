/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche02_service.autreService;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.JTableHeader;

/**
 *
 * @author HP ELITEBOOK
 */
public class TableHeaderStyle {

    public static void styleTable(JTable table) {

        JTableHeader header = table.getTableHeader();

        // Couleur de fond
        header.setBackground(new Color(255, 255, 255));

        // Couleur du texte
        header.setForeground(Color.BLACK);

        // Police
        header.setFont(new Font("Segoe UI", Font.BOLD, 13));

        // Hauteur
        header.setPreferredSize(new Dimension(header.getWidth(), 20));

        // Centrer le texte
        DefaultTableCellRenderer renderer
                = (DefaultTableCellRenderer) header.getDefaultRenderer();

        renderer.setHorizontalAlignment(JLabel.CENTER);
    }

}
