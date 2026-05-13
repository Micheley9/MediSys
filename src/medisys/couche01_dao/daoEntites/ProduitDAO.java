/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche01_dao.daoEntites;

import java.sql.PreparedStatement;
import medisys.couche01_dao.entite.Produit;
import medisys.couche01_dao.modeleOperationBd.DaoModel;
import medisys.couche02_service.autreService.*;
import java.awt.Image;
import java.io.File;
import java.io.FileInputStream;
import java.util.List;
import java.util.Map;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.sql.*;
import javax.imageio.ImageIO;
import medisys.couche01_dao.connexionDb.MaConnexionBD;
import medisys.couche01_dao.entite.LigneEntree;

/**
 *
 * @author HP ELITEBOOK
 */
public class ProduitDAO extends DaoModel<Produit> {

    @Override
    public Produit inserer(Produit entite) {
        Produit prodO = new Produit();
        try {
            int idEmb = entite.getIdEmballageProd().getIdEmb();
            int idRyn = entite.getIdRayonProd().getIdRyn();
            String dateString = DateTraitement.dateToStringDdMmYyyy(entite.getDateMajProd());
            String requete = "INSERT INTO produit  (idProd, nomProd,nomEmbPtProd ,nbrPcEmbPtProd,quantiteStockProd, seuilMaxProd, seuilMinProd, dateMajProd, etatProd, descriptionProd, idEmballageProd, idRayonProd) "
                    + "VALUES ('" + entite.getIdProd() + "','" + entite.getNomProd() + "','" + entite.getNomEmbPtProd() + "','" + entite.getNbrPcEmbPtProd() + "','" + entite.getQteStockProd() + "','" + entite.getSeuilMaxProd() + "', '" + entite.getSeuilMinProd() + "',"
                    + "'" + dateString + "','" + entite.getEtatProd() + "','" + entite.getDescriptionProd() + "','" + idEmb + "','" + idRyn + "')";
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            int rs = con.executeurdeRequeteUpdate(requete);
            if (rs > 0) {
                prodO = trouverUn(entite.getIdProd());
            } else {
                prodO = null;
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : ProduitDAO :: inserer \n  " + e.getMessage());
        }
        return prodO;
    }

    @Override
    public Produit inserer2(Produit entite) {
        Produit prodO = new Produit();
        String url = "jdbc:mysql://localhost 3306 /gestion_medicaments_bd ";
        String login = "root";
        String pwd = "";
        try {
            //
            int idEmb = entite.getIdEmballageProd().getIdEmb();
            int idRyn = entite.getIdRayonProd().getIdRyn();
            String img = null;
            //
            Connection con = DriverManager.getConnection(url, login, pwd);
            //
            String requete = "INSERT INTO produit  (idProd, nomProd,nomEmbPtProd ,nbrPcEmbPtProd,quantiteStockProd, seuilMaxProd, seuilMinProd, dateMajProd, etatProd, descriptionProd, idEmballageProd, idRayonProd,imageProd) "
                    + "VALUES ( ?,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,? ,?)";
            //
            PreparedStatement prep = (PreparedStatement) con.prepareStatement(requete);
            //
            //Traitement de l'image
            File f = new File(img);
            FileInputStream stream = new FileInputStream(f);
            //
            prep.setLong(1, entite.getIdProd());
            prep.setString(2, entite.getNomProd());
            prep.setString(3, entite.getNomProd());
            prep.setString(4, entite.getNomProd());
            prep.setString(5, entite.getNomProd());
            prep.setString(6, entite.getNomProd());
            prep.setString(7, entite.getNomProd());
            prep.setString(8, entite.getNomProd());
            prep.setString(9, entite.getNomProd());
            prep.setString(10, entite.getNomProd());
            prep.setInt(11, idEmb);
            prep.setInt(12, idRyn);
            prep.setBinaryStream(13, stream, (int) f.length());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : ProduitDAO :: inserer2 avec PrepareStatement \n  " + e.getMessage());
        }
        return prodO;
    }

    @Override
    public Produit inserer3(Produit entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Produit> insererPlusieurs(List<Produit> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Produit> insererPlusieurs2(List<Produit> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Produit> insererPlusieurs3(List<Produit> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Produit modifier(Produit entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Produit modifier2(Produit entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Produit modifier3(Produit nouveau, Produit ancien) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Produit modifier4(Produit nouveau, Produit ancien) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Produit modifier5(Produit entite, Object cle) {
        Produit prodO = new Produit();
        try {
            int idEmb = entite.getIdEmballageProd().getIdEmb();
            int idRyn = entite.getIdRayonProd().getIdRyn();
            String dateString = DateTraitement.dateToStringDdMmYyyyHhMmSs(entite.getDateMajProd());

            String requete = "UPDATE  produit SET  nomProd = '" + entite.getNomProd() + "', nomEmbPtProd= '" + entite.getNomEmbPtProd() + "',nbrPcEmbPtProd = '" + entite.getNbrPcEmbPtProd() + "',quantiteStockProd = '" + entite.getQteStockProd() + "', seuilMaxProd = '" + entite.getSeuilMaxProd() + "', "
                    + "seuilMinProd = '" + entite.getSeuilMinProd() + "' ,dateMajProd = '" + dateString + "',etatProd = '" + entite.getEtatProd() + "' ,descriptionProd = '" + entite.getDescriptionProd() + "'"
                    + " ,idEmballageProd= '" + idEmb + "' ,idRayonProd= '" + idRyn + "'  WHERE idProd =  " + cle;
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            int rs = con.executeurdeRequeteUpdate(requete);
            if (rs > 0) {
                prodO = trouverUn(entite.getIdProd());
            } else {
                prodO = null;
            }
            con.ouvrirConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : ProduitDAO :: modifier5 \n " + e.getMessage());
        }
        return prodO;
    }

    public Produit modifierSupp(Produit entite, Object cle) {
        Produit prodO = new Produit();
        try {
            String dateString = DateTraitement.dateToStringDdMmYyyy(entite.getDateMajProd());

            String requete = "UPDATE  produit SET   dateMajProd = '" + dateString + "',etatProd = '" + entite.getEtatProd() + "'   WHERE idProd =  " + cle;
            System.out.println("Requete : " + requete);
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            int rs = con.executeurdeRequeteUpdate(requete);
            if (rs > 0) {
                prodO = trouverUn(entite.getIdProd());
            } else {
                prodO = null;
            }
            con.ouvrirConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : ProduitDAO :: modifierSupp \n " + e.getMessage());
        }
        return prodO;
    }

    @Override
    public Produit modifier6(Produit entite, Object cle) {
        Produit prodO = new Produit();
        try {

            String dateString = DateTraitement.dateToStringDdMmYyyyHhMmSs(entite.getDateMajProd());

            String requete = "UPDATE  produit SET  quantiteStockProd = '" + entite.getQteStockProd() + "', dateMajProd = '" + dateString + "'  WHERE idProd = " + cle;
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            int rs = con.executeurdeRequeteUpdate(requete);
            if (rs > 0) {
                prodO = trouverUn(cle);
            } else {
                prodO = null;
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : ProduitDAO :: modifier6 \n " + e.getMessage());
        }
        return prodO;
    }

    @Override
    public List<Produit> modifierPlusieurs(List<Produit> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Produit> modifierPlusieurs2(List<Produit> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Produit> modifierPlusieurs3(List<Produit> entites, Object[][] cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Produit> modifierPlusieurs4(List<Produit> entites, Object[][] cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Produit modifierPartielle(Object cle, Map<String, Object> champs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Produit modifierPartielle2(Object cle, Map<String, Object> champs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Produit modifierPartielle3(Object cle, Map<String, Object> champs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Produit supprimer(Produit entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Produit upprimer2(Produit entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Produit supprimer3(Produit entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Produit supprimer4(Object cle) {
        Produit prodO = new Produit();
        try {
            String requete = "DELETE FROM produit WHERE idProd = " + cle;
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            int rs = con.executeurdeRequeteUpdate(requete);
            if (rs > 0) {
                prodO = trouverUn(cle);
            } else {
                prodO = null;
            }
            con.fermetureConnexion();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : ProduitDAO :: supprimer4 \n  " + e.getMessage());
        }
        return prodO;
    }

    @Override
    public Produit supprimer5(Object cle) {
        Produit prodO = new Produit();
        try {
            String requete = "UPDATE FROM produit SET dateMajProd='" + prodO.getDateMajProd() + "', etatProd = '" + prodO.getEtatProd() + "'" + cle;
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            int rs = con.executeurdeRequeteUpdate(requete);
            if (rs > 0) {
                prodO = trouverUn(cle);
            } else {
                prodO = null;
            }
            con.fermetureConnexion();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : ProduitDAO :: supprimer5 \n  " + e.getMessage());
        }
        return prodO;
    }

    @Override
    public void supprimerPlusieurs(Produit entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieurs2(Produit entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieurs3(Produit entite) {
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
    public List<Produit> rechercherParChamp(String champ, Object valeur) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Produit> rechercherAvecFiltres(Map<String, Object> criteres) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Produit> rechercherAvecFiltres(Map<String, Object> criteres, int debut, int nombre) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Produit> rechercherParRequete(String requete, Object... parametres) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Produit trouverUn(Object cle) {
        Produit prodO = new Produit();
        try {
            String requete = "SELECT idProd, nomProd, quantiteStockProd, seuilMaxProd, seuilMinProd, dateMajProd, etatProd, descriptionProd, idEmballageProd, idRayonProd FROM  produit WHERE idProd = " + cle;
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);
            while (rs.next()) {
                prodO.setIdProd(rs.getLong("idProd"));
                prodO.setNomProd(rs.getString("nomProd"));
                prodO.setQteStockProd(rs.getInt("quantiteStockProd"));
                prodO.setSeuilMaxProd(rs.getInt("seuilMaxProd"));
                prodO.setSeuilMinProd(rs.getInt("seuilMinProd"));
                prodO.setDateMajProd(rs.getDate("dateMajProd"));
                prodO.setEtatProd(rs.getString("etatProd"));
                prodO.setDescriptionProd(rs.getString("descriptionProd"));
                //
                int idEmb = rs.getInt("idEmballageProd");
                int idRyn = rs.getInt("idRayonProd");
                //
                prodO.setIdEmballageProd(new EmballageProduitDAO().trouverUn(idEmb));
                prodO.setIdRayonProd(new RayonDAO().trouverUn(idRyn));
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : ProduitDAO :: trouverUn \n  " + e.getMessage());
        }
        return prodO;
    }

    @Override
    public Produit trouverUn2(Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Produit trouverUn3(Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Produit> trouverTous() {
        List<Produit> listProd = new ArrayList<>();
        try {

            String requete = "SELECT idProd, nomProd,nomEmbPtProd , nbrPcEmbPtProd,quantiteStockProd, seuilMaxProd, seuilMinProd, dateMajProd, etatProd, descriptionProd ,"
                    + " idEmballageProd, idRayonProd "
                    + "FROM produit WHERE etatProd = 'Actif' ORDER BY nomProd ASC ";
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);
            while (rs.next()) {
                Produit prod = new Produit();
                //
                prod.setIdProd(rs.getLong("idProd"));
                prod.setNomProd(rs.getString("nomProd"));
                prod.setNomEmbPtProd(rs.getString("nomEmbPtProd"));
                prod.setNbrPcEmbPtProd(rs.getInt("nbrPcEmbPtProd"));
                prod.setQteStockProd(rs.getInt("quantiteStockProd"));
                prod.setSeuilMaxProd(rs.getInt("seuilMaxProd"));
                prod.setSeuilMinProd(rs.getInt("seuilMinProd"));
                prod.setDateMajProd(rs.getDate("dateMajProd"));
                prod.setEtatProd(rs.getString("etatProd"));
                prod.setDescriptionProd(rs.getString("descriptionProd"));
                //Objet liés
                int idEmbProd = rs.getInt("idEmballageProd");
                prod.setIdEmballageProd(new EmballageProduitDAO().trouverUn(idEmbProd));
                int idRynProd = rs.getInt("idRayonProd");
                prod.setIdRayonProd(new RayonDAO().trouverUn(idRynProd));

                listProd.add(prod);
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : ProduitDAO :: trouverTous \n  " + e.getMessage());
        }
        return listProd;
    }

    @Override
    public List<Produit> trouverTous2() {
        List<Produit> listProd = new ArrayList<>();
        try {

            String requete = "SELECT idProd, nomProd,nomEmbPtProd , nbrPcEmbPtProd,quantiteStockProd, seuilMaxProd, seuilMinProd, dateMajProd, etatProd, descriptionProd ,"
                    + " idEmballageProd, idRayonProd "
                    + "FROM produit WHERE etatProd = 'Actif'  AND quantiteStockProd <= seuilMinProd OR quantiteStockProd = 0 ORDER BY nomProd ASC";
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);
            while (rs.next()) {
                Produit prod = new Produit();
                //
                prod.setIdProd(rs.getLong("idProd"));
                prod.setNomProd(rs.getString("nomProd"));
                prod.setNomEmbPtProd(rs.getString("nomEmbPtProd"));
                prod.setNbrPcEmbPtProd(rs.getInt("nbrPcEmbPtProd"));
                prod.setQteStockProd(rs.getInt("quantiteStockProd"));
                prod.setSeuilMaxProd(rs.getInt("seuilMaxProd"));
                prod.setSeuilMinProd(rs.getInt("seuilMinProd"));
                prod.setDateMajProd(rs.getTimestamp("dateMajProd"));
                prod.setEtatProd(rs.getString("etatProd"));
                prod.setDescriptionProd(rs.getString("descriptionProd"));
                //Objet liés
                int idEmbProd = rs.getInt("idEmballageProd");
                prod.setIdEmballageProd(new EmballageProduitDAO().trouverUn(idEmbProd));
                int idRynProd = rs.getInt("idRayonProd");
                prod.setIdRayonProd(new RayonDAO().trouverUn(idRynProd));

                listProd.add(prod);
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : ProduitDAO :: trouverTous \n  " + e.getMessage());
        }
        return listProd;
    }

    @Override
    public List<Produit> trouverPlusieurs(Object valeur) {
        List<Produit> listProd = new ArrayList<>();
        try {

            String requete = "SELECT idProd, nomProd, quantiteStockProd, seuilMaxProd, seuilMinProd, dateMajProd, etatProd, descriptionProd, "
                    + " idEmballageProd, idRayonProd "
                    + " FROM produit WHERE dateMajProd = '" + valeur + "'";
            //
            System.out.println("trouverPlusieurs_req = " + requete);
            //
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);
            while (rs.next()) {
                Produit prod = new Produit();
                //
                prod.setIdProd(rs.getLong("idProd"));
                prod.setNomProd(rs.getString("nomProd"));
                prod.setQteStockProd(rs.getInt("quantiteStockProd"));
                prod.setSeuilMaxProd(rs.getInt("seuilMaxProd"));
                prod.setSeuilMinProd(rs.getInt("seuilMinProd"));
                prod.setDateMajProd(rs.getTimestamp("dateMajProd"));
                prod.setEtatProd(rs.getString("etatProd"));
                prod.setDescriptionProd(rs.getString("descriptionProd"));
                //Objet liés
                int idEmbProd = rs.getInt("idEmballageProd");
                prod.setIdEmballageProd(new EmballageProduitDAO().trouverUn(idEmbProd));
                int idRynProd = rs.getInt("idRayonProd");
                prod.setIdRayonProd(new RayonDAO().trouverUn(idRynProd));

                listProd.add(prod);
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : ProduitDAO :: trouverPlusieurs \n  " + e.getMessage());
        }
        return listProd;
    }

    @Override
    public List<Produit> trouverPlusieurs2(Object valeur) {
        List<Produit> listProd = new ArrayList<>();
        try {

            String requete = "SELECT idProd, nomProd,nomEmbPtProd , nbrPcEmbPtProd,quantiteStockProd, seuilMaxProd, seuilMinProd, dateMajProd, etatProd, descriptionProd ,"
                    + " idEmballageProd, idRayonProd "
                    + "FROM produit WHERE nomProd LIKE '%" + valeur + "%'  ORDER BY nomProd ASC ";
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);
            while (rs.next()) {
                Produit prod = new Produit();
                //
                prod.setIdProd(rs.getInt("idProd"));
                prod.setNomProd(rs.getString("nomProd"));
                prod.setNomEmbPtProd(rs.getString("nomEmbPtProd"));
                prod.setNbrPcEmbPtProd(rs.getInt("nbrPcEmbPtProd"));
                prod.setQteStockProd(rs.getInt("quantiteStockProd"));
                prod.setSeuilMaxProd(rs.getInt("seuilMaxProd"));
                prod.setSeuilMinProd(rs.getInt("seuilMinProd"));
                prod.setDateMajProd(rs.getTimestamp("dateMajProd"));
                prod.setEtatProd(rs.getString("etatProd"));
                prod.setDescriptionProd(rs.getString("descriptionProd"));
                //Objet liés
                int idEmbProd = rs.getInt("idEmballageProd");
                prod.setIdEmballageProd(new EmballageProduitDAO().trouverUn(idEmbProd));
                int idRynProd = rs.getInt("idRayonProd");
                prod.setIdRayonProd(new RayonDAO().trouverUn(idRynProd));

                listProd.add(prod);
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : ProduitDAO :: trouverTous \n  " + e.getMessage());
        }
        return listProd;
    }

    @Override
    public List<Produit> trouverPlusieurs3(Object valeur) {
        return null;
    }

    @Override
    public List<Produit> trouverPlusieurs4(Map<String, Object> critere) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Produit> trouverPlusieurs5(Map<String, Object> critere) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Produit> trouverPlusieurs6(Map<String, Object> critere) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Produit> trouverPlusieursParIntervalle(List<Produit> min, List<Produit> max) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Produit> trouverPlusieursParIntervalle2(List<Produit> min, List<Produit> max) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Produit> trouverPlusieursParIntervalle3(List<Produit> min, List<Produit> max) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Produit> trouverPlusieursParIntervalle(String champTri, boolean ascendant, int page, int taillePage) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Produit> trouverPlusieursParTri(String champTri, boolean ascendant) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public List<Produit> rechercherParNomEtPagination(String nomRecherche, int page, int taillePage) {
        List<Produit> listProd = new ArrayList<>();
        int offset = (page - 1) * taillePage;

        // Protection minimale : on remplace les apostrophes par des doubles apostrophes
        // pour éviter de casser la requête SQL si l'utilisateur saisit un nom avec '
        String nomFiltre = nomRecherche.replace("'", "''");

        try {
            // Construction de la requête avec la clause LIKE
            String requete = "SELECT idProd, nomProd, nomEmbPtProd, nbrPcEmbPtProd, quantiteStockProd, "
                    + "seuilMaxProd, seuilMinProd, dateMajProd, etatProd, descriptionProd, idEmballageProd, idRayonProd "
                    + "FROM produit "
                    + "WHERE etatProd = 'Actif' AND nomProd LIKE '%" + nomFiltre + "%' "
                    + "ORDER BY nomProd ASC "
                    + "LIMIT " + taillePage + " OFFSET " + offset;
            System.out.println("rechercherParNomEtPaginationProd"+requete);
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();

            ResultSet rs = con.executeurdeRequeteSelect(requete);

            while (rs.next()) {
                Produit prod = new Produit();
                prod.setIdProd(rs.getLong("idProd"));
                prod.setNomProd(rs.getString("nomProd"));
                prod.setNomEmbPtProd(rs.getString("nomEmbPtProd"));
                prod.setNbrPcEmbPtProd(rs.getInt("nbrPcEmbPtProd"));
                prod.setQteStockProd(rs.getInt("quantiteStockProd"));
                prod.setSeuilMaxProd(rs.getInt("seuilMaxProd"));
                prod.setSeuilMinProd(rs.getInt("seuilMinProd"));
                prod.setDateMajProd(rs.getTimestamp("dateMajProd"));
                prod.setEtatProd(rs.getString("etatProd"));
                prod.setDescriptionProd(rs.getString("descriptionProd"));

                // Récupération des objets liés via les autres DAO
                int idEmbProd = rs.getInt("idEmballageProd");
                prod.setIdEmballageProd(new EmballageProduitDAO().trouverUn(idEmbProd));

                int idRynProd = rs.getInt("idRayonProd");
                prod.setIdRayonProd(new RayonDAO().trouverUn(idRynProd));

                listProd.add(prod);
            }

            rs.close();
            con.fermetureConnexion();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    "Erreur dans ProduitDAO :: rechercherParNomEtPagination\n" + e.getMessage());
        }
        return listProd;
    }
//

    @Override
    public List<Produit> trouverPlusieursParPagination(int page, int taillePage) {
        List<Produit> listProd = new ArrayList<>();

        int offset = (page - 1) * taillePage;

        try {

            String requete = "SELECT idProd, nomProd, nomEmbPtProd, nbrPcEmbPtProd, quantiteStockProd, seuilMaxProd, seuilMinProd, dateMajProd, etatProd, descriptionProd, idEmballageProd, idRayonProd "
                    + "FROM produit WHERE etatProd = 'Actif'  ORDER BY nomProd ASC LIMIT " + taillePage + " OFFSET " + offset;

            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();

            ResultSet rs = con.executeurdeRequeteSelect(requete);

            while (rs.next()) {

                Produit prod = new Produit();

                prod.setIdProd(rs.getLong("idProd"));
                prod.setNomProd(rs.getString("nomProd"));
                prod.setNomEmbPtProd(rs.getString("nomEmbPtProd"));
                prod.setNbrPcEmbPtProd(rs.getInt("nbrPcEmbPtProd"));
                prod.setQteStockProd(rs.getInt("quantiteStockProd"));
                prod.setSeuilMaxProd(rs.getInt("seuilMaxProd"));
                prod.setSeuilMinProd(rs.getInt("seuilMinProd"));
                prod.setDateMajProd(rs.getTimestamp("dateMajProd"));
                prod.setEtatProd(rs.getString("etatProd"));
                prod.setDescriptionProd(rs.getString("descriptionProd"));

                // Objets liés
                int idEmbProd = rs.getInt("idEmballageProd");
                prod.setIdEmballageProd(new EmballageProduitDAO().trouverUn(idEmbProd));

                int idRynProd = rs.getInt("idRayonProd");
                prod.setIdRayonProd(new RayonDAO().trouverUn(idRynProd));

                listProd.add(prod);
            }

            rs.close();
            con.fermetureConnexion();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    "Erreur dans ProduitDAO :: trouverPlusieursParPagination\n" + e.getMessage());
        }

        return listProd;
    }
//
//AVEC PREPARSTEMENT============================================================================

    public int inserer2(Produit entite, String cheminFichier) {
        // On reçoit le cheminFichier depuis l'interface ou le service
        int resultat = 0;
        String url = "jdbc:mysql://localhost:3306/gestion_medicaments_bd";
        String login = "root";
        String pwd = "";

        try {
            // 1. Récupération des IDs des objets liés
            int idEmb = entite.getIdEmballageProd().getIdEmb();
            int idRyn = entite.getIdRayonProd().getIdRyn();
            String dateString = DateTraitement.dateToStringDdMmYyyyHhMmSs(entite.getDateMajProd());
            // 2. Connexion
            Connection con = DriverManager.getConnection(url, login, pwd);

            // 3. Préparation de la requête
            String requete = "INSERT INTO produit (idProd, nomProd, nomEmbPtProd, nbrPcEmbPtProd, quantiteStockProd, seuilMaxProd, seuilMinProd, dateMajProd, etatProd, descriptionProd, idEmballageProd, idRayonProd, imageProd) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement prep = con.prepareStatement(requete);

            // 4. Traitement de l'image (C'est ici que le DAO transforme le fichier en flux binaire)
            File f = new File(cheminFichier);
            FileInputStream stream = new FileInputStream(f);

            // 5. Remplissage des paramètres (Attention à bien mapper chaque champ)
            prep.setLong(1, entite.getIdProd());
            prep.setString(2, entite.getNomProd());
            prep.setString(3, entite.getNomEmbPtProd());    // Nom emballage petit
            prep.setInt(4, entite.getNbrPcEmbPtProd());     // Nombre de pièces
            prep.setInt(5, entite.getQteStockProd());
            prep.setDouble(6, entite.getSeuilMaxProd());
            prep.setDouble(7, entite.getSeuilMinProd());
            prep.setString(8, dateString);     // Date (ou .setDate si c'est un type Date)
            prep.setString(9, entite.getEtatProd());
            prep.setString(10, entite.getDescriptionProd());
            prep.setInt(11, idEmb);
            prep.setInt(12, idRyn);

            // C'est ici que l'image est injectée dans la colonne BLOB
            prep.setBinaryStream(13, stream, (int) f.length());

            // 6. Exécution
            resultat = prep.executeUpdate();

            // Fermeture des ressources
            stream.close();
            prep.close();
            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : ProduitDAO :: inserer avec image \n " + e.getMessage());
        }
        return resultat;
    }

    public static Image selectImageFixed(Object cleO) {
        Image img = null;
        String req = "SELECT imageProd FROM produit WHERE idProd = ?";

        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/gestion_medicaments_bd", "root", ""); PreparedStatement prep = con.prepareStatement(req)) {

            prep.setObject(1, cleO);
            try (ResultSet rs = prep.executeQuery()) {
                if (rs.next()) {
                    Blob blob = rs.getBlob("imageProd");
                    if (blob != null && blob.length() > 0) {
                        img = ImageIO.read(blob.getBinaryStream());
                    }
                }
            }
        } catch (Exception e) {
            System.err.println("DAO Image Error: " + e.getMessage());
        }
        return img; // Retourne null si pas d'image, sans faire planter l'appli
    }

    //
    public int modifier2(Produit entite, String cheminFichier) {
        // On reçoit le cheminFichier depuis l'interface ou le service
        int resultat = 0;
        String url = "jdbc:mysql://localhost:3306/gestion_medicaments_bd";
        String login = "root";
        String pwd = "";

        try {
            // 1. Récupération des IDs des objets liés
            int idEmb = entite.getIdEmballageProd().getIdEmb();
            int idRyn = entite.getIdRayonProd().getIdRyn();
            String dateString = DateTraitement.dateToStringDdMmYyyyHhMmSs(entite.getDateMajProd());

            // 2. Connexion
            Connection con = DriverManager.getConnection(url, login, pwd);

            // 3. Préparation de la requête (UPDATE au lieu de INSERT)
            // On met à jour les colonnes et on filtre par idProd à la fin
            String requete = "UPDATE produit SET nomProd=?, nomEmbPtProd=?, nbrPcEmbPtProd=?, "
                    + "quantiteStockProd=?, seuilMaxProd=?, seuilMinProd=?, dateMajProd=?, "
                    + "etatProd=?, descriptionProd=?, idEmballageProd=?, idRayonProd=?, imageProd=? "
                    + "WHERE idProd=?";

            PreparedStatement prep = con.prepareStatement(requete);

            // 4. Traitement de l'image
            File f = new File(cheminFichier);
            FileInputStream stream = new FileInputStream(f);

            // 5. Remplissage des paramètres (L'ordre doit suivre la requête UPDATE ci-dessus)
            prep.setString(1, entite.getNomProd());
            prep.setString(2, entite.getNomEmbPtProd());
            prep.setInt(3, entite.getNbrPcEmbPtProd());
            prep.setInt(4, entite.getQteStockProd());
            prep.setDouble(5, entite.getSeuilMaxProd());
            prep.setDouble(6, entite.getSeuilMinProd());
            prep.setString(7, dateString);
            prep.setString(8, entite.getEtatProd());
            prep.setString(9, entite.getDescriptionProd());
            prep.setInt(10, idEmb);
            prep.setInt(11, idRyn);

            // L'image est le 12ème paramètre
            prep.setBinaryStream(12, stream, (int) f.length());

            // L'ID pour le WHERE est le 13ème paramètre
            prep.setLong(13, entite.getIdProd());

            // 6. Exécution
            resultat = prep.executeUpdate();

            // Fermeture des ressources
            stream.close();
            prep.close();
            con.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : ProduitDAO :: modifier avec image \n " + e.getMessage());
        }
        return resultat;
    }
//

    public int compterProduitsActifs() {
        int total = 0;
        try {

            String requete = "SELECT COUNT(*) AS total FROM produit WHERE etatProd = 'Actif'";

            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();

            ResultSet rs = con.executeurdeRequeteSelect(requete);

            if (rs.next()) {
                total = rs.getInt("total");
            }

            rs.close();
            con.fermetureConnexion();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    "Erreur dans ProduitDAO :: compterProduitsActifs\n" + e.getMessage());
        }

        return total;
    }

    //Compter les produits en rupture de stock (Stock = 0)
    public int compterProduitsEnRupture() {
        int total = 0;
        try {
            String requete = "SELECT COUNT(*) AS total FROM produit WHERE quantiteStockProd = 0";
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);
            if (rs.next()) {
                total = rs.getInt("total");
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : ProduitDAO :: compterProduitsEnRupture \n " + e.getMessage());
        }
        return total;
    }

    //
    public int compterProduitsFaibleStock() {
        int total = 0;
        try {
            String requete = "SELECT COUNT(*) AS total FROM produit WHERE  etatProd = 'Actif' AND quantiteStockProd <= seuilMinProd AND quantiteStockProd <> 0";
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);
            if (rs.next()) {
                total = rs.getInt("total");
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : ProduitDAO :: compterProduitsFaibleStock \n " + e.getMessage());
        }
        return total;
    }
    // Compter les produits qui expirent dans 1 mois (30 jours)

    public int compterProduitsExpirentDansUnMois() {
        int total = 0;
        try {
            String requete = "SELECT COUNT(idLe) AS total FROM ligneentree WHERE dateExpirationProdLe BETWEEN CURRENT_DATE AND DATE_ADD(CURRENT_DATE, INTERVAL 30 DAY) AND quantiteMouvementLe <>0";
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);
            if (rs.next()) {
                total = rs.getInt("total");
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : ProduitDAO :: compterProduitsExpirentDansUnMois \n " + e.getMessage());
        }
        return total;
    }
    // Compter les produits expiré

    public int compterProduitsExpires() {
        int total = 0;
        try {
            String requete = "SELECT COUNT(DISTINCT idProduitLe) AS total  FROM ligneentree  WHERE dateExpirationProdLe < CURRENT_DATE  ";
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);
            if (rs.next()) {
                total = rs.getInt("total");
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : ProduitDAO :: compterProduitsExpires \n " + e.getMessage());
        }
        return total;
    }

    //=================================================================================================================
    public List<Produit> produitRuptureFiltre() {
        List<Produit> listProd = new ArrayList<>();
        try {
            String requete = " SELECT idProd, nomProd, nomEmbPtProd, nbrPcEmbPtProd, quantiteStockProd, seuilMaxProd, seuilMinProd, dateMajProd, etatProd, descriptionProd, idEmballageProd, idRayonProd "
                    + "FROM produit WHERE  etatProd = 'Actif' AND quantiteStockProd = 0";

            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);
            while (rs.next()) {
                Produit prod = new Produit();
                prod.setIdProd(rs.getLong("idProd"));
                prod.setNomProd(rs.getString("nomProd"));
                prod.setNomEmbPtProd(rs.getString("nomEmbPtProd"));
                prod.setNbrPcEmbPtProd(rs.getInt("nbrPcEmbPtProd"));
                prod.setQteStockProd(rs.getInt("quantiteStockProd"));
                prod.setSeuilMaxProd(rs.getInt("seuilMaxProd"));
                prod.setSeuilMinProd(rs.getInt("seuilMinProd"));
                prod.setDateMajProd(rs.getTimestamp("dateMajProd"));
                prod.setEtatProd(rs.getString("etatProd"));
                prod.setDescriptionProd(rs.getString("descriptionProd"));

                // Objets liés
                int idEmbProd = rs.getInt("idEmballageProd");
                prod.setIdEmballageProd(new EmballageProduitDAO().trouverUn(idEmbProd));
                int idRynProd = rs.getInt("idRayonProd");
                prod.setIdRayonProd(new RayonDAO().trouverUn(idRynProd));

                listProd.add(prod);
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : ProduitDAO :: produitRuptureFiltre \n  " + e.getMessage());
        }
        return listProd;
    }

    public List<Produit> produitAtteintSeuilMinFiltre() {
        List<Produit> listProd = new ArrayList<>();
        try {
            String requete = " SELECT idProd, nomProd, nomEmbPtProd, nbrPcEmbPtProd, quantiteStockProd, seuilMaxProd, seuilMinProd, dateMajProd, etatProd, descriptionProd, idEmballageProd, idRayonProd "
                    + "FROM produit WHERE  etatProd = 'Actif' AND quantiteStockProd <= seuilMinProd AND quantiteStockProd <> 0";

            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);
            while (rs.next()) {
                Produit prod = new Produit();
                prod.setIdProd(rs.getLong("idProd"));
                prod.setNomProd(rs.getString("nomProd"));
                prod.setNomEmbPtProd(rs.getString("nomEmbPtProd"));
                prod.setNbrPcEmbPtProd(rs.getInt("nbrPcEmbPtProd"));
                prod.setQteStockProd(rs.getInt("quantiteStockProd"));
                prod.setSeuilMaxProd(rs.getInt("seuilMaxProd"));
                prod.setSeuilMinProd(rs.getInt("seuilMinProd"));
                prod.setDateMajProd(rs.getTimestamp("dateMajProd"));
                prod.setEtatProd(rs.getString("etatProd"));
                prod.setDescriptionProd(rs.getString("descriptionProd"));

                // Objets liés
                int idEmbProd = rs.getInt("idEmballageProd");
                prod.setIdEmballageProd(new EmballageProduitDAO().trouverUn(idEmbProd));
                int idRynProd = rs.getInt("idRayonProd");
                prod.setIdRayonProd(new RayonDAO().trouverUn(idRynProd));

                listProd.add(prod);
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : ProduitDAO :: produitAtteintSeuilMinFiltre \n  " + e.getMessage());
        }
        return listProd;
    }
}
