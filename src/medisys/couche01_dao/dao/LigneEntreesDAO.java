package medisys.couche01_dao.dao;

import medisys.couche01_dao.entites.LigneEntrees;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import medisys.couche01_dao.connexionDb.MaConnexionBD;

public class LigneEntreesDAO extends ModelDAO<LigneEntrees> {

    @Override
    public LigneEntrees inserer(LigneEntrees entite) {
        String sql = "INSERT INTO ligneentree (quantiteLe, quantiteMouvementLe, dateFabricationProdLe, dateExpirationProdLe, idMouvementLe, idProduitLe) VALUES ("
                + entite.getQteLe() + ", " + entite.getQteLeMouv() + ", "
                + entite.getDateFabProdEntree() + ", "
                + entite.getDateExpProdEntree() + ", " + entite.getIdMouvLe() + ", "
                + entite.getIdProdLe() + ")";

        MaConnexionBD bd = new MaConnexionBD();
        try {
            // Exécuter la requête et récupérer les clés générées

            long id = bd.executeInsertEtRecupererId(sql);

            if (id > 0) {
                entite.setIdLe(id);
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de l'insertion: " + e.getMessage());
        }
        return entite;
    }

    public List<LigneEntrees> trouverParProduit(long idProd) {
        List<LigneEntrees> lignes = new ArrayList<>();
        String sql = "SELECT * FROM ligneentree WHERE idProduitLe=" + idProd
                            + " ORDER BY dateExpirationProdLe ASC";

        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();
        try {
            ResultSet rs = bd.executeurdeRequeteSelect(sql);

            System.out.print("\n========================\n LES LIGNES ENTRES CORRESPONDANTES\n=====================\n" + idProd);
            
            while (rs.next()) {
                LigneEntrees le = new LigneEntrees();
                le = restructureObjet(rs);
                System.out.print("****** Id ****** \n");
                lignes.add(le);
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération des entrées: " + e.getMessage());
        }
        return lignes;
    }

    public void updateQuantite(long idLe, int qte) throws SQLException {

        System.out.print(" =========== ID LIGNE ENTREE A MODIFIER : " + idLe + ", QTE A SOUSTRAIRE : " + qte + "\n");

        String sql = "UPDATE ligneentree SET quantiteMouvementLe=" + qte + " WHERE idLe=" + idLe;
        MaConnexionBD bd = new MaConnexionBD();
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

    public LigneEntrees updateQuantiteMouvement(int idLe, int qte) {
        LigneEntrees le = null;

        // 1. Construction des requêtes (Simple concaténation comme tu l'utilises)
        String sqlUpdate = "UPDATE ligneentree SET quantiteMouvementLe=" + qte + " WHERE idLe=" + idLe;
        String sqlSelect = "SELECT * FROM ligneentree WHERE idLe=" + idLe;

        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();
        try {
            // 2. On lance l'update
            int nbLignesAffectees = bd.executeurdeRequeteUpdate(sqlUpdate);

            // 3. Si l'update a fonctionné, on récupère l'objet pour le renvoyer
            if (nbLignesAffectees > 0) {
                ResultSet rs = bd.executeurdeRequeteSelect(sqlSelect);
                if (rs != null && rs.next()) {
                    le = new LigneEntrees();
                    le.setIdLe(rs.getInt("idLe"));
                    le.setQteLe(rs.getInt("quantiteLe"));
                    // Ajoute ici tes autres colonnes si nécessaire
                }
            }
        } catch (Exception e) {
            System.err.println("❌ updateQuantiteMouvement(int idLe, int qte) :: Erreur updateQuantite: " + e.getMessage());
        } finally {
            bd.fermetureConnexion();
        }

        return le; // Renvoie l'objet complet ou null
    }

    @Override
    public LigneEntrees modifier(LigneEntrees entite) {
        String sql = "UPDATE ligne_entree SET qte_lgn_entree = " + entite.getQteLe() + ", qte_lgn_entree_mouv = "
                + entite.getQteLeMouv()
                + ", date_fab_prod_entree = " + formatDate(entite.getDateFabProdEntree()) + ", date_exp_prod_entree = "
                + formatDate(entite.getDateExpProdEntree())
                + " WHERE id_lgn_entree = " + entite.getIdLe();

        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();
        try {
            int rs = bd.executeurdeRequeteUpdate(sql);
        } catch (Exception e) {
            System.err.println("modifier(LigneEntrees entite) :: Erreur: " + e.getMessage());
        } finally {
            bd.fermetureConnexion();
        }
        return entite;
    }

    @Override
    public void supprimer(long id) {
    }

    @Override
    public LigneEntrees trouverUn(Object cle) {
        return null;
    }

    @Override
    public List<LigneEntrees> trouverPlusieurs() {
        List<LigneEntrees> list = new ArrayList<>();
        String sql = "SELECT le.*, p.nomProd, e.nomPmb FROM ligneentree le "
                + "LEFT JOIN produit p ON le.idProduitLe = p.idProd "
                + "LEFT JOIN emballageproduit e ON p.idEmballageProd = e.idEmb "
                + "ORDER BY le.idLe DESC";

        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();
        try {
            ResultSet rs = bd.executeurdeRequeteSelect(sql);

            while (rs.next()) {
                list.add(restructureObjet(rs));
            }
        } catch (SQLException e) {
            System.err.println("trouverPlusieurs() :: Erreur lors de la récupération des entrées: " + e.getMessage());
        }
        return list;
    }

    private LigneEntrees restructureObjet(ResultSet rs) throws SQLException {
        LigneEntrees le = new LigneEntrees();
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
        le.setIdProdLe(rs.getLong("idProduitLe"));
        return le;
    }

    @Override
    public LigneEntrees inserer2(LigneEntrees entite) {
        return null;
    }

    @Override
    public LigneEntrees inserer3(LigneEntrees entite) {
        return null;
    }

    @Override
    public List<LigneEntrees> insererPlusieurs(List<LigneEntrees> entites) {
        return null;
    }

    @Override
    public List<LigneEntrees> insererPlusieurs2(List<LigneEntrees> entites) {
        return null;
    }

    @Override
    public List<LigneEntrees> insererPlusieurs3(List<LigneEntrees> entites) {
        return null;
    }

    @Override
    public List<LigneEntrees> trouverPlusieurs2() {
        return null;
    }

    @Override
    public List<LigneEntrees> trouverPlusieurs(Object valeur) {
        return null;
    }

    @Override
    public List<LigneEntrees> trouverPlusieurs2(Object valeur) {
        return null;
    }

    @Override
    public List<LigneEntrees> trouverPlusieurs3(Object valeur) {
        return null;
    }

    @Override
    public List<LigneEntrees> trouverPlusieurs4(Map<String, Object> critere) {
        return null;
    }

    @Override
    public List<LigneEntrees> trouverPlusieurs5(Map<String, Object> critere) {
        return null;
    }

    @Override
    public List<LigneEntrees> trouverPlusieurs6(Map<String, Object> critere) {
        return null;
    }

    @Override
    public List<LigneEntrees> trouverPlusieursParIntervalle(List<LigneEntrees> minList, List<LigneEntrees> maxList) {
        return null;
    }

    @Override
    public List<LigneEntrees> trouverPlusieursParIntervalle2(List<LigneEntrees> min, List<LigneEntrees> max) {
        return null;
    }

    @Override
    public List<LigneEntrees> trouverPlusieursParIntervalle3(List<LigneEntrees> min, List<LigneEntrees> max) {
        return null;
    }

    @Override
    public List<LigneEntrees> trouverPlusieursParIntervalle(String champTri, boolean ascendant, int page, int taillePage) {
        return null;
    }

    @Override
    public List<LigneEntrees> trouverPlusieursParTri(String champTri, boolean asc) {
        return null;
    }

    @Override
    public List<LigneEntrees> trouverPlusieursParPagination(int page, int taille) {
        return null;
    }

    @Override
    public void supprimerPlusieurs3(LigneEntrees entite) {
    }

    @Override
    public LigneEntrees modifier2(LigneEntrees entite) {
        return null;
    }

    @Override
    public LigneEntrees modifier3(LigneEntrees nouveau, LigneEntrees ancien) {
        return null;
    }

    @Override
    public LigneEntrees modifier4(LigneEntrees nouveau, LigneEntrees ancien) {
        return null;
    }

    @Override
    public LigneEntrees modifier5(LigneEntrees entite, Object cle) {
        return null;
    }

    @Override
    public LigneEntrees modifier6(LigneEntrees entite, Object cle) {
        return null;
    }

    @Override
    public List<LigneEntrees> modifierPlusieurs(List<LigneEntrees> entites) {
        return null;
    }

    @Override
    public List<LigneEntrees> modifierPlusieurs2(List<LigneEntrees> entites) {
        return null;
    }

    @Override
    public List<LigneEntrees> modifierPlusieurs3(List<LigneEntrees> entites, Object[][] cle) {
        return null;
    }

    @Override
    public List<LigneEntrees> modifierPlusieurs4(List<LigneEntrees> entites, Object[][] cle) {
        return null;
    }

    @Override
    public LigneEntrees modifierPartielle(Object cle, Map<String, Object> champs) {
        return null;
    }

    @Override
    public LigneEntrees modifierPartielle2(Object cle, Map<String, Object> champs) {
        return null;
    }

    @Override
    public LigneEntrees modifierPartielle3(Object cle, Map<String, Object> champs) {
        return null;
    }

    @Override
    public void supprimer(LigneEntrees entite) {
    }

    @Override
    public void supprimer2(LigneEntrees entite) {
    }

    @Override
    public void supprimer3(LigneEntrees entite) {
    }

    @Override
    public void supprimer4(Object cle) {
    }

    @Override
    public void supprimer5(Object cle) {
    }

    @Override
    public void supprimerPlusieurs(LigneEntrees entite) {
    }

    @Override
    public void supprimerPlusieurs2(LigneEntrees entite) {
    }

    @Override
    public void supprimerPlusieursParCritere(Map<String, Object> criteres) {
    }

    @Override
    public void supprimerPlusieursParCritere2(Map<String, Object> criteres) {
    }

    @Override
    public void supprimerPlusieursParCritere3(Map<String, Object> criteres) {
    }

    @Override
    public void supprimerPlusieursParPlusieursCritere(Map<String, Object> criteres) {
    }

    @Override
    public void supprimerPlusieursParPlusieursCritere2(Map<String, Object> criteres) {
    }

    @Override
    public void supprimerPlusieursParPlusieursCritere3(Map<String, Object> criteres) {
    }

    @Override
    public void supprimerParIntervalle(Object min, Object max) {
    }

    @Override
    public void supprimerParIntervalle2(Object min, Object max) {
    }

    @Override
    public void supprimerParIntervalle3(Object min, Object max) {
    }

    @Override
    public List<LigneEntrees> rechercherParChamp(String champ, Object valeur) {
        return null;
    }

    @Override
    public List<LigneEntrees> rechercherAvecFiltres(Map<String, Object> criteres) {
        return null;
    }

    @Override
    public List<LigneEntrees> rechercherAvecFiltres(Map<String, Object> criteres, int debut, int nombre) {
        return null;
    }

    @Override
    public LigneEntrees trouverUn2(Object cle) {
        return null;
    }

    @Override
    public LigneEntrees trouverUn3(Object cle) {
        return null;
    }
}
