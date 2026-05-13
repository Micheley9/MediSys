/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche01_dao.daoEntites;

import medisys.couche01_dao.entite.EmballageProduit;
import medisys.couche01_dao.modeleOperationBd.DaoModel;
import java.util.List;
import java.util.Map;
import java.sql.ResultSet;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import medisys.couche01_dao.connexionDb.MaConnexionBD;

/**
 *
 * @author HP ELITEBOOK
 */
public class EmballageProduitDAO extends DaoModel<EmballageProduit> {

    @Override
    public EmballageProduit inserer(EmballageProduit entite) {
        EmballageProduit embProd = new EmballageProduit();
        try {
            String requete = "INSERT INTO emballageproduit (idEmb, nomEmb, autreInfoEmb) VALUES ('" + entite.getIdEmb() + "', '" + entite.getNomEmb() + "','" + entite.getAutreInfo() + "')";
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            int rs = con.executeurdeRequeteUpdate(requete);
            if (rs > 0) { 
                embProd = trouverUn(entite.getIdEmb());
            } else {
                embProd = null;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : EmballageProduitDAO :: inserer \n " + e.getMessage());
        }
        return embProd;
    }

    @Override
    public EmballageProduit inserer2(EmballageProduit entite) {
        EmballageProduit embProd = new EmballageProduit();
        try {
            String requete = "INSERT INTO emballageproduit () VALUES ('" + entite.getIdEmb() + "', '" + entite.getNomEmb() + "','" + entite.getAutreInfo() + "',)";
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            int rs = con.executeurdeRequeteUpdate(requete);
            if (rs > 0) {
                embProd = trouverUn2(entite.getNomEmb());
            } else {
                embProd = null;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : EmballageProduitDAO :: inserer2 \n " + e.getMessage());
        }
        return embProd;
    }

    @Override
    public EmballageProduit inserer3(EmballageProduit entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<EmballageProduit> insererPlusieurs(List<EmballageProduit> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<EmballageProduit> insererPlusieurs2(List<EmballageProduit> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<EmballageProduit> insererPlusieurs3(List<EmballageProduit> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public EmballageProduit modifier(EmballageProduit entite) {
        EmballageProduit embProd = new EmballageProduit();
        try {
            String requete = "UPDATE  emballageproduit SET idEmb = '"+entite.getIdEmb()+"', nomEmb = '"+entite.getNomEmb()+"',autreInfoEmb = '"+entite.getAutreInfo()+"' ";
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            int rs = con.executeurdeRequeteUpdate(requete);
            if (rs> 0) {
                embProd = trouverUn(entite.getIdEmb());
            }else{
                
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : EmballageProduitDAO :: modifier \n " + e.getMessage());
        }
        return embProd;
    }

    @Override
    public EmballageProduit modifier2(EmballageProduit entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public EmballageProduit modifier3(EmballageProduit nouveau, EmballageProduit ancien) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public EmballageProduit modifier4(EmballageProduit nouveau, EmballageProduit ancien) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public EmballageProduit modifier5(EmballageProduit entite, Object cle) {
       EmballageProduit embProd = new EmballageProduit();
        try {
            String requete = "UPDATE  emballageproduit SET nomEmb = '"+entite.getNomEmb()+"',autreInfoEmb = '"+entite.getAutreInfo()+"' WHERE idEmb = "+cle;
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            int rs = con.executeurdeRequeteUpdate(requete);
            if (rs> 0) {
                embProd = trouverUn(entite.getIdEmb());
            }else{
                
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : EmballageProduitDAO :: modifier5 \n " + e.getMessage());
        }
        return embProd;
    }

    @Override
    public EmballageProduit modifier6(EmballageProduit entite, Object cle) {
        EmballageProduit embProd = new EmballageProduit();
        try {
            String requete = "UPDATE  emballageproduit SET nomEmb = '"+entite.getNomEmb()+"',autreInfoEmb = '"+entite.getAutreInfo()+"' WHERE nomEmb = "+cle;
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            int rs = con.executeurdeRequeteUpdate(requete);
            if (rs> 0) {
                embProd = trouverUn(entite.getNomEmb());
            }else{
                
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : EmballageProduitDAO :: modifier5 \n " + e.getMessage());
        }
        return embProd;
    }

    @Override
    public List<EmballageProduit> modifierPlusieurs(List<EmballageProduit> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<EmballageProduit> modifierPlusieurs2(List<EmballageProduit> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<EmballageProduit> modifierPlusieurs3(List<EmballageProduit> entites, Object[][] cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<EmballageProduit> modifierPlusieurs4(List<EmballageProduit> entites, Object[][] cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public EmballageProduit modifierPartielle(Object cle, Map<String, Object> champs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public EmballageProduit modifierPartielle2(Object cle, Map<String, Object> champs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public EmballageProduit modifierPartielle3(Object cle, Map<String, Object> champs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public EmballageProduit supprimer(EmballageProduit entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public EmballageProduit upprimer2(EmballageProduit entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public EmballageProduit supprimer3(EmballageProduit entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public EmballageProduit supprimer4(Object cle) {
        EmballageProduit embProd = new EmballageProduit();
        try {
            String requete = "DELETE FROM EmballageProduit WHERE idEmb ="+cle;
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            int rs = con.executeurdeRequeteUpdate(requete);
            if (rs>0) {
                embProd = trouverUn(cle);
            } else {
                embProd = null;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : EmballageProduitDAO :: supprimer4 \n " + e.getMessage());
        }
        return  embProd;
    }

    @Override
    public EmballageProduit supprimer5(Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieurs(EmballageProduit entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieurs2(EmballageProduit entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieurs3(EmballageProduit entite) {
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
    public List<EmballageProduit> rechercherParChamp(String champ, Object valeur) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<EmballageProduit> rechercherAvecFiltres(Map<String, Object> criteres) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<EmballageProduit> rechercherAvecFiltres(Map<String, Object> criteres, int debut, int nombre) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<EmballageProduit> rechercherParRequete(String requete, Object... parametres) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public EmballageProduit trouverUn(Object cle) {
        EmballageProduit embProd = new EmballageProduit();
        try {
            String requete = "SELECT idEmb, nomEmb, autreInfoEmb FROM emballageproduit WHERE idEmb = " + cle;
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);

            while (rs.next()) {
                embProd.setIdEmb(rs.getInt("idEmb"));
                embProd.setNomEmb(rs.getString("nomEmb"));
                embProd.setAutreInfo(rs.getString("autreInfoEmb"));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : EmballageProduitDAO :: trouverUn \n " + e.getMessage());
        }
        return embProd;
    }

    @Override
    public EmballageProduit trouverUn2(Object cle) {
        EmballageProduit embProd = new EmballageProduit();
        try {
            String requete = "SELECT idEmb, nomEmb, autreInfoEmb FROM emballageproduit WHERE nomEmb = " + cle;
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);

            while (rs.next()) {
                embProd.setIdEmb(rs.getInt("idEmb"));
                embProd.setNomEmb(rs.getString("nomEmb"));
                embProd.setAutreInfo(rs.getString("autreInfoEmb"));
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : EmballageProduitDAO :: trouverUn2 \n " + e.getMessage());
        }
        return embProd;
    }

    @Override
    public EmballageProduit trouverUn3(Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<EmballageProduit> trouverTous() {
        List<EmballageProduit> embProList = new ArrayList<>();
        try {
            String requete = "SELECT idEmb, nomEmb, autreInfoEmb FROM emballageproduit";
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);
            while (rs.next()) {
                EmballageProduit embProd = new EmballageProduit();
                //
                embProd.setIdEmb(rs.getInt("idEmb"));
                embProd.setNomEmb(rs.getString("nomEmb"));
                embProd.setAutreInfo(rs.getString("autreInfoEmb"));
                // 
                embProList.add(embProd);
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : EmballageProduitDAO :: trouverTous \n " + e.getMessage());
        }
        return embProList;
    }

    @Override
    public List<EmballageProduit> trouverTous2() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<EmballageProduit> trouverPlusieurs(Object valeur) {
       List<EmballageProduit> embProList = new ArrayList<>();
        try {
            String requete = "SELECT idEmb, nomEmb, autreInfoEmb FROM emballageproduit WHERE idEmb = '"+valeur+"'";
            //
            System.out.println("Requete EmballageProduitDAO :: trouverPlusieurs =>"+requete);
            //
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);
            while (rs.next()) {
                EmballageProduit embProd = new EmballageProduit();
                //
                embProd.setIdEmb(rs.getInt("idEmb"));
                embProd.setNomEmb(rs.getString("nomEmb"));
                embProd.setAutreInfo(rs.getString("autreInfoEmb"));
                // 
                embProList.add(embProd);
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : EmballageProduitDAO :: trouverPlusieurs \n " + e.getMessage());
        }
        return embProList;
    }

    @Override
    public List<EmballageProduit> trouverPlusieurs2(Object valeur) {
        List<EmballageProduit> embProList = new ArrayList<>();
        try {
            String requete = "SELECT idEmb, nomEmb, autreInfoEmb FROM emballageproduit WHERE nomEmb ='"+valeur+"'";
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);
            while (rs.next()) {
                EmballageProduit embProd = new EmballageProduit();
                //
                embProd.setIdEmb(rs.getInt("idEmb"));
                embProd.setNomEmb(rs.getString("nomEmb"));
                embProd.setAutreInfo(rs.getString("autreInfoEmb"));
                // 
                embProList.add(embProd);
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : EmballageProduitDAO :: trouverPlusieurs2 \n " + e.getMessage());
        }
        return embProList;
    }

    @Override
    public List<EmballageProduit> trouverPlusieurs3(Object valeur) {
    List<EmballageProduit> embProList = new ArrayList<>();
        try {
            String requete = "SELECT idEmb, nomEmb, autreInfoEmb FROM emballageproduit WHERE idEmb = "+valeur;
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);
            while (rs.next()) {
                EmballageProduit embProd = new EmballageProduit();
                //
                embProd.setIdEmb(rs.getInt("idEmb"));
                embProd.setNomEmb(rs.getString("nomEmb"));
                embProd.setAutreInfo(rs.getString("autreInfoEmb"));
                // 
                embProList.add(embProd);
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : EmballageProduitDAO :: trouverPlusieurs3 \n " + e.getMessage());
        }
        return embProList;}

    @Override
    public List<EmballageProduit> trouverPlusieurs4(Map<String, Object> critere) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<EmballageProduit> trouverPlusieurs5(Map<String, Object> critere) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<EmballageProduit> trouverPlusieurs6(Map<String, Object> critere) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<EmballageProduit> trouverPlusieursParIntervalle(List<EmballageProduit> min, List<EmballageProduit> max) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<EmballageProduit> trouverPlusieursParIntervalle2(List<EmballageProduit> min, List<EmballageProduit> max) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<EmballageProduit> trouverPlusieursParIntervalle3(List<EmballageProduit> min, List<EmballageProduit> max) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<EmballageProduit> trouverPlusieursParIntervalle(String champTri, boolean ascendant, int page, int taillePage) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<EmballageProduit> trouverPlusieursParTri(String champTri, boolean ascendant) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<EmballageProduit> trouverPlusieursParPagination(int page, int taillePage) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
