/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche03_presentation.controleurGui.PrincipalAdminFrame;

import java.util.List;
import javax.swing.JTable;
import medisys.couche01_dao.entiteSys.SysJournalOperation;
import medisys.couche02_service.autreService.DateTraitement;
import medisys.couche02_service.sysService.SysJournalOperationService;

/**
 *
 * @author HP ELITEBOOK
 */
public class JournalisationCotroleur {

    public static void afficherJournalOpration(JTable journalOperationTable) {
        SysJournalOperationService sjos = new SysJournalOperationService();
        List<SysJournalOperation> sjoList = sjos.afficheUtilisateurs();
        //
        int row = sjoList.size();
        int col = 4;
        Object[][] data = new Object[row][col];
        int cpt = 0;
        //
        for (SysJournalOperation sjo : sjoList) {
            data[cpt][0] = cpt + 1;
            data[cpt][1] = sjo.getIdUtilisateurJo();
            data[cpt][2] = DateTraitement.dateToStringDdMmYyyyHhMmSs(sjo.getDateHeureJo());
            data[cpt][3] = sjo.getIntituleJo();
            //
            cpt++;
        }
        //
        journalOperationTable.setModel(new javax.swing.table.DefaultTableModel(
                data,
                new String[]{
                    "N°", "UTILISATEUR", "DATE HEURE", "OPERATIONS"
                }
        ) {
            boolean[] canEdit = new boolean[]{
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        });
    }

}
