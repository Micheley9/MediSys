/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche03_presentation.controleurGui.PrincipalAdminFrame;

import java.util.List;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTable;
import javax.swing.JTextField;
import medisys.couche01_dao.entiteSys.SysUtilisateur;
import medisys.couche02_service.sysService.SysJournalOperationService;
import medisys.couche02_service.sysService.SysUtilisateurService;

/**
 *
 * @author HP ELITEBOOK
 */
public class UtilisateurControleur {

    public static void afficherUtilisateur(JTable listeUtilisateurTable) {
        //
        SysUtilisateurService suService = new SysUtilisateurService();

        List<SysUtilisateur> suList = suService.afficheUtilisateurs();
        //
        int row = suList.size();
        int col = 6;
        int cpt = 0;
        Object[][] data = new Object[row][col];
        //
        for (SysUtilisateur su : suList) {
            //
            data[cpt][0] = cpt + 1;
            data[cpt][1] = su;
            data[cpt][2] = su.getLoginUt();
            data[cpt][3] = su.getProfilUt();
            data[cpt][4] = su.getEtatUt();

            cpt++;
        }
        listeUtilisateurTable.setModel(new javax.swing.table.DefaultTableModel(
                data,
                new String[]{
                    "N°", "NOMS", "LOGIN", "ROLE", "ETAT"
                }
        ));
    }

    //
    public static void activerUtilisateur(JTable listeUtilisateurTable, SysUtilisateur su) {
        int row = listeUtilisateurTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(null, "Aucune ligne selectionnée !");
        } else {
            int choixConfirmation = JOptionPane.showConfirmDialog(null, "Voulez-vous activer l'utilisateur selectionné ? ", "ATTENTION !!", JOptionPane.YES_NO_OPTION);
            if (choixConfirmation == JOptionPane.YES_OPTION) {
                //
                SysUtilisateur suUtilisateur = (SysUtilisateur) listeUtilisateurTable.getValueAt(row, 1);
                //On reccupere l'id
                long idUt = suUtilisateur.getIdUt();
                String operation = "activer Utilisateur";

                SysUtilisateurService suServ = new SysUtilisateurService();
                SysJournalOperationService sjos = new SysJournalOperationService();
                su = suServ.activerUtilisateur(idUt);
                if (su == null) {
                    JOptionPane.showMessageDialog(null, "Echec");
                } else {
                    JOptionPane.showMessageDialog(null, "l'utilisateur est activer!");
                    sjos.journalisationOperation(operation, su);
                }
            }
        }

    }

    //
    public static void desctiverUtilisateur(JTable listeUtilisateurTable, JButton desactiverButton) {
        int row = listeUtilisateurTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(null, "Aucune ligne selectionnée !");
        } else {
            int choixConfirmation = JOptionPane.showConfirmDialog(null, "Voulez-vous désactiver l'utilisateur selectionné ? ", "ATTENTION !!", JOptionPane.YES_NO_OPTION);

            if (choixConfirmation == JOptionPane.YES_OPTION) {

                String etatUti = listeUtilisateurTable.getValueAt(row, 4).toString().trim();
                //
                if (etatUti.equals("Désactiverer")) {
                    desactiverButton.isEnabled();
                }
                //
                SysUtilisateur suUtilisateur = (SysUtilisateur) listeUtilisateurTable.getValueAt(row, 1);
                //On reccupere l'id
                long idUt = suUtilisateur.getIdUt();

                SysUtilisateurService suServ = new SysUtilisateurService();
                SysUtilisateur su = suServ.desactiverUtilisateur(idUt);
                if (su == null) {
                    JOptionPane.showMessageDialog(null, "Echec");
                } else {
                    JOptionPane.showMessageDialog(null, "l'utilisateur et désactiver!");
                }
            }
        }

    }

    public static void enregistrerUtilisateur(JTextField nomsUtilisateurTextField, JTextField loginUtilisateurTextField, JComboBox roleUtilisateurComboBox,
            JPasswordField motDePasseUtilPwField, JPasswordField confirMotDePassePwField) {
        //
        SysUtilisateurService serUt = new SysUtilisateurService();
        SysJournalOperationService sjos = new SysJournalOperationService();
        //
       
        //
        String nomsUt = nomsUtilisateurTextField.getText();
        String lognUt = loginUtilisateurTextField.getText();
        String profilUt = roleUtilisateurComboBox.getSelectedItem().toString();
        String motPassUt = new String(motDePasseUtilPwField.getPassword());
        String confMotPass = new String(confirMotDePassePwField.getPassword());
        //
        String operation = "Création d'un nouveau utilisateur";
        if (motPassUt.equals(confMotPass)) {
            SysUtilisateur su = serUt.creerUtilisateur(lognUt, motPassUt, nomsUt, profilUt);
            sjos.journalisationOperation(operation, su);
            if (su != null) {
                JOptionPane.showMessageDialog(null, "Vous avez crée un nouveau utilisateur");
            } else {
                JOptionPane.showMessageDialog(null, "Echec lors de la création du nouveau utilisateur");
            }
        } else {
            JOptionPane.showMessageDialog(null, "Saisi le meme mot de passe !!");
        }

    }
}
