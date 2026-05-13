/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche02_service.autreService;

import java.awt.Color;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;

/**
 *
 * @author HP ELITEBOOK
 */
public class EtatLigneRenderer extends DefaultTableCellRenderer {

    @Override
    public Component getTableCellRendererComponent(JTable detailAlertestable, Object value, boolean isSelected, boolean hasFocus, int row, int column) {

        Component c = super.getTableCellRendererComponent( detailAlertestable, value, isSelected, hasFocus, row, column);

        String etat = detailAlertestable.getValueAt(row, 3).toString().trim();

        if (!isSelected) {

            if (etat.equals("RUPTURE")) {
                c.setBackground(Color.RED);
                c.setForeground(Color.WHITE);
            } else if (etat.equals("CRITIQUE")) {
                c.setBackground(Color.WHITE);
                c.setForeground(Color.BLACK);
            }
        }
        return c;
    }
}
