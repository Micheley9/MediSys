/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche03_presentation.controlleur;

import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import medisys.couche01_dao.entiteSys.SysUtilisateur;
import medisys.couche02_service.sysService.SysJournalOperationService;
import medisys.couche02_service.sysService.SysUtilisateurService;
import medisys.couche03_presentation.gui.ConnexionFrame;
import medisys.couche03_presentation.gui.PrincipalAdminFrame;
import medisys.couche03_presentation.gui.PrincipalDocteurFrame;
import medisys.couche03_presentation.gui.PrincipalPharmacieFrame;

/**
 *
 * @author HP ELITEBOOK
 */
public class AuthentificationFrameControleur {
    public static int seConnecter(JTextField loginTextField, JPasswordField motDePasswordField, int compteurConnexion, ConnexionFrame connexionFrame) {
        //
        SysUtilisateurService service = new SysUtilisateurService();
        SysJournalOperationService sjos = new SysJournalOperationService();
        //
        int textCnx = compteurConnexion;
        String login = loginTextField.getText();
        String motDePasse = new String(motDePasswordField.getPassword()).trim();
        SysUtilisateur su = service.connexion(login, motDePasse.toLowerCase());
        //
        System.out.println("Vue "+su);

        //
        String intitulerOpration = "Connexion";
       
        try {
            if (su != null && "Admin".equals(su.getProfilUt())) {
                //
                JOptionPane.showMessageDialog(null, "Connexion reussie !\n\nBienvenue " + su.getNomsUt());
                //
                PrincipalAdminFrame principalAdmin = new PrincipalAdminFrame();
                principalAdmin.setSu(su);
                principalAdmin.setVisible(true);
                // 
                connexionFrame.dispose();
                //
                sjos.journalisationOperation(intitulerOpration, su);
            } else if (su != null && "Pharmacien".equals(su.getProfilUt())) {
                //
                JOptionPane.showMessageDialog(null, "Connexion reussie !\n\nBienvenue " + su.getNomsUt());
                //
              
                //
                PrincipalPharmacieFrame principalFrame = new PrincipalPharmacieFrame();
                principalFrame.setSu(su);
                principalFrame.setVisible(true);
                //
                connexionFrame.dispose();
                //
                sjos.journalisationOperation(intitulerOpration, su);
            } else if (su != null && "Docteur".equals(su.getProfilUt())) {
                //
                JOptionPane.showMessageDialog(null, "Connexion reussie !\n\nBienvenue " + su.getNomsUt());
                //
                PrincipalDocteurFrame principalDocteur = new PrincipalDocteurFrame();
                principalDocteur.setSu(su);
                principalDocteur.setVisible(true);
                //
                connexionFrame.dispose();
                //
                sjos.journalisationOperation(intitulerOpration, su);
            } else {
                //
                JOptionPane.showMessageDialog(null, "Connexion a echoué ! ");
                //
                textCnx++;
                if (textCnx >= 3) {
                    JOptionPane.showMessageDialog(null, "Essaie atteint !! ");
                    //
                    System.exit(0);
                }
            }
        } catch (RuntimeException e) {
            JOptionPane.showMessageDialog(connexionFrame, "Erreur \n" + e.getMessage());
        }
        
        return textCnx;
    }
}
