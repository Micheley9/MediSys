/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche02_service.sysService;

import java.util.Date;
import java.util.List;
import medisys.couche01_dao.daoSys.SysUtilisateurDAO;
import medisys.couche01_dao.entiteSys.SysUtilisateur;
import medisys.couche02_service.autreService.SHA256Util;

/**
 *
 * @author HP ELITEBOOK
 */
public class SysUtilisateurService {

    //
    public SysUtilisateur connexion(String login, String motDePasse) {
        //
        SysUtilisateurDAO utilisateurDAO = new SysUtilisateurDAO();
        //
        if (login.isEmpty() || motDePasse.isEmpty()) {
            throw new RuntimeException("Login et Mot de passe sont obligatoire ");
        }
        //
        SysUtilisateur user = utilisateurDAO.authentification(login, motDePasse);
        return user;
    }

    //
    public List< SysUtilisateur> afficheUtilisateurs() {
        //
        SysUtilisateurDAO sudao = new SysUtilisateurDAO();
        List<SysUtilisateur> suList = sudao.trouverTous();
        //
        return suList;
    }

    public SysUtilisateur activerUtilisateur(long idUt) {
        //
        SysUtilisateurDAO sudao = new SysUtilisateurDAO();
        SysUtilisateur su = new SysUtilisateur();
        //
        String etatUt = "Actif";
        //
        su.setIdUt(idUt);
        su.setEtatUt(etatUt);
        //
        su = sudao.modifier5(su, idUt);
        //
        return su;
    }

    //
    public SysUtilisateur desactiverUtilisateur(long idUt) {
        //
        SysUtilisateurDAO sudao = new SysUtilisateurDAO();
        SysUtilisateur su = new SysUtilisateur();
        //
        String etatUt = "Désactiver";
        //
        su.setIdUt(idUt);
        su.setEtatUt(etatUt);
        //
        su = sudao.modifier5(su, idUt);
        //
        return su;
    }
//

    public SysUtilisateur creerUtilisateur(String loginUt, String motpasseUt, String nomsUt, String profilUt) {
        //
        SysUtilisateurDAO sudao = new SysUtilisateurDAO();
        SysUtilisateur su = new SysUtilisateur();
        List<SysUtilisateur> utList = afficheUtilisateurs();
        //
        for (SysUtilisateur u : utList) {
            if (u.getLoginUt().equalsIgnoreCase(loginUt)) {
                throw new RuntimeException("Le logins existe déjà  ");
            }
        }
        //
        long idUt = new Date().getTime();
        su.setIdUt(idUt);
        su.setLoginUt(loginUt);
        su.setMotpasseUt(SHA256Util.getSHA256Hash(motpasseUt.toLowerCase()));
        su.setNomsUt(nomsUt);
        su.setProfilUt(profilUt);
        su.setEtatUt("Actif");
        //
        if (nomsUt.isEmpty()) {
            throw new RuntimeException("Le nom est vide!");
        }

        if (loginUt.isEmpty()) {
            throw new RuntimeException("Le login est vide!");
        }

        if (motpasseUt.isEmpty()) {
            throw new RuntimeException("Le mot de passe  est vide!");
        }

        su = sudao.inserer(su);
        return su;

    }
}
