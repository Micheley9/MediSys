/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche02_service.autreService;

import javax.swing.JTable;

/**
 *
 * @author HP ELITEBOOK
 */
public class AjustementTable {

    public static void ajusterLargeurColonnes(JTable listeMouvementTable) {
        // Colonne N (numéro)
        listeMouvementTable.getColumnModel().getColumn(0).setPreferredWidth(50);
        listeMouvementTable.getColumnModel().getColumn(0).setMaxWidth(70);

        // Colonne CODE
        listeMouvementTable.getColumnModel().getColumn(1).setPreferredWidth(200);

        // Colonne Nbr PROD
        listeMouvementTable.getColumnModel().getColumn(2).setPreferredWidth(80);

        // Colonne DATE
        listeMouvementTable.getColumnModel().getColumn(3).setPreferredWidth(130);

        // Colonne IDENTIFIANT
        listeMouvementTable.getColumnModel().getColumn(4).setPreferredWidth(100);
    }
}
