package medisys.couche01_dao.dao;

import medisys.couche01_dao.entites.LigneSorties;
import medisys.couche01_dao.connexionDb.MaConnexionBD;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import medisys.couche01_dao.entites.IndicationsMed;

public class LigneSortiesDAO extends ModelDAO<LigneSorties> {

    private LigneSorties ls = new LigneSorties();

    @Override
    public LigneSorties inserer(LigneSorties entite) {
        String dateFab = (entite.getDateFabProdSortie() == null) ? "NULL" : "'" + entite.getDateFabProdSortie() + "'";
        String dateExp = (entite.getDateExpProdSortie() == null) ? "NULL" : "'" + entite.getDateExpProdSortie() + "'";

        String sql = "INSERT INTO lignesortie (dateFabricationProdLs, dateExpirationProdLs, idMouvementLs, idProduitLs, quantiteLs) "
                + "VALUES ("
                + dateFab + ", "
                + dateExp + ", "
                + entite.getIdMouvLs() + ", "
                + entite.getIdProdLs() + ", "
                + entite.getQteLs()
                + ")";

        // Utilisation du try-with-resources pour une gestion propre de la mémoire
        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();
        try {
            // Exécution et récupération de l'ID généré
            long id = bd.executeInsertEtRecupererId(sql);

            if (id > 0) {
                entite.setIdLs(id);
            }
        } catch (Exception e) { // Exception large au cas où MaConnexionBD lève autre chose
            System.err.println("inserer(LigneSorties entite) :: Erreur d'insertion [LigneSortie]: " + e.getMessage());
            // Optionnel : relancer une exception métier ici
        } finally {
            bd.fermetureConnexion();
        }

        return entite;
    }

    public List<LigneSorties> trouverDetailsOrdPourValider(long id) {
        List<LigneSorties> ordonnance = new ArrayList<>();
        
        String sql = "SELECT ls.*, ls.idProduitLs, pr.idProd, pr.nomProd, pr.nomEmbPtProd "
                + "FROM mouvement m "
                + "INNER JOIN lignesortie ls ON ls.idMouvementLs = m.idMouv "
                + "INNER JOIN produit pr ON ls.idProduitLs = pr.idProd "
                + "WHERE m.etatMouv = 'attente' "
                + "AND m.initiateurMouv = 'medecin' "
                + "AND ls.dateExpirationProdLs = '1900-01-01' "
                + "AND ls.dateFabricationProdLs = '1900-01-01' "
                + "AND m.idMouv = " + String.valueOf(id);

        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        try {
            ResultSet rs = bd.executeurdeRequeteSelect(sql);
            if (rs != null) {
                int index = 1;

                while (rs.next()) {

                    LigneSorties ls = restructureObjet(rs);

                    ordonnance.add(ls);
                }
            }
        } catch (SQLException e) {
            System.err.println("trouverDetailsOrdPourValider(long id) :: Erreur lors de la récupération des donnees : " + e.getMessage());
        } finally {
            bd.fermetureConnexion();
        }
        return ordonnance;
    }

    public Object[][] trouverPlusieursLigneSortieOrdonnance(int id) {
        // 1. Utiliser une liste de tableaux d'objets (indispensable pour Object[][])
        List<Object[]> rows = new ArrayList<>();

        String sql = "SELECT pr.idProd, pr.nomProd, ls.quantiteLs, emb.nomEmb, im.* "
                + "FROM mouvement m "
                + "INNER JOIN personne p ON p.idPers = m.idPersonneMouv "
                + "INNER JOIN lignesortie ls ON ls.idMouvementLs = m.idMouv "
                + "INNER JOIN produit pr ON ls.idProduitLs = pr.idProd "
                + "INNER JOIN emballageproduit emb ON pr.idEmballageProd = emb.idEmb "
                // Nouvelle jointure pour lier l'indication à la ligne de sortie
                + "INNER JOIN indicationMed im ON im.idLigneSortieIm = ls.idLs "
                + "WHERE m.etatMouv = 'attente'"
                + "AND m.initiateurMouv = 'medecin' "
                + "AND m.idMouv = " + id;

        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        try {
            ResultSet rs = bd.executeurdeRequeteSelect(sql);
            if (rs != null) {
                int index = 1;
                while (rs.next()) {
                    // Ajout des données dans l'ordre de ta JTable
                    System.out.print("Indication : id" + rs.getInt("idIm"));
                    rows.add(new Object[]{
                        rs.getLong("idProd"),
                        index++,
                        rs.getString("nomProd"),
                        rs.getInt("quantiteLs"),
                        rs.getString("nomEmb"),
                        "Supprimer" // Col 6
                    });
                }
            }
        } catch (SQLException e) {
            System.err.println("trouverPlusieursLigneSortieOrdonnance(int id) :: Erreur lors de la récupération de la liste : " + e.getMessage());
        } finally {
            bd.fermetureConnexion();
        }

        // 3. Conversion de la liste en tableau à deux dimensions
        return rows.toArray(new Object[0][]);
    }

    public Map<LigneSorties, IndicationsMed> trouverOrdonnanceDetaillee(long id) {
        Map<LigneSorties, IndicationsMed> ordonnance = new LinkedHashMap<>();

        String sql = "SELECT ls.*, ls.idProduitLs,  pr.idProd, pr.nomProd, emb.nomEmb, im.* "
                + "FROM mouvement m "
                + "INNER JOIN personne p ON p.idPers = m.idPersonneMouv "
                + "INNER JOIN lignesortie ls ON ls.idMouvementLs = m.idMouv "
                + "INNER JOIN produit pr ON ls.idProduitLs = pr.idProd "
                + "INNER JOIN emballageproduit emb ON pr.idEmballageProd = emb.idEmb "
                // Nouvelle jointure pour lier l'indication à la ligne de sortie
                + "INNER JOIN indicationMed im ON im.idLigneSortieIm = ls.idLs "
                + "WHERE m.initiateurMouv = 'medecin' "
                + "AND m.idMouv = " + id;

        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        try {
            ResultSet rs = bd.executeurdeRequeteSelect(sql);
            if (rs != null) {
                int index = 1;

                while (rs.next()) {
                    // 1. Création de l'objet LigneSorties (La Clé)
                    // On récupère les infos de la table 'ls', 'pr' et 'emb'
                    LigneSorties ls = new LigneSorties();

                    System.out.println("\nRECUPERATION LIST MEDICAMEN ORDONNAMCE\n" + rs.getLong("idProduitLs"));
                    ls.setIdLs(rs.getLong("idLs"));
                    ls.setIdProdLs(rs.getLong("idProduitLs"));
                    ls.setQteLs(rs.getInt("quantiteLs"));
                    Date d = rs.getDate("dateFabricationProdLs");

                    if (d != null) {
                        ls.setDateFabProdSortie(d.toLocalDate());
                    } else {
                    }
                    d = rs.getDate("dateExpirationProdLs");
                    if (d != null) {
                        ls.setDateExpProdSortie(d.toLocalDate());
                    }
                    ls.setNomProduit(rs.getString("nomProd"));
                    ls.setNomEmballage(rs.getString("nomEmb"));

                    // 2. Création de l'objet IndicationsMed (La Valeur)
                    // On récupère toutes les colonnes de 'im.*'
                    IndicationsMed im = new IndicationsMed();

                    im.setIdIm(rs.getInt("idIm"));
                    im.setDureeIm(rs.getInt("dureeIm"));
                    im.setUniteQteIm(rs.getString("uniteQteIm"));
                    im.setFrequenceIm(rs.getInt("frequenceIm"));
                    im.setQuantiteIm(rs.getInt("quantiteIm"));
                    im.setIdLigneSortieIm(rs.getLong("idLigneSortieIm"));
                    im.setAutreInfoIm(rs.getString("autreinfoIm"));

                    // 3. L'association dans la Map
                    // On lie l'objet médicament (ls) à son instruction de prise (im)
                    ordonnance.put(ls, im);
                }
            }
        } catch (SQLException e) {
            System.err.println("trouverOrdonnanceDetaillee(long id) :: Erreur lors de la récupération des donnees : " + e.getMessage());
        } finally {
            bd.fermetureConnexion();
        }
        return ordonnance;
    }

    @Override
    public List<LigneSorties> insererPlusieurs(List<LigneSorties> entites) {
        for (LigneSorties e : entites) {
            inserer(e);
        }
        return entites;
    }

    @Override
    public LigneSorties modifier(LigneSorties entite) {

        String sql = "UPDATE lignesortie SET  dateFabricationProdLs = '" + entite.getDateFabProdSortie() + "', "
                + "dateExpirationProdLs = '" + entite.getDateExpProdSortie() + "' "
                + "WHERE idLs = " + entite.getIdLs() + " "
                + "AND idMouvementLs = " + entite.getIdMouvLs() + " "
                + "AND dateFabricationProdLs = '1900-01-01' "
                + // Condition de sécurité
                "AND dateExpirationProdLs = '1900-01-01'";   // Condition de sécurité

        System.out.print("Ligne-sortie MODIFICATION METRHODE : comme id > " + entite.getIdLs() + ", DateExp :" + entite.getDateExpProdSortie() + ", DateFab:" + entite.getDateFabProdSortie());

        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        try {

            long rs = bd.executeurdeRequeteUpdate(sql);

            if (rs > 0) {
                
                ls = trouverUn(entite.getIdLs());
                System.out.print("Ligne-sortie APRES MODIFICATION:" + ls.getIdLs() + " > Id-Mouvement : "
                        + ls.getIdMouvLs() + " : DateExp"
                        + ls.getDateExpProdSortie() + " DateFab : "
                        + ls.getDateFabProdSortie()
                );
            } else {
                ls = null;
            }
        } catch (Exception e) {
            System.err.println("Erreur de mise a jour [LigneSortie :: modifier]: " + e.getMessage());
        } finally {
            bd.fermetureConnexion();
        }

        return ls;
    }

    @Override
    public List<LigneSorties> modifierPlusieurs(List<LigneSorties> entites) {
        for (LigneSorties e : entites) {
            modifier(e);
        }
        return entites;
    }

    @Override
    public LigneSorties modifierPartielle(Object cle, Map<String, Object> champs) {
        return null;
    }

    @Override
    public void supprimer(long id) {
    }

    @Override
    public void supprimer(LigneSorties entite) {
        supprimer(entite.getIdLs());
    }

    @Override
    public void supprimerPlusieurs(LigneSorties entite) {
    }

    // Méthode utilitaire pour supprimer une liste d'entités
    public void supprimerListeEntites(List<LigneSorties> entites) {
    }

    // Méthode pour supprimer plusieurs entités par leurs identifiants
    public void supprimerParIds(List<Long> ids) {
        if (ids == null || ids.isEmpty()) {
            return;
        }

        // 1. Transformer la liste d'IDs [1, 2, 3] en String "1,2,3"
        // On utilise String.join pour concaténer les éléments
        String idsString = ids.stream()
                .map(String::valueOf)
                .collect(java.util.stream.Collectors.joining(","));

        // 2. Construire la requête finale
        String sql = "DELETE FROM lignesortie WHERE id_lgn_sortie IN (" + idsString + ")";

        // 3. Exécuter avec un simple Statement via MaConnexionBD
        MaConnexionBD db = new MaConnexionBD();
        try {
            db.executeurdeRequeteUpdate(sql);
        } catch (Exception e) {
            throw new RuntimeException("Erreur lors de la suppression par IDs : " + e.getMessage(), e);
        }
    }

    @Override
    public void supprimerPlusieursParCritere(Map<String, Object> criteres) { }

    @Override
    public void supprimerParIntervalle(Object min, Object max) {}

    @Override
    public List<LigneSorties> rechercherParChamp(String champ, Object valeur) {return null; }

    @Override
    public List<LigneSorties> rechercherAvecFiltres(Map<String, Object> criteres) {return null;}

    @Override
    public List<LigneSorties> rechercherAvecFiltres(Map<String, Object> criteres, int debut, int nombre) {
        return null;
    }

    @Override
    public LigneSorties trouverUn(Object cle) {
        String sql = "SELECT ls.*, p.nom_prod, e.nom_emb FROM lignesortie ls LEFT JOIN produit p ON ls.id_prod_lgn_sortie = p.id_prod LEFT JOIN emballage_produit e ON p.id_emballage_prod = e.id_emb WHERE ls.id_lgn_sortie = "
                + cle;
        MaConnexionBD bd = new MaConnexionBD();
        try {
            ResultSet rs = bd.executeurdeRequeteSelect(sql);
            if (rs.next()) {
                return restructureObjet(rs);
            }
            bd.fermetureConnexion();
        } catch (SQLException e) {
            System.err.println("Erreur: " + e.getMessage());
        }

        return null;
    }

    @Override
    public LigneSorties trouverUn2(Object cle) {
        return null;
    }

    @Override
    public LigneSorties trouverUn3(Object cle) {
        return null;
    }

    @Override
    public List<LigneSorties> trouverPlusieurs() {
        System.out.print("==== DAO TROUVER PLUSIEURS ELEMENTS DE LIGNE SORTIE====");
        List<LigneSorties> list = new ArrayList<>();
        String sql = "SELECT ls.*, p.nomProd, e.nomEmb FROM lignesortie ls LEFT JOIN produit p ON ls.idProdLgnSortie = p.idProd LEFT JOIN emballageproduit e ON p.idEmballageProd = e.idEmb ORDER BY ls.idLs DESC";
        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();
        try {
            ResultSet rs = bd.executeurdeRequeteSelect(sql);
            while (rs.next()) {
                list.add(restructureObjet(rs));
            }
            bd.fermetureConnexion();
        } catch (SQLException e) {
            System.err.println("Erreur: " + e.getMessage());
        }
        return list;
    }

    @Override
    public List<LigneSorties> trouverPlusieursParIntervalle(List<LigneSorties> min, List<LigneSorties> max) {
        return null;
    }

    @Override
    public List<LigneSorties> trouverPlusieursParIntervalle(String champTri, boolean ascendant, int page, int taillePage) {
        return null;
    }

    @Override
    public List<LigneSorties> trouverPlusieursParTri(String champTri, boolean asc) {
        return null;
    }

    @Override
    public List<LigneSorties> trouverPlusieursParPagination(int page, int taille) {
        return null;
    }

    private LigneSorties restructureObjet(ResultSet rs) throws SQLException {
        LigneSorties lgS = new LigneSorties();

        lgS.setIdLs(rs.getLong("idLs"));
        lgS.setQteLs(rs.getInt("quantiteLs"));
        Date d = rs.getDate("dateFabricationProdLs");
        if (d != null) {
            lgS.setDateFabProdSortie(d.toLocalDate());
        } else {
        }
        d = rs.getDate("dateExpirationProdLs");
        if (d != null) {
            lgS.setDateExpProdSortie(d.toLocalDate());
        }

        lgS.setIdMouvLs(rs.getLong("idMouvementLs"));
        lgS.setIdProdLs(rs.getLong("idProduitLs"));
        lgS.setNomProduit(rs.getString("nomProd"));
        lgS.setNomEmballage(rs.getString("nomEmbPtProd"));
        return lgS;
    }

    private LigneSorties restructureObjetOrdonnance(ResultSet rs) throws SQLException {
        LigneSorties lgS = new LigneSorties();

        lgS.setIdLs(rs.getLong("idLs"));
        lgS.setQteLs(rs.getInt("quantiteLs"));
        Date d = rs.getDate("dateFabricationProdLs");
        if (d != null) {
            lgS.setDateFabProdSortie(d.toLocalDate());
        } else {
        }
        d = rs.getDate("dateExpirationProdLs");
        if (d != null) {
            lgS.setDateExpProdSortie(d.toLocalDate());
        }
        lgS.setIdMouvLs(rs.getLong("idMouvementLs"));
        lgS.setIdProdLs(rs.getInt("idProduitLs"));
        lgS.setNomProduit(rs.getString("nomProd"));
        lgS.setNomEmballage(rs.getString("nomEmb"));
        return lgS;
    }

    @Override
    public LigneSorties inserer2(LigneSorties entite) {
        return null;
    }

    @Override
    public LigneSorties inserer3(LigneSorties entite) {
        return null;
    }

    @Override
    public List<LigneSorties> insererPlusieurs2(List<LigneSorties> entites) {
        return null;
    }

    @Override
    public List<LigneSorties> insererPlusieurs3(List<LigneSorties> entites) {
        return null;
    }

    @Override
    public LigneSorties modifier2(LigneSorties entite) {
        return null;
    }

    @Override
    public LigneSorties modifier3(LigneSorties nouveau, LigneSorties ancien) {
        return null;
    }

    @Override
    public LigneSorties modifier4(LigneSorties nouveau, LigneSorties ancien) {
        return null;
    }

    @Override
    public LigneSorties modifier5(LigneSorties entite, Object cle) {
        return null;
    }

    @Override
    public LigneSorties modifier6(LigneSorties entite, Object cle) {
        return null;
    }

    @Override
    public List<LigneSorties> modifierPlusieurs2(List<LigneSorties> entites) {
        return null;
    }

    @Override
    public List<LigneSorties> modifierPlusieurs3(List<LigneSorties> entites, Object[][] cle) {
        return null;
    }

    @Override
    public List<LigneSorties> modifierPlusieurs4(List<LigneSorties> entites, Object[][] cle) {
        return null;
    }

    @Override
    public void supprimer2(LigneSorties entite) {
    }

    @Override
    public void supprimer3(LigneSorties entite) {
    }

    @Override
    public void supprimer4(Object cle) {
    }

    @Override
    public void supprimer5(Object cle) {
    }

    @Override
    public void supprimerPlusieurs2(LigneSorties entite) {
    }

    @Override
    public void supprimerPlusieurs3(LigneSorties entite) {
    }

    @Override
    public LigneSorties modifierPartielle2(Object cle, Map<String, Object> champs) {
        return null;
    }

    @Override
    public LigneSorties modifierPartielle3(Object cle, Map<String, Object> champs) {
        return null;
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
    public void supprimerParIntervalle2(Object min, Object max) {
    }

    @Override
    public void supprimerParIntervalle3(Object min, Object max) {
    }

    @Override
    public List<LigneSorties> trouverPlusieursParIntervalle2(List<LigneSorties> min, List<LigneSorties> max) {
        return null;
    }

    @Override
    public List<LigneSorties> trouverPlusieursParIntervalle3(List<LigneSorties> min, List<LigneSorties> max) {
        return null;
    }

    @Override
    public List<LigneSorties> trouverPlusieurs2() {
        return null;
    }

    @Override
    public List<LigneSorties> trouverPlusieurs(Object valeur) {
        return rechercherParChamp("id_mouv_lgn_sortie", valeur);
    }

    @Override
    public List<LigneSorties> trouverPlusieurs2(Object valeur) {
        return null;
    }

    @Override
    public List<LigneSorties> trouverPlusieurs3(Object valeur) {
        return null;
    }

    @Override
    public List<LigneSorties> trouverPlusieurs4(Map<String, Object> critere) {
        return null;
    }

    @Override
    public List<LigneSorties> trouverPlusieurs5(Map<String, Object> critere) {
        return null;
    }

    @Override
    public List<LigneSorties> trouverPlusieurs6(Map<String, Object> critere) {
        return null;
    }
}
