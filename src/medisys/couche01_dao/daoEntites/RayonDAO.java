/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche01_dao.daoEntites;

import medisys.couche01_dao.entite.Rayon;
import medisys.couche01_dao.modeleOperationBd.DaoModel;
import java.util.List;
import java.util.Map;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.util.ArrayList;
import medisys.couche01_dao.connexionDb.MaConnexionBD;

/**
 *
 * @author HP ELITEBOOK
 */
public class RayonDAO extends DaoModel<Rayon> {

    @Override
    public Rayon inserer(Rayon entite) {
        //
        Rayon ryn = new Rayon();
        //
        try {
            String requete = "INSERT INTO rayon (idRyn, nomRyn, codeRyn,descriptionRyn ) VALUES ('" + entite.getIdRyn() + "', '" + entite.getNomRyn() + "','" + entite.getCodeRyn() + "','" + entite.getDescriptionRyn() + "')";
            //
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            int rs = con.executeurdeRequeteUpdate(requete);
            //
            if (rs > 0) {
                ryn = trouverUn(entite.getIdRyn());
            } else {
                ryn = null;
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : RayonDAO :: inserer \n  " + e.getMessage());
        }
        return ryn;
    }

    @Override
    public Rayon inserer2(Rayon entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Rayon inserer3(Rayon entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayon> insererPlusieurs(List<Rayon> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayon> insererPlusieurs2(List<Rayon> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayon> insererPlusieurs3(List<Rayon> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Rayon modifier(Rayon entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Rayon modifier2(Rayon entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Rayon modifier3(Rayon nouveau, Rayon ancien) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Rayon modifier4(Rayon nouveau, Rayon ancien) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Rayon modifier5(Rayon entite, Object cle) {
        Rayon ryn = new Rayon();
        try {
            String requete = "UPDATE rayon SET nomRyn = '" + entite.getNomRyn() + "', codeRyn = '" + entite.getCodeRyn() + "'  ,descriptionRyn =  '" + entite.getDescriptionRyn() + "' WHERE idRyn = " + cle;
            //
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            int rs = con.executeurdeRequeteUpdate(requete);
            //
            if (rs > 0) {
                ryn = trouverUn(cle);
            } else {
                ryn = null;
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : RayonDAO :: modifier5 \n  " + e.getMessage());
        }
        return ryn;
    }

    @Override
    public Rayon modifier6(Rayon entite, Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayon> modifierPlusieurs(List<Rayon> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayon> modifierPlusieurs2(List<Rayon> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayon> modifierPlusieurs3(List<Rayon> entites, Object[][] cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayon> modifierPlusieurs4(List<Rayon> entites, Object[][] cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Rayon modifierPartielle(Object cle, Map<String, Object> champs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Rayon modifierPartielle2(Object cle, Map<String, Object> champs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Rayon modifierPartielle3(Object cle, Map<String, Object> champs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Rayon supprimer(Rayon entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Rayon upprimer2(Rayon entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Rayon supprimer3(Rayon entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Rayon supprimer4(Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Rayon supprimer5(Object cle) {
        //
        Rayon ryn = new Rayon();
        //
        try {
            String requete = "DELETE FROM rayon WHERE  idRyn= " + cle;
            //
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            int rs = con.executeurdeRequeteUpdate(requete);
            //
            if (rs > 0) {
                ryn = trouverUn(cle);
            } else {
                ryn = null;
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : RayonDAO :: supprimer5 \n  " + e.getMessage());
        }
        return ryn;
    }

    @Override
    public void supprimerPlusieurs(Rayon entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieurs2(Rayon entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieurs3(Rayon entite) {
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
    public List<Rayon> rechercherParChamp(String champ, Object valeur) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayon> rechercherAvecFiltres(Map<String, Object> criteres) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayon> rechercherAvecFiltres(Map<String, Object> criteres, int debut, int nombre) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayon> rechercherParRequete(String requete, Object... parametres) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Rayon trouverUn(Object cle) {
        //
        Rayon ryn = new Rayon();
        //
        try {
            String requete = "SELECT idRyn, nomRyn, codeRyn, descriptionRyn FROM rayon WHERE idRyn = " + cle;
            //
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);
            //
            while (rs.next()) {
                ryn.setIdRyn(rs.getInt("idRyn"));
                ryn.setNomRyn(rs.getString("nomRyn"));
                ryn.setCodeRyn(rs.getString("codeRyn"));
                ryn.setDescriptionRyn(rs.getString("descriptionRyn"));
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : RayonDAO ::trouverUn \n  " + e.getMessage());
        }
        return ryn;
    }

    @Override
    public Rayon trouverUn2(Object cle) {
        //
        Rayon ryn = new Rayon();
        //
        try {
            String requete = "SELECT idRyn, nomRyn, codeRyn, descriptionRyn FROM rayon WHERE nomRyn = " + cle;
            //
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);
            //
            while (rs.next()) {
                ryn.setIdRyn(rs.getInt("idRyn"));
                ryn.setNomRyn(rs.getString("nomRyn"));
                ryn.setCodeRyn(rs.getString("codeRyn"));
                ryn.setDescriptionRyn(rs.getString("descriptionRyn"));
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : RayonDAO :: trouverUn2 \n  " + e.getMessage());
        }
        return ryn;
    }

    @Override
    public Rayon trouverUn3(Object cle) {
        //
        Rayon ryn = new Rayon();
        //
        try {
            String requete = "SELECT idRyn, nomRyn, codeRyn, descriptionRyn FROM rayon WHERE codeRyn = " + cle;
            //
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);
            //
            while (rs.next()) {
                ryn.setIdRyn(rs.getInt("idRyn"));
                ryn.setNomRyn(rs.getString("nomRyn"));
                ryn.setCodeRyn(rs.getString("codeRyn"));
                ryn.setDescriptionRyn(rs.getString("descriptionRyn"));
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : RayonDAO :: trouverUn3 \n  " + e.getMessage());
        }
        return ryn;
    }

    @Override
    public List<Rayon> trouverTous() {
        List<Rayon> rynList = new ArrayList<>();
        try {
            String requete = "SELECT  idRyn, nomRyn, codeRyn, descriptionRyn FROM rayon";
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);
            while (rs.next()) {
                Rayon ryn = new Rayon();
                ryn.setIdRyn(rs.getInt("idRyn"));
                ryn.setNomRyn(rs.getString("nomRyn"));
                ryn.setCodeRyn(rs.getString("codeRyn"));
                ryn.setDescriptionRyn(rs.getString("descriptionRyn"));
                //
                rynList.add(ryn);
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : RayonDAO :: trouverTous \n  " + e.getMessage());
        }
        return rynList;
    }

    @Override
    public List<Rayon> trouverTous2() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayon> trouverPlusieurs(Object valeur) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayon> trouverPlusieurs2(Object valeur) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayon> trouverPlusieurs3(Object valeur) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayon> trouverPlusieurs4(Map<String, Object> critere) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayon> trouverPlusieurs5(Map<String, Object> critere) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayon> trouverPlusieurs6(Map<String, Object> critere) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayon> trouverPlusieursParIntervalle(List<Rayon> min, List<Rayon> max) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayon> trouverPlusieursParIntervalle2(List<Rayon> min, List<Rayon> max) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayon> trouverPlusieursParIntervalle3(List<Rayon> min, List<Rayon> max) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayon> trouverPlusieursParIntervalle(String champTri, boolean ascendant, int page, int taillePage) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayon> trouverPlusieursParTri(String champTri, boolean ascendant) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayon> trouverPlusieursParPagination(int page, int taillePage) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
