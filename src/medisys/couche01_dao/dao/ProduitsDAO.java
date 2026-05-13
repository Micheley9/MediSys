package medisys.couche01_dao.dao;

import medisys.couche01_dao.entites.Produits;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import medisys.couche01_dao.connexionDb.MaConnexionBD;

public class ProduitsDAO extends ModelDAO<Produits> {

    @Override
    public Produits inserer(Produits entity) {
        // 1. Préparation des valeurs numériques (gestion du NULL pour les clés étrangères)// Version pour types primitifs (int / long)
        String idEmb = (entity.getIdEmballageProd() == 0) ? "NULL" : String.valueOf(entity.getIdEmballageProd());
        String idRyn = (entity.getIdRynProd() == 0) ? "NULL" : String.valueOf(entity.getIdRynProd());

        // 2. Construction de la requête avec %s partout pour plus de sécurité avec le formateur
        String sql = String.format(
                "INSERT INTO produit (nom_prod, qte_stock_prod, seuil_max_prod, seuil_min_prod, "
                + "date_maj_prod, etat_prod, description_prod, id_emballage_prod, id_ryn_prod) "
                + "VALUES (%s, %d, %d, %d, %s, %s, %s, %s, %s)", // %s pour les IDs qui peuvent être NULL
                espaceString(entity.getNomProd()),
                entity.getQuantiteStockProd(),
                entity.getSeuilMaxProd(),
                entity.getSeuilMinProd(),
                formatDate(entity.getDateMajProd()),
                espaceString(entity.getEtatProd()),
                espaceString(entity.getDescriptionProd()),
                idEmb,
                idRyn
        );

        // 3. Utilisation de ta classe de connexion
        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        try {
            // 4. Appel de ta méthode qui gère déjà RETURN_GENERATED_KEYS
            long idGenere = bd.executeInsertEtRecupererId(sql);

            if (idGenere > 0) {
                entity.setIdProd(idGenere);
                System.out.println("Produit inséré avec l'ID : " + idGenere);
            } else {
                System.err.println("Échec de l'insertion, aucun ID généré.");
            }

        } catch (Exception e) {
            System.err.println("Erreur lors de l'insertion du produit : " + e.getMessage());
        } finally {
            bd.fermetureConnexion();
        }

        return entity;
    }
    
    public void modifierQteStock(int qteLs, long idProdLs) {
        String sql = "UPDATE produit SET qteStockProd = qteStockProd - " + qteLs + " WHERE idProd=" + idProdLs;
        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion(); // Important !
        try {
            int rows = bd.executeurdeRequeteUpdate(sql);
            if (rows > 0) {
                System.out.println("Modification réussie pour le produit ID: "+ idProdLs);
            }
        } catch (Exception e) {
            System.err.println("Erreur lors de la modification du produit : " + e.getMessage());
        } finally {
            bd.fermetureConnexion();
        }

    }

    @Override
    public Produits modifier(Produits entite) {
        // 1. Préparation sécurisée des chaînes (Gestion des NULL pour éviter les plantages)
        // On utilise String.valueOf() pour convertir le nombre en texte proprement
        String idEmb = (entite.getIdEmballageProd() <= 0) ? "NULL" : String.valueOf(entite.getIdEmballageProd());
        String idRyn = (entite.getIdRynProd() <= 0) ? "NULL" : String.valueOf(entite.getIdRynProd());

// Pour les seuils et stocks
        String qte = String.valueOf(entite.getQuantiteStockProd()); // Un stock est souvent 0 par défaut
        String sMax = (entite.getSeuilMaxProd() <= 0) ? "NULL" : String.valueOf(entite.getSeuilMaxProd());
        String sMin = (entite.getSeuilMinProd() <= 0) ? "NULL" : String.valueOf(entite.getSeuilMinProd());

        // 2. Construction de la requête avec %s partout
        // C'est plus simple : le moteur SQL s'occupera de caster les chaînes en nombres.
        String sql = String.format(
                "UPDATE produit SET nom_prod = %s, qte_stock_prod = %s, seuil_max_prod = %s, "
                + "seuil_min_prod = %s, date_maj_prod = %s, etat_prod = %s, description_prod = %s, "
                + "id_emballage_prod = %s, id_ryn_prod = %s WHERE id_prod = %d",
                espaceString(entite.getNomProd()),
                qte,
                sMax,
                sMin,
                formatDate(entite.getDateMajProd()),
                espaceString(entite.getEtatProd()),
                espaceString(entite.getDescriptionProd()),
                idEmb,
                idRyn,
                entite.getIdProd()
        );

        // 3. Exécution via MaConnexionBD
        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        try {
            int rows = bd.executeurdeRequeteUpdate(sql);
            if (rows > 0) {
                System.out.println("Modification réussie pour le produit ID: " + entite.getIdProd());
            }
        } catch (Exception e) {
            System.err.println("Erreur lors de la modification du produit : " + e.getMessage());
        } finally {
            bd.fermetureConnexion();
        }

        return entite;
    }

    @Override
    public void supprimer(long id) {
        // 1. Construction de la requête
        String sql = "DELETE FROM produit WHERE id_prod = " + id;

        // 2. Utilisation de ta classe de connexion
        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        try {
            // 3. Appel de ta méthode générique d'update
            int rs = bd.executeurdeRequeteUpdate(sql);

            if (rs > 0) {
                System.out.println("Produit avec l'ID " + id + " supprimé avec succès.");
            } else {
                System.out.println("Aucun produit trouvé avec l'ID " + id + ". Rien n'a été supprimé.");
            }
        } catch (Exception e) {
            System.err.println("Erreur lors de la suppression du produit : " + e.getMessage());
            // Optionnel : afficher une alerte à l'utilisateur
            // JOptionPane.showMessageDialog(null, "Impossible de supprimer ce produit car il est lié à d'autres données.");
        } finally {
            // 4. Fermeture propre de la connexion
            bd.fermetureConnexion();
        }
    }

    @Override
    public Produits trouverUn(Object cle) {
        if (cle == null) {
            return null;
        }

        // 1. Sécurisation de la clé (Ajoute des quotes si c'est du texte)
        String valeurCle = (cle instanceof String) ? espaceString((String) cle) : cle.toString();

        // 2. Construction de la requête avec les JOINS pour récupérer les noms
        String sql = "SELECT p.*, e.nom_emb, r.nom_ryn FROM produit p "
                + "LEFT JOIN emballage_produit e ON p.id_emballage_prod = e.id_emb "
                + "LEFT JOIN rayon r ON p.id_ryn_prod = r.id_ryn "
                + "WHERE p.id_prod = " + valeurCle;

        // 3. Utilisation de MaConnexionBD
        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        try {
            // 4. Appel de ton moteur de sélection
            ResultSet rs = bd.executeurdeRequeteSelect(sql);

            if (rs != null && rs.next()) {
                return restructureObjet(rs);
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la recherche du produit : " + e.getMessage());
        } finally {
            // 5. Fermeture cruciale pour libérer le ResultSet et le Statement
            bd.fermetureConnexion();
        }

        return null;
    }

    @Override
    public List<Produits> trouverPlusieurs() {
        List<Produits> resultats = new ArrayList<>();

        // 1. Requête avec jointures pour enrichir les objets Produits
        String sql = "SELECT p.*, e.nomEmb, r.nomRyn FROM produit p "
                + "LEFT JOIN emballageproduit e ON p.idEmballageProd = e.idEmb "
                + "LEFT JOIN rayon r ON p.idRayonProd = r.idRyn "
                + "ORDER BY p.nomProd ASC"; // Petit bonus : tri par nom

        // 2. Utilisation de ta classe de connexion
        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        try {
            // 3. Récupération du ResultSet via ton moteur de sélection
            ResultSet rs = bd.executeurdeRequeteSelect(sql);

            if (rs != null) {
                while (rs.next()) {
                    // 4. Mapping de chaque ligne en objet Produits
                    resultats.add(restructureObjet(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération de la liste : " + e.getMessage());
        } finally {
            // 5. Fermeture de la connexion (et par extension du Statement et du ResultSet)
            bd.fermetureConnexion();
        }

        return resultats;
    }

    @Override
    public Produits modifierPartielle3(Object cle, Map<String, Object> champs) {
        if (champs == null || champs.isEmpty()) {
            return null;
        }

        // 1. Construction dynamique de la clause SET
        String setClause = champs.entrySet().stream()
                .map(entry -> {
                    String colonne = entry.getKey();
                    Object valeur = entry.getValue();
                    String valeurFormatee;

                    // Formatage selon le type de l'objet
                    if (valeur == null) {
                        valeurFormatee = "NULL";
                    } else if (valeur instanceof String) {
                        valeurFormatee = espaceString((String) valeur);
                    } else if (valeur instanceof java.time.LocalDate) {
                        valeurFormatee = formatDate((java.time.LocalDate) valeur);
                    } else {
                        valeurFormatee = valeur.toString(); // Pour les nombres
                    }

                    return colonne + " = " + valeurFormatee;
                })
                .collect(java.util.stream.Collectors.joining(", "));

        // 2. Formatage de la clé (WHERE)
        String valeurCle = (cle instanceof String) ? espaceString((String) cle) : cle.toString();

        // 3. Requête SQL finale
        String sql = "UPDATE produit SET " + setClause + " WHERE id = " + valeurCle;

        // 4. Exécution avec ta classe de connexion
        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion(); // Important !

        try {
            int rowsAffected = bd.executeurdeRequeteUpdate(sql);

            if (rowsAffected > 0) {
                // On réutilise ta méthode pour renvoyer le produit à jour
                return trouverUn(cle);
            }
            return null;
        } catch (Exception e) {
            System.err.println("Erreur mise à jour partielle : " + e.getMessage());
            return null;
        } finally {
            bd.fermetureConnexion();
        }
    }

    // Méthodes utilitaires
    protected Produits restructureObjet(ResultSet rs) throws SQLException {
        Produits produit = new Produits();
        produit.setIdProd(rs.getLong("idProd"));
        produit.setNomProd(rs.getString("nomProd"));
        produit.setQuantiteStockProd(rs.getInt("quantiteStockProd"));
        produit.setSeuilMaxProd(rs.getInt("seuilMaxProd"));
        produit.setSeuilMinProd(rs.getInt("seuilMinProd"));
        produit.setDateMajProd(rs.getDate("dateMajProd").toLocalDate());
        produit.setEtatProd(rs.getString("etatProd"));
        produit.setDescriptionProd(rs.getString("descriptionProd"));
        produit.setIdEmballageProd(rs.getInt("idEmballageProd"));
        produit.setNomEmballage(rs.getString("nomEmb"));
        produit.setIdRynProd(rs.getInt("idRayonProd"));
        return produit;
    }

    protected String espaceString(String value) {
        if (value == null) {
            return "NULL";
        }
        return "'" + value.replace("'", "''") + "'";
    }

    protected String formatDate(LocalDate date) {
        if (date == null) {
            return "NULL";
        }
        return "'" + date.toString() + "'";
    }

    // Implémentations vides ou par défaut des autres méthodes
    @Override
    public Produits inserer2(Produits entite) {
        return inserer(entite);
    }

    @Override
    public Produits inserer3(Produits entite) {
        return inserer(entite);
    }

    @Override
    public List<Produits> insererPlusieurs(List<Produits> entites) {
        List<Produits> result = new ArrayList<>();
        for (Produits p : entites) {
            result.add(inserer(p));
        }
        return result;
    }

    @Override
    public List<Produits> insererPlusieurs2(List<Produits> entites) {
        return insererPlusieurs(entites);
    }

    @Override
    public List<Produits> insererPlusieurs3(List<Produits> entites) {
        return insererPlusieurs(entites);
    }

    @Override
    public Produits modifier2(Produits entite) {
        return modifier(entite);
    }

    @Override
    public Produits modifier3(Produits nouveau, Produits ancien) {
        nouveau.setIdProd(ancien.getIdProd());
        return modifier(nouveau);
    }

    @Override
    public Produits modifier4(Produits nouveau, Produits ancien) {
        return modifier3(nouveau, ancien);
    }

    @Override
    public Produits modifier5(Produits entite, Object cle) {
        return null;
    }

    @Override
    public Produits modifier6(Produits entite, Object cle) {
        return modifier5(entite, cle);
    }

    public List<Produits> modifierPlusieurs(List<Produits> entites, Object[][] cle) {
        List<Produits> result = new ArrayList<>();

        // On vérifie que la liste n'est pas nulle pour éviter un crash
        if (entites == null || cle == null) {
            return result;
        }

        for (int i = 0; i < entites.size(); i++) {
            // Sécurité : on vérifie qu'on ne dépasse pas la taille du tableau de clés
            if (i < cle.length && cle[i][0] != null) {

                // On récupère l'ID depuis le tableau et on l'assigne au produit
                // Le cast (log) est plus direct si tu sais que c'est un entier
                long id = ((Number) cle[i][0]).intValue();
                entites.get(i).setIdProd(id);

                // On appelle ta méthode modifier() qui gère déjà 
                // la connexion, le SQL et la fermeture.
                result.add(modifier(entites.get(i)));
            }
        }
        return result;
    }

    @Override
    public List<Produits> modifierPlusieurs2(List<Produits> entites) {
        return modifierPlusieurs(entites);
    }

    @Override
    public List<Produits> modifierPlusieurs3(List<Produits> entites, Object[][] cle) {
        return null;
    }

    @Override
    public List<Produits> modifierPlusieurs4(List<Produits> entites, Object[][] cle) {
        return null;
    }

    @Override
    public void supprimer(Produits entite) {
        if (entite != null) {
            supprimer(entite.getIdProd());
        }
    }

    @Override
    public void supprimer2(Produits entite) {
        supprimer(entite);
    }

    @Override
    public void supprimer3(Produits entite) {
        supprimer(entite);
    }

    @Override
    public void supprimer4(Object cle) {
        supprimer(((Number) cle).longValue());
    }

    @Override
    public void supprimer5(Object cle) {
        supprimer4(cle);
    }

    @Override
    public void supprimerPlusieurs(Produits entite) {
        /* Implémentation si nécessaire */ }

    @Override
    public void supprimerPlusieurs2(Produits entite) {
        supprimerPlusieurs(entite);
    }

    @Override
    public void supprimerPlusieurs3(Produits entite) {
        supprimerPlusieurs(entite);
    }

    @Override
    public void supprimerPlusieursParCritere(Map<String, Object> criteres) {
        if (criteres == null || criteres.isEmpty()) {
            return;
        }
        // Implémentation de la suppression par critères
    }

    @Override
    public void supprimerPlusieursParCritere2(Map<String, Object> criteres) {
        supprimerPlusieursParCritere(criteres);
    }

    @Override
    public void supprimerPlusieursParCritere3(Map<String, Object> criteres) {
        supprimerPlusieursParCritere(criteres);
    }

    @Override
    public void supprimerPlusieursParPlusieursCritere(Map<String, Object> criteres) {
        supprimerPlusieursParCritere(criteres);
    }

    @Override
    public void supprimerPlusieursParPlusieursCritere2(Map<String, Object> criteres) {
        supprimerPlusieursParCritere(criteres);
    }

    @Override
    public void supprimerPlusieursParPlusieursCritere3(Map<String, Object> criteres) {
        supprimerPlusieursParCritere(criteres);
    }

    @Override
    public void supprimerParIntervalle(Object min, Object max) {
        // Implémentation de la suppression par intervalle
    }

    @Override
    public void supprimerParIntervalle2(Object min, Object max) {
        supprimerParIntervalle(min, max);
    }

    @Override
    public void supprimerParIntervalle3(Object min, Object max) {
        supprimerParIntervalle(min, max);
    }

    @Override
    public List<Produits> rechercherParChamp(String champ, Object valeur) {
        // Implémentation de la recherche par champ
        return new ArrayList<>();
    }

    @Override
    public List<Produits> rechercherAvecFiltres(Map<String, Object> criteres) {
        return rechercherAvecFiltres(criteres, 0, Integer.MAX_VALUE);
    }

    @Override
    public List<Produits> rechercherAvecFiltres(Map<String, Object> criteres, int debut, int nombre) {
        // Implémentation de la recherche avec filtres
        return new ArrayList<>();
    }

    @Override
    public Produits trouverUn2(Object cle) {
        return trouverUn(cle);
    }

    @Override
    public Produits trouverUn3(Object cle) {
        return trouverUn(cle);
    }

    @Override
    public List<Produits> trouverPlusieurs2() {
        return trouverPlusieurs();
    }

    @Override
    public List<Produits> trouverPlusieurs(Object valeur) {
        return rechercherParChamp("nom_prod", valeur);
    }

    @Override
    public List<Produits> trouverPlusieurs2(Object valeur) {
        return trouverPlusieurs(valeur);
    }

    @Override
    public List<Produits> trouverPlusieurs3(Object valeur) {
        return trouverPlusieurs(valeur);
    }

    @Override
    public List<Produits> trouverPlusieurs4(Map<String, Object> critere) {
        return rechercherAvecFiltres(critere);
    }

    @Override
    public List<Produits> trouverPlusieurs5(Map<String, Object> critere) {
        return trouverPlusieurs4(critere);
    }

    @Override
    public List<Produits> trouverPlusieurs6(Map<String, Object> critere) {
        return trouverPlusieurs4(critere);
    }

    @Override
    public List<Produits> trouverPlusieursParIntervalle(List<Produits> min, List<Produits> max) {
        // Implémentation de la recherche par intervalle
        return new ArrayList<>();
    }

    @Override
    public List<Produits> trouverPlusieursParIntervalle2(List<Produits> min, List<Produits> max) {
        return trouverPlusieursParIntervalle(min, max);
    }

    @Override
    public List<Produits> trouverPlusieursParIntervalle3(List<Produits> min, List<Produits> max) {
        return trouverPlusieursParIntervalle(min, max);
    }

    @Override
    public List<Produits> trouverPlusieursParIntervalle(String champTri, boolean ascendant, int page, int taillePage) {
        // Implémentation de la recherche par intervalle avec tri
        return new ArrayList<>();
    }

    @Override
    public List<Produits> trouverPlusieursParTri(String champTri, boolean ascendant) {
        return trouverPlusieursParIntervalle(champTri, ascendant, 0, Integer.MAX_VALUE);
    }

    @Override
    public List<Produits> trouverPlusieursParPagination(int page, int taillePage) {
        return trouverPlusieursParIntervalle("id_prod", true, page, taillePage);
    }

    @Override
    public List<Produits> modifierPlusieurs(List<Produits> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Produits modifierPartielle(Object cle, Map<String, Object> champs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Produits modifierPartielle2(Object cle, Map<String, Object> champs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
