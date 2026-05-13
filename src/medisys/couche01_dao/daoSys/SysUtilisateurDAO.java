/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche01_dao.daoSys;

import medisys.couche01_dao.modeleOperationBd.DaoModel;
import java.util.List;
import java.util.Map;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.util.ArrayList;
import medisys.couche01_dao.connexionDb.MaConnexionBD;
import medisys.couche01_dao.entiteSys.SysUtilisateur;
import medisys.couche02_service.autreService.SHA256Util;

/**
 *
 * @author HP ELITEBOOK
 */
public class SysUtilisateurDAO extends DaoModel<SysUtilisateur> {

    @Override
    public SysUtilisateur inserer(SysUtilisateur entite) {
        SysUtilisateur su = new SysUtilisateur();
        try {
            String requete = "INSERT INTO sys_utilisateur(idUt, loginUt, motpasseUt, nomsUt, profilUt, etatUt ) "
                    + "VALUES ('"+entite.getIdUt()+"', '"+entite.getLoginUt()+"','"+entite.getMotpasseUt()+"',  '"+entite.getNomsUt()+"','"+entite.getProfilUt()+"','"+entite.getEtatUt()+"')";
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            int rs = con.executeurdeRequeteUpdate(requete);
            if (rs > 0) {
                su = trouverUn(entite.getIdUt());
            } else {
                su = null;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans SysUtilisateur :: inserer \n" + e.getMessage());
        }
        return su;
    }

    @Override
    public SysUtilisateur inserer2(SysUtilisateur entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public SysUtilisateur inserer3(SysUtilisateur entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<SysUtilisateur> insererPlusieurs(List<SysUtilisateur> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<SysUtilisateur> insererPlusieurs2(List<SysUtilisateur> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<SysUtilisateur> insererPlusieurs3(List<SysUtilisateur> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public SysUtilisateur modifier(SysUtilisateur entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public SysUtilisateur modifier2(SysUtilisateur entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public SysUtilisateur modifier3(SysUtilisateur nouveau, SysUtilisateur ancien) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public SysUtilisateur modifier4(SysUtilisateur nouveau, SysUtilisateur ancien) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public SysUtilisateur modifier5(SysUtilisateur entite, Object cle) {
        SysUtilisateur su = new SysUtilisateur();
        try {
            String req = "UPDATE sys_utilisateur SET etatUt = ' " + entite.getEtatUt() + " '  WHERE idUt =" + cle;
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            int rs = con.executeurdeRequeteUpdate(req);
            //
            if (rs > 0) {
                su = trouverUn(entite.getIdUt());
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans SysUtilisateur :: modifier5 ActiverUtilisateur\n" + e.getMessage());
        }
        return su;
    }

    @Override
    public SysUtilisateur modifier6(SysUtilisateur entite, Object cle) {
        SysUtilisateur su = new SysUtilisateur();
        try {
            String req = "UPDATE sys_utilisateur SET etatUt = ' " + entite.getEtatUt() + " '  WHERE idUt =" + cle;
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            int rs = con.executeurdeRequeteUpdate(req);
            //
            if (rs > 0) {
                su = trouverUn(entite.getIdUt());
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans SysUtilisateur :: modifier6 DésctiverUtilisateur\n" + e.getMessage());
        }
        return su;
    }

    @Override
    public List<SysUtilisateur> modifierPlusieurs(List<SysUtilisateur> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<SysUtilisateur> modifierPlusieurs2(List<SysUtilisateur> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<SysUtilisateur> modifierPlusieurs3(List<SysUtilisateur> entites, Object[][] cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<SysUtilisateur> modifierPlusieurs4(List<SysUtilisateur> entites, Object[][] cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public SysUtilisateur modifierPartielle(Object cle, Map<String, Object> champs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public SysUtilisateur modifierPartielle2(Object cle, Map<String, Object> champs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public SysUtilisateur modifierPartielle3(Object cle, Map<String, Object> champs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public SysUtilisateur supprimer(SysUtilisateur entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public SysUtilisateur upprimer2(SysUtilisateur entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public SysUtilisateur supprimer3(SysUtilisateur entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public SysUtilisateur supprimer4(Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public SysUtilisateur supprimer5(Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieurs(SysUtilisateur entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieurs2(SysUtilisateur entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieurs3(SysUtilisateur entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieursParCritere(Map<String, Object> criteres) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieursParCritere2(Map<String, Object> criteres) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieursParCritere3(Map<String, Object> criteres) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieursParPlusieursCritere(Map<String, Object> criteres) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieursParPlusieursCritere2(Map<String, Object> criteres) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieursParPlusieursCritere3(Map<String, Object> criteres) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerParIntervalle(Object min, Object max) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerParIntervalle2(Object min, Object max) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerParIntervalle3(Object min, Object max) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<SysUtilisateur> rechercherParChamp(String champ, Object valeur) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<SysUtilisateur> rechercherAvecFiltres(Map<String, Object> criteres) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<SysUtilisateur> rechercherAvecFiltres(Map<String, Object> criteres, int debut, int nombre) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<SysUtilisateur> rechercherParRequete(String requete, Object... parametres) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public SysUtilisateur trouverUn(Object cle) {
        SysUtilisateur user = null;
        try {
            String requete = "SELECT idUt,loginUt, motpasseUt, nomsUt, profilUt, etatUt FROM sys_utilisateur  WHERE idUt = " + cle;
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);
            //
            while (rs.next()) {
                user = new SysUtilisateur();
                //
                user.setIdUt(rs.getLong("idUt"));
                user.setLoginUt(rs.getString("loginUt"));
                user.setMotpasseUt(rs.getString("motpasseUt"));
                user.setNomsUt(rs.getString("nomsUt"));
                user.setProfilUt(rs.getString("profilUt"));
                user.setEtatUt(rs.getString("etatUt"));
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans SysUtilisateur :: authentification\n" + e.getMessage());
        }
        return user;
    }

    @Override
    public SysUtilisateur trouverUn2(Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public SysUtilisateur trouverUn3(Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<SysUtilisateur> trouverTous() {
        List<SysUtilisateur> suList = new ArrayList<>();
        try {
            String req = "SELECT idUt,loginUt, motpasseUt, nomsUt, profilUt, etatUt FROM sys_utilisateur";
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(req);
            while (rs.next()) {
                SysUtilisateur su = new SysUtilisateur();
                //
                su.setIdUt(rs.getLong("idUt"));
                su.setNomsUt(rs.getString("nomsUt"));
                su.setLoginUt(rs.getString("loginUt"));
                su.setProfilUt(rs.getString("profilUt"));
                su.setEtatUt(rs.getString("etatUt"));
                su.setMotpasseUt(rs.getString("motpasseUt"));
                //
                suList.add(su);

            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans SysUtilisateur :: trouverPlusieurs\n" + e.getMessage());
        }
        return suList;
    }

    @Override
    public List<SysUtilisateur> trouverTous2() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<SysUtilisateur> trouverPlusieurs(Object valeur) {
        List<SysUtilisateur> suList = new ArrayList<>();
        try {
            String req = "";
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(req);
            while (rs.next()) {
                SysUtilisateur su = new SysUtilisateur();

            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans SysUtilisateur :: trouverPlusieursAvecValeur\n" + e.getMessage());
        }
        return suList;
    }

    @Override
    public List<SysUtilisateur> trouverPlusieurs2(Object valeur) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<SysUtilisateur> trouverPlusieurs3(Object valeur) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<SysUtilisateur> trouverPlusieurs4(Map<String, Object> critere) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<SysUtilisateur> trouverPlusieurs5(Map<String, Object> critere) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<SysUtilisateur> trouverPlusieurs6(Map<String, Object> critere) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<SysUtilisateur> trouverPlusieursParIntervalle(List<SysUtilisateur> min, List<SysUtilisateur> max) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<SysUtilisateur> trouverPlusieursParIntervalle2(List<SysUtilisateur> min, List<SysUtilisateur> max) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<SysUtilisateur> trouverPlusieursParIntervalle3(List<SysUtilisateur> min, List<SysUtilisateur> max) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<SysUtilisateur> trouverPlusieursParIntervalle(String champTri, boolean ascendant, int page, int taillePage) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<SysUtilisateur> trouverPlusieursParTri(String champTri, boolean ascendant) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<SysUtilisateur> trouverPlusieursParPagination(int page, int taillePage) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public SysUtilisateur authentification(String login, String motPasse) {
        SysUtilisateur user = null;
        try {
            String requete = "SELECT idUt,loginUt, motpasseUt, nomsUt, profilUt, etatUt FROM sys_utilisateur WHERE loginUt = '" + login + "' AND motpasseUt='" + SHA256Util.getSHA256Hash(motPasse) + "' ";
            System.out.println("Requete verfier la date ! " + requete);

            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);
            //
            while (rs.next()) {
                user = new SysUtilisateur();
                //
                user.setIdUt(rs.getLong("idUt"));
                user.setLoginUt(rs.getString("loginUt"));
                user.setMotpasseUt(rs.getString("motpasseUt"));
                user.setNomsUt(rs.getString("nomsUt"));
                user.setProfilUt(rs.getString("profilUt"));
                user.setEtatUt(rs.getString("etatUt"));
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans SysUtilisateur :: authentification\n" + e.getMessage());
        }
        return user;
    }
}
