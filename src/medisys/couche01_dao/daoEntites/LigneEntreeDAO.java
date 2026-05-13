/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche01_dao.daoEntites;

import medisys.couche01_dao.entite.LigneEntree;
import medisys.couche01_dao.modeleOperationBd.DaoModel;
import medisys.couche02_service.autreService.*;
import java.util.List;
import java.util.Map;
import javax.swing.JOptionPane;
import java.sql.*;
import java.util.ArrayList;
import medisys.couche01_dao.connexionDb.MaConnexionBD;
import medisys.couche01_dao.entite.Produit;

/**
 *
 * @author HP ELITEBOOK
 */
public class LigneEntreeDAO extends DaoModel<LigneEntree> {

    @Override
    public LigneEntree inserer(LigneEntree entite) {
        LigneEntree lgnEtrO = new LigneEntree();
        try {
            String dateExpirationString = DateTraitement.dateToStringDdMmYyyy(entite.getDateExpProdEntree());
            String dateFabricationString = DateTraitement.dateToStringDdMmYyyy(entite.getDateFabProdEntree());
            long idProdLe = entite.getIdProduitLgnEntree().getIdProd();
            long idMouvLe = entite.getIdMouvementLgnEntree().getIdMouv();
            //
            String requete = "INSERT INTO ligneentree (quantiteLe, quantiteMouvementLe, dateFabricationProdLe, dateExpirationProdLe, idMouvementLe, idProduitLe) "
                    + "VALUES ('" + entite.getQteLgnEntree() + "','" + entite.getQteLgnEntreeMouv() + "','" + dateFabricationString + "','" + dateExpirationString + "','" + idMouvLe + "' ,'" + idProdLe + "')";

            System.out.println("Requete : " + requete);

            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            int rs = con.executeurdeRequeteUpdate(requete);
            if (rs > 0) {
                lgnEtrO = entite;
            } else {
                lgnEtrO = null;
            }
            con.fermetureConnexion();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : LigneEntreeDAO :: inserer \n  " + e.getMessage());
        }
        return lgnEtrO;
    }

    public List<medisys.couche01_dao.entites.LigneEntrees> trouverParProduit(long idProd) {
        List<medisys.couche01_dao.entites.LigneEntrees> lignes = new ArrayList<>();
        String sql = "SELECT * FROM ligneentree WHERE idProduitLe=" + idProd
                + " ORDER BY dateExpirationProdLe ASC";

        medisys.couche01_dao.connexionDb.MaConnexionBD bd = new medisys.couche01_dao.connexionDb.MaConnexionBD();
        bd.ouvrirConnexion();
        try {
            ResultSet rs = bd.executeurdeRequeteSelect(sql);

            System.out.print("\n========================\n LES LIGNES ENTRES CORRESPONDANTES\n=====================\n" + idProd);

            while (rs.next()) {
                medisys.couche01_dao.entites.LigneEntrees le = new medisys.couche01_dao.entites.LigneEntrees();
                le = restructureObjet(rs);
                System.out.print("****** Id ****** \n");
                lignes.add(le);
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération des entrées: " + e.getMessage());
        }
        return lignes;
    }

    @Override
    public LigneEntree inserer2(LigneEntree entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public LigneEntree inserer3(LigneEntree entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<LigneEntree> insererPlusieurs(List<LigneEntree> ObjInsList) {

        List<LigneEntree> lignesInserees = new ArrayList<>();

        try {
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();

            for (LigneEntree entite : ObjInsList) {

                String dateExpirationString = DateTraitement.dateToStringDdMmYyyy(entite.getDateExpProdEntree());
                String dateFabricationString = DateTraitement.dateToStringDdMmYyyy(entite.getDateFabProdEntree());

                long idProdLe = entite.getIdProduitLgnEntree().getIdProd();
                long idMouvLe = entite.getIdMouvementLgnEntree().getIdMouv();

                String requete = "INSERT INTO ligneentree (quantiteLe, quantiteMouvementLe, dateFabricationProdLe, dateExpirationProdLe, idMouvementLe, idProduitLe) "
                        + "VALUES ('" + entite.getQteLgnEntree() + "','" + entite.getQteLgnEntreeMouv() + "','" + dateFabricationString + "','" + dateExpirationString + "','" + idMouvLe + "','" + idProdLe + "')";

                System.out.println("Requete : " + requete);

                int rs = con.executeurdeRequeteUpdate(requete);

                if (rs > 0) {
                    lignesInserees.add(entite);
                }
            }
            con.fermetureConnexion();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : LigneEntreeDAO :: insererPlusieurs\n" + e.getMessage()
            );
        }
        return lignesInserees;
    }

    @Override
    public List<LigneEntree> insererPlusieurs2(List<LigneEntree> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<LigneEntree> insererPlusieurs3(List<LigneEntree> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public LigneEntree modifier(LigneEntree entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public LigneEntree modifier2(LigneEntree entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public LigneEntree modifier3(LigneEntree nouveau, LigneEntree ancien) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public LigneEntree modifier4(LigneEntree nouveau, LigneEntree ancien) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public LigneEntree modifier5(LigneEntree entite, Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public LigneEntree modifier6(LigneEntree entite, Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<LigneEntree> modifierPlusieurs(List<LigneEntree> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<LigneEntree> modifierPlusieurs2(List<LigneEntree> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<LigneEntree> modifierPlusieurs3(List<LigneEntree> entites, Object[][] cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<LigneEntree> modifierPlusieurs4(List<LigneEntree> entites, Object[][] cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public LigneEntree modifierPartielle(Object cle, Map<String, Object> champs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public LigneEntree modifierPartielle2(Object cle, Map<String, Object> champs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public LigneEntree modifierPartielle3(Object cle, Map<String, Object> champs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public LigneEntree supprimer(LigneEntree entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public LigneEntree upprimer2(LigneEntree entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public LigneEntree supprimer3(LigneEntree entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public LigneEntree supprimer4(Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public LigneEntree supprimer5(Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieurs(LigneEntree entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieurs2(LigneEntree entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieurs3(LigneEntree entite) {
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
    public List<LigneEntree> rechercherParChamp(String champ, Object valeur) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<LigneEntree> rechercherAvecFiltres(Map<String, Object> criteres) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<LigneEntree> rechercherAvecFiltres(Map<String, Object> criteres, int debut, int nombre) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<LigneEntree> rechercherParRequete(String requete, Object... parametres) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public LigneEntree trouverUn(Object cle) {
        LigneEntree lgnEtrO = new LigneEntree();
        try {
            String requete = "";
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);
            while (rs.next()) {
                lgnEtrO.setIdLgnEntree(rs.getLong("idLe"));
                lgnEtrO.setQteLgnEntree(rs.getInt("quantiteLe"));
                lgnEtrO.setQteLgnEntreeMouv(rs.getInt("quantiteMouvementLe"));
                lgnEtrO.setDateFabProdEntree(rs.getDate("dateFabricationProdLe"));
                lgnEtrO.setDateExpProdEntree(rs.getDate("dateExpirationProdLe"));
                //
                long idProdLe = rs.getLong("idProduitLe");
                long idMouvLe = rs.getLong("idMouvementLe");
                //
                lgnEtrO.setIdMouvementLgnEntree(new MouvementDAO().trouverUn(idMouvLe));
                lgnEtrO.setIdProduitLgnEntree(new ProduitDAO().trouverUn(idProdLe));
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : LigneEntreeDAO :: trouverUn \n  " + e.getMessage());
        }
        return lgnEtrO;
    }

    @Override
    public LigneEntree trouverUn2(Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public LigneEntree trouverUn3(Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void updateQuantite(long idLe, int qte) throws SQLException {

        System.out.print(" =========== ID LIGNE ENTREE A MODIFIER : " + idLe + ", QTE A SOUSTRAIRE : " + qte + "\n");

        String sql = "UPDATE ligneentree SET quantiteMouvementLe=" + qte + " WHERE idLe=" + idLe;
        medisys.couche01_dao.connexionDb.MaConnexionBD bd = new medisys.couche01_dao.connexionDb.MaConnexionBD();
        bd.ouvrirConnexion();
        try {
            int rs = bd.executeurdeRequeteUpdate(sql);
        } catch (Exception e) {
            System.err.println("Erreur: " + e.getMessage());
        } finally {
            bd.fermetureConnexion();
        }

    }
//    }

    @Override
    public List<LigneEntree> trouverTous() {
        //
        List<LigneEntree> listLe = new ArrayList<>();
        //
        try {
            String requete = "SELECT idLe, quantiteLe , quantiteMouvementLe, dateFabricationProdLe, dateExpirationProdLe, idMouvementLe, idProduitLe "
                    + "FROM  ligneentree";
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);
            //
            while (rs.next()) {
                LigneEntree leO = new LigneEntree();
                //
                leO.setIdLgnEntree(rs.getLong("idLe"));
                leO.setQteLgnEntree(rs.getInt("quantiteLe"));
                leO.setQteLgnEntreeMouv(rs.getInt("quantiteMouvementLe"));
                leO.setDateFabProdEntree(rs.getDate("dateFabricationProdLe"));
                leO.setDateExpProdEntree(rs.getDate("dateExpirationProdLe"));
                //
                long idMouv = rs.getLong("idMouvementLe");
                long idProd = rs.getLong("idProduitLe");
                //
                leO.setIdMouvementLgnEntree(new MouvementDAO().trouverUn(idMouv));
                leO.setIdProduitLgnEntree(new ProduitDAO().trouverUn(idProd));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : LigneEntreeDAO :: trouverTous \n  " + e.getMessage());
        }
        return listLe;
    }

    @Override
    public List<LigneEntree> trouverTous2() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<LigneEntree> trouverPlusieurs(Object cleObj) {
        List<LigneEntree> ligneEntreesList = new ArrayList<>();
        try {
            String req = "SELECT idLe, quantiteLe, quantiteMouvementLe, dateFabricationProdLe, dateExpirationProdLe, idMouvementLe, idProduitLe "
                    + "FROM ligneentree WHERE idMouvementLe = " + cleObj;
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(req);
            while (rs.next()) {
                LigneEntree ligneEtrO = new LigneEntree();

                ligneEtrO.setIdLgnEntree(rs.getLong("idLe"));
                ligneEtrO.setQteLgnEntree(rs.getInt("quantiteLe"));
                ligneEtrO.setQteLgnEntreeMouv(rs.getInt("quantiteMouvementLe"));
                ligneEtrO.setDateFabProdEntree(rs.getDate("dateFabricationProdLe"));
                ligneEtrO.setDateExpProdEntree(rs.getDate("dateExpirationProdLe"));
                //Objet liés
                long idProd = rs.getLong("idProduitLe");
                long idMouv = rs.getLong("idMouvementLe");
                ligneEtrO.setIdMouvementLgnEntree(new MouvementDAO().trouverUn(idMouv));
                ligneEtrO.setIdProduitLgnEntree(new ProduitDAO().trouverUn(idProd));
                //
                ligneEntreesList.add(ligneEtrO);
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : LigneEntreeDAO :: trouverPlusieurs\n" + e.getMessage());
        }
        return ligneEntreesList;
    }

    private medisys.couche01_dao.entites.LigneEntrees restructureObjet(ResultSet rs) throws SQLException {
        medisys.couche01_dao.entites.LigneEntrees le = new medisys.couche01_dao.entites.LigneEntrees();
        le.setIdLe(rs.getLong("idLe"));
        le.setQteLe(rs.getInt("quantiteLe"));
        le.setQteLeMouv(rs.getInt("quantiteMouvementLe"));
        Date d = rs.getDate("dateFabricationProdLe");
        if (d != null) {
            le.setDateFabProdEntree(d.toLocalDate());
        }
        d = rs.getDate("dateExpirationProdLe");
        if (d != null) {
            le.setDateExpProdEntree(d.toLocalDate());
        }
        le.setIdMouvLe(rs.getLong("idMouvementLe"));
        le.setIdProdLe(rs.getInt("idProduitLe"));
        return le;
    }

    @Override
    public List<LigneEntree> trouverPlusieurs2(Object valeur) {
        List<LigneEntree> ligneEntreesList = new ArrayList<>();
        try {
            String req = "SELECT idLe, quantiteLe, quantiteMouvementLe, dateFabricationProdLe, dateExpirationProdLe, idMouvementLe, idProduitLe "
                    + "FROM ligneentree WHERE  idProduitLe= " + valeur;
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(req);
            while (rs.next()) {
                LigneEntree ligneEtrO = new LigneEntree();

                ligneEtrO.setIdLgnEntree(rs.getLong("idLe"));
                ligneEtrO.setQteLgnEntree(rs.getInt("quantiteLe"));
                ligneEtrO.setQteLgnEntreeMouv(rs.getInt("quantiteMouvementLe"));
                ligneEtrO.setDateFabProdEntree(rs.getDate("dateFabricationProdLe"));
                ligneEtrO.setDateExpProdEntree(rs.getDate("dateExpirationProdLe"));
                //Objet liés
                long idProd = rs.getLong("idProduitLe");
                long idMouv = rs.getLong("idMouvementLe");
                ligneEtrO.setIdMouvementLgnEntree(new MouvementDAO().trouverUn(idMouv));
                ligneEtrO.setIdProduitLgnEntree(new ProduitDAO().trouverUn(idProd));
                //
                ligneEntreesList.add(ligneEtrO);
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : LigneEntreeDAO :: trouverPlusieurs2\n" + e.getMessage());
        }
        return ligneEntreesList;
    }

    @Override
    public List<LigneEntree> trouverPlusieurs3(Object valeur) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<LigneEntree> trouverPlusieurs4(Map<String, Object> critere) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<LigneEntree> trouverPlusieurs5(Map<String, Object> critere) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<LigneEntree> trouverPlusieurs6(Map<String, Object> critere) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<LigneEntree> trouverPlusieursParIntervalle(List<LigneEntree> min, List<LigneEntree> max) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<LigneEntree> trouverPlusieursParIntervalle2(List<LigneEntree> min, List<LigneEntree> max) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<LigneEntree> trouverPlusieursParIntervalle3(List<LigneEntree> min, List<LigneEntree> max) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<LigneEntree> trouverPlusieursParIntervalle(String champTri, boolean ascendant, int page, int taillePage) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<LigneEntree> trouverPlusieursParTri(String champTri, boolean ascendant) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<LigneEntree> trouverPlusieursParPagination(int page, int taillePage) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    //=================================================================
    public List<LigneEntree> produitExpireFiltre() {
        List<LigneEntree> leList = new ArrayList<>();
        try {
            String requete = "SELECT idLe, quantiteLe, quantiteMouvementLe, dateFabricationProdLe, dateExpirationProdLe, idMouvementLe, idProduitLe FROM ligneentree "
                    + "WHERE dateExpirationProdLe < CURRENT_DATE AND quantiteMouvementLe <>0";
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);
            while (rs.next()) {
                LigneEntree leO = new LigneEntree();
                //
                leO.setIdLgnEntree(rs.getLong("idLe"));
                leO.setQteLgnEntree(rs.getInt("quantiteLe"));
                leO.setQteLgnEntreeMouv(rs.getInt("quantiteMouvementLe"));
                leO.setDateFabProdEntree(rs.getDate("dateFabricationProdLe"));
                leO.setDateExpProdEntree(rs.getDate("dateExpirationProdLe"));
                //
                long idMouv = rs.getLong("idMouvementLe");
                long idProd = rs.getLong("idProduitLe");
                //

                leO.setIdProduitLgnEntree(new ProduitDAO().trouverUn(idProd));
                leO.setIdMouvementLgnEntree(new MouvementDAO().trouverUn(idMouv));
                //
                leList.add(leO);

            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : LigneEntreeDAO :: produitExpireFiltre \n  " + e.getMessage());
        }
        return leList;
    }

    public List<LigneEntree> produitExpireBientotFiltre() {
        List<LigneEntree> leList = new ArrayList<>();
        try {
            String requete = "SELECT idLe, quantiteLe, quantiteMouvementLe, dateFabricationProdLe, dateExpirationProdLe, idMouvementLe, idProduitLe FROM ligneentree "
                    + "WHERE dateExpirationProdLe BETWEEN CURRENT_DATE  AND DATE_ADD(CURRENT_DATE, INTERVAL 30 DAY) AND quantiteMouvementLe <>0 ";
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);
            while (rs.next()) {
                LigneEntree leO = new LigneEntree();
                //
                leO.setIdLgnEntree(rs.getLong("idLe"));
                leO.setQteLgnEntree(rs.getInt("quantiteLe"));
                leO.setQteLgnEntreeMouv(rs.getInt("quantiteMouvementLe"));
                leO.setDateFabProdEntree(rs.getDate("dateFabricationProdLe"));
                leO.setDateExpProdEntree(rs.getDate("dateExpirationProdLe"));
                //
                long idMouv = rs.getLong("idMouvementLe");
                long idProd = rs.getLong("idProduitLe");
                //
                leO.setIdMouvementLgnEntree(new MouvementDAO().trouverUn(idMouv));
                leO.setIdProduitLgnEntree(new ProduitDAO().trouverUn(idProd));
                //
                leList.add(leO);

            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : LigneEntreeDAO :: produitExpireBientotFiltre \n  " + e.getMessage());
        }
        return leList;
    }
    //
     public List<LigneEntree> produitExpireEtBientotFiltre() {
        List<LigneEntree> leList = new ArrayList<>();
        try {
            String requete = "SELECT idLe, quantiteLe, quantiteMouvementLe, dateFabricationProdLe, dateExpirationProdLe, idMouvementLe, idProduitLe FROM ligneentree "
                    + "WHERE dateExpirationProdLe < CURRENT_DATE AND dateExpirationProdLe BETWEEN CURRENT_DATE  AND DATE_ADD(CURRENT_DATE, INTERVAL 30 DAY)  AND quantiteMouvementLe <>0";
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);
            while (rs.next()) {
                LigneEntree leO = new LigneEntree();
                //
                leO.setIdLgnEntree(rs.getLong("idLe"));
                leO.setQteLgnEntree(rs.getInt("quantiteLe"));
                leO.setQteLgnEntreeMouv(rs.getInt("quantiteMouvementLe"));
                leO.setDateFabProdEntree(rs.getDate("dateFabricationProdLe"));
                leO.setDateExpProdEntree(rs.getDate("dateExpirationProdLe"));
                //
                long idMouv = rs.getLong("idMouvementLe");
                long idProd = rs.getLong("idProduitLe");
                //

                leO.setIdProduitLgnEntree(new ProduitDAO().trouverUn(idProd));
                leO.setIdMouvementLgnEntree(new MouvementDAO().trouverUn(idMouv));
                //
                leList.add(leO);

            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : LigneEntreeDAO :: produitExpireFiltre \n  " + e.getMessage());
        }
        return leList;
    }
}
