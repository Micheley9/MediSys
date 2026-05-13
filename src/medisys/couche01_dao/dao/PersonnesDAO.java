package medisys.couche01_dao.dao;

import medisys.couche01_dao.entites.Personnes;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import medisys.couche01_dao.connexionDb.MaConnexionBD;
import medisys.couche02_service.autreService.DateTraitementServiceAutre;

public class PersonnesDAO extends ModelDAO<Personnes> {

    @Override
    public Personnes inserer(Personnes p) {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String sqlDate = sdf.format(p.getAgePers());
        String sql = "INSERT INTO personne (nomPers, dataNaisPers, autreInfoPers, genrePers) VALUES ("
                + "'" + p.getNomPers() + "', "
                + "'" + sqlDate + "', "
                + "'" + p.getAutreInfoPers() + "', "
                + "'" + p.getGenrePers() + "')";

        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion(); // N'oublie pas d'ouvrir la connexion !

        try {
            long id = bd.executeInsertEtRecupererId(sql);
            if (id > 0) {
                p.setIdPers((long) id);
            }
            return p;
        } catch (SQLException e) {
            System.err.println(" inserer(Personnes p) :: Erreur SQL lors de l'insertion directe : " + e.getMessage());
            return null;
        } finally {
            bd.fermetureConnexion();
        }
    }

    public int compterTotalMouvements() {
        String sql = "SELECT COUNT(*) AS total FROM personne";
        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();
        try {
            ResultSet rs = bd.executeurdeRequeteSelect(sql);
            if (rs.next()) {
                return rs.getInt("total");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            bd.fermetureConnexion();
        }
        return 0;
    }

    public Object[][] trouverPlusieursParPaginations(int page, int taillePage) {
        List<Object[]> rows = new ArrayList<>();

        // Calcul de l'offset (ex: page 1 -> 0, page 2 -> 10)
        int offset = (page - 1) * taillePage;

        DateTraitementServiceAutre dateService = new DateTraitementServiceAutre();
        // Initialisation de l'index visuel pour qu'il suive la pagination
        int indexVisuel = offset + 1;

        String sql = "SELECT p.idPers, p.nomPers, p.genrePers, p.dataNaisPers, IFNULL(stats.total_mouv, 0) AS nbrMouv "
                + "FROM personne p "
                + "LEFT JOIN ( "
                + "    SELECT idPersonneMouv, COUNT(*) as total_mouv "
                + "    FROM mouvement WHERE typeMouv='sortie' AND initiateurMouv='medecin'"
                + "    GROUP BY idPersonneMouv "
                + ") AS stats ON p.idPers = stats.idPersonneMouv "
                + "ORDER BY p.nomPers ASC, nbrMouv DESC "
                + "LIMIT " + taillePage + " OFFSET " + offset;

        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        try {
            ResultSet rs = bd.executeurdeRequeteSelect(sql);
            if (rs != null) {

                int index = 1;

                while (rs.next()) {

                    java.sql.Date dateNaisSql = rs.getDate("dataNaisPers");

                    int ageCalcule = dateService.dateAge(dateNaisSql);

                    rows.add(new Object[]{
                        rs.getLong("idPers"), // Col 0
                        index++, // Col 1
                        rs.getString("nomPers"), // Col 2
                        rs.getString("genrePers"), // Col 3
                        ageCalcule, // Col 4 : Résultat de ta méthode dateAge
                        rs.getString("nbrMouv"), // Col 5
                        "Effacer de la liste" // Col 6
                    });
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            bd.fermetureConnexion();// Toujours fermer pour libérer les ressources
        }

        return rows.toArray(new Object[0][]);
    }
    
    public Object[][] rechercherContextPersonnne(String textSaisi, int taillePage, int offset) {
        List<Object[]> rows = new ArrayList<>();
        String pattern = "'%" + textSaisi + "%'";

        // Calcul de l'offset (ex: page 1 -> 0, page 2 -> 10)
        System.err.println("LIMITATION RECHERCHE  : TAILLE > " + taillePage + " , OFFSET < " + offset);
        DateTraitementServiceAutre dateService = new DateTraitementServiceAutre();
        // Initialisation de l'index visuel pour qu'il suive la pagination
        int indexVisuel = offset + 1;

        String sql = "SELECT p.idPers, p.nomPers, p.genrePers, p.dataNaisPers, COUNT(DISTINCT m.idMouv) AS nbrMouv "
                + "FROM personne p "
                + "LEFT JOIN mouvement m ON p.idPers = m.idPersonneMouv AND m.typeMouv = 'sortie' AND m.initiateurMouv = 'medecin' "
                + "LEFT JOIN lignesortie ls ON m.idMouv = ls.idMouvementLs "
                + "LEFT JOIN produit pr ON ls.idProduitLs = pr.idProd "
                + "WHERE (p.nomPers LIKE " + pattern
                + " OR p.genrePers LIKE " + pattern
                + " OR m.codeMouv LIKE " + pattern
                + " OR m.motifMouv LIKE " + pattern // Vérifie le nom exact de ta colonne motif
                + " OR pr.nomProd LIKE " + pattern + ") "
                + "GROUP BY p.idPers, p.nomPers, p.genrePers, p.dataNaisPers "
                + "ORDER BY p.nomPers ASC "
                + "LIMIT " + taillePage + " OFFSET " + offset;

        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        try {
            ResultSet rs = bd.executeurdeRequeteSelect(sql);
            if (rs != null) {

                int index = 1;

                while (rs.next()) {

                    java.sql.Date dateNaisSql = rs.getDate("dataNaisPers");

                    int ageCalcule = dateService.dateAge(dateNaisSql);

                    rows.add(new Object[]{
                        rs.getLong("idPers"), // Col 0
                        index++, // Col 1
                        rs.getString("nomPers"), // Col 2
                        rs.getString("genrePers"), // Col 3
                        ageCalcule, // Col 4 : Résultat de ta méthode dateAge
                        rs.getString("nbrMouv"), // Col 5
                        "Effacer de la liste" // Col 6
                    });
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            bd.fermetureConnexion();// Toujours fermer pour libérer les ressources
        }

        return rows.toArray(new Object[0][]);
    }


    public Object[][] trouverPersConsnulter() {
        List<Object[]> rows = new ArrayList<>();

        // Instance de ton service pour calculer l'âge
        DateTraitementServiceAutre dateService = new DateTraitementServiceAutre();

        String sql = "SELECT p.idPers, p.nomPers, p.genrePers, p.dataNaisPers, IFNULL(stats.total_mouv, 0) AS nbrMouv "
                + "FROM personne p "
                + "LEFT JOIN ( "
                + "    SELECT idPersonneMouv, COUNT(*) as total_mouv, MAX(dateHeureMouv) as derniere_date "
                + "    FROM mouvement "
                + "    GROUP BY idPersonneMouv "
                + ") AS stats ON p.idPers = stats.idPersonneMouv "
                + "ORDER BY nbrMouv DESC";

        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        try {
            ResultSet rs = bd.executeurdeRequeteSelect(sql);
            if (rs != null) {
                int index = 1;
                while (rs.next()) {
                    // 1. On récupère la DATE SQL (indispensable car la colonne est de type DATE)
                    java.sql.Date dateNaisSql = rs.getDate("dataNaisPers");

                    // 2. UTILISATION DE TA MÉTHODE dateAge
                    // On passe la date SQL à ton service qui s'occupe du calcul
                    int ageCalcule = dateService.dateAge(dateNaisSql);

                    // 3. Ajout au tableau
                    rows.add(new Object[]{
                        rs.getLong("idPers"), // Col 0
                        index++, // Col 1
                        rs.getString("nomPers"), // Col 2
                        rs.getString("genrePers"), // Col 3
                        ageCalcule, // Col 4 : Résultat de ta méthode dateAge
                        rs.getString("nbrMouv"), // Col 5
                        "Effacer de la liste" // Col 6
                    });
                }
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération de la liste : " + e.getMessage());
        } finally {
            bd.fermetureConnexion();
        }

        return rows.toArray(new Object[0][]);
    }
    
    public Object[][] trouverPatientConsulteParPeriode(String dateDebut, String dateFin, int page, int taillePage) {
        List<Object[]> rows = new ArrayList<>();
        int offset = (page - 1) * taillePage;

        // 1. Passage en INNER JOIN : On ne veut QUE les personnes ayant un mouvement
        // 2. Utilisation du WHERE pour filtrer la période réellement
        StringBuilder sql = new StringBuilder(
                "SELECT p.idPers, p.nomPers, p.genrePers, p.dataNaisPers, COUNT(m.idMouv) AS nbrMouv "
                + "FROM personne p "
                + "INNER JOIN mouvement m ON p.idPers = m.idPersonneMouv "
                + "WHERE m.typeMouv = 'sortie' AND m.initiateurMouv = 'medecin' "
        );

        // Filtrage par période (Journalier, Hebdo, Mensuel passés via dateDebut/dateFin)
        if (dateDebut != null && !dateDebut.isEmpty()) {
            sql.append(" AND m.dateHeureMouv >= '").append(dateDebut).append(" 00:00:00' ");
        }
        if (dateFin != null && !dateFin.isEmpty()) {
            sql.append(" AND m.dateHeureMouv <= '").append(dateFin).append(" 23:59:59' ");
        }

        sql.append(" GROUP BY p.idPers, p.nomPers, p.genrePers, p.dataNaisPers ");
        sql.append(" ORDER BY nbrMouv DESC, p.nomPers ASC "); // Les plus consultés en premier
        sql.append(" LIMIT ").append(taillePage).append(" OFFSET ").append(offset);

        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();
        try {
            ResultSet rs = bd.executeurdeRequeteSelect(sql.toString());
            int indexVisuel = offset + 1;
            while (rs.next()) {
                // Calcul de l'âge
                java.sql.Date dateNaisSql = rs.getDate("dataNaisPers");
                int ageCalcule = (dateNaisSql != null) ? DateTraitementServiceAutre.dateAge(dateNaisSql) : 0;

                // Sécurisation des données pour éviter la NullPointerException (NPE)
                String nom = rs.getString("nomPers") != null ? rs.getString("nomPers") : "Anonyme";
                String genre = rs.getString("genrePers") != null ? rs.getString("genrePers") : "-";
                int nbr = rs.getInt("nbrMouv");

                rows.add(new Object[]{
                    rs.getLong("idPers"), // Col 0
                    indexVisuel++, // Col 1
                    nom, // Col 2
                    genre, // Col 3
                    ageCalcule, // Col 4
                    nbr, // Col 5
                    "Voir détails" // Col 6
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            bd.fermetureConnexion();
        }
        return rows.toArray(new Object[0][]);
    }

    public Object[][] trouverPatientConsulteParPeriodeTous(String dateDebut, String dateFin) {
        List<Object[]> rows = new ArrayList<>();

        // 1. Passage en INNER JOIN : On ne veut QUE les personnes ayant un mouvement
        // 2. Utilisation du WHERE pour filtrer la période réellement
        StringBuilder sql = new StringBuilder(
                "SELECT p.idPers, p.nomPers, p.genrePers, p.dataNaisPers, COUNT(m.idMouv) AS nbrMouv "
                + "FROM personne p "
                + "INNER JOIN mouvement m ON p.idPers = m.idPersonneMouv "
                + "WHERE m.typeMouv = 'sortie' AND m.initiateurMouv = 'medecin' "
        );

        // Filtrage par période (Journalier, Hebdo, Mensuel passés via dateDebut/dateFin)
        if (dateDebut != null && !dateDebut.isEmpty()) {
            sql.append(" AND m.dateHeureMouv >= '").append(dateDebut).append(" 00:00:00' ");
        }
        if (dateFin != null && !dateFin.isEmpty()) {
            sql.append(" AND m.dateHeureMouv <= '").append(dateFin).append(" 23:59:59' ");
        }

        sql.append(" GROUP BY p.idPers, p.nomPers, p.genrePers, p.dataNaisPers ");
        sql.append(" ORDER BY nbrMouv DESC, p.nomPers ASC ");

        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();
        try {
            ResultSet rs = bd.executeurdeRequeteSelect(sql.toString());
            int indexVisuel = 1;
            while (rs.next()) {
                // Calcul de l'âge
                java.sql.Date dateNaisSql = rs.getDate("dataNaisPers");
                int ageCalcule = (dateNaisSql != null) ? DateTraitementServiceAutre.dateAge(dateNaisSql) : 0;

                // Sécurisation des données pour éviter la NullPointerException (NPE)
                String nom = rs.getString("nomPers") != null ? rs.getString("nomPers") : "Anonyme";
                String genre = rs.getString("genrePers") != null ? rs.getString("genrePers") : "-";
                int nbr = rs.getInt("nbrMouv");

                rows.add(new Object[]{
                    rs.getLong("idPers"), // Col 0
                    indexVisuel++, // Col 1
                    nom, // Col 2
                    genre, // Col 3
                    ageCalcule, // Col 4
                    nbr, // Col 5
                    "Voir détails" // Col 6
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            bd.fermetureConnexion();
        }
        return rows.toArray(new Object[0][]);
    }


    public boolean supprimerParId(long id) {
        System.out.print("Suppression reussie");

        String sql = "DELETE FROM personne WHERE idPers = '" + id + "'";

        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        boolean success = false;
        try {

            int rows = bd.executeurdeRequeteUpdate(sql);

            success = (rows > 0);
            if (success) {
                System.out.println("✅ Personne " + id + " supprimé avec succès.");
            }

        } catch (Exception e) {
            System.err.println("❌supprimerParId ::  Erreur lors de la suppression de la personne : " + e.getMessage());
        } finally {

            bd.fermetureConnexion();
        }

        return success;
    }

    @Override
    public Personnes inserer2(Personnes entite) {
        return inserer(entite);
    }

    @Override
    public Personnes inserer3(Personnes entite) {
        return inserer(entite);
    }

    @Override
    public List<Personnes> insererPlusieurs(List<Personnes> entites) {
        return null;
    }

    @Override
    public List<Personnes> insererPlusieurs2(List<Personnes> entites) {
        return null;
    }

    @Override
    public List<Personnes> insererPlusieurs3(List<Personnes> entites) {
        return null;
    }

    @Override
    public Personnes modifier(Personnes entite) {
        return null;
    }

    @Override
    public Personnes modifier2(Personnes entite) {
        return modifier(entite);
    }

    @Override
    public Personnes modifier3(Personnes nouveau, Personnes ancien) {
        return modifier(nouveau);
    }

    @Override
    public Personnes modifier4(Personnes nouveau, Personnes ancien) {
        return modifier(nouveau);
    }

    @Override
    public Personnes modifier5(Personnes entite, Object cle) {
        entite.setIdPers((Long) cle);
        return modifier(entite);
    }

    @Override
    public Personnes modifier6(Personnes entite, Object cle) {
        return modifier5(entite, cle);
    }

    @Override
    public List<Personnes> modifierPlusieurs(List<Personnes> entites) {
        return entites.stream()
                .map(this::modifier)
                .collect(Collectors.toList());
    }

    @Override
    public List<Personnes> modifierPlusieurs2(List<Personnes> entites) {
        return modifierPlusieurs(entites);
    }

    @Override
    public List<Personnes> modifierPlusieurs3(List<Personnes> entites, Object[][] cle) {
        for (int i = 0; i < entites.size(); i++) {
            if (i < cle.length && cle[i].length > 0) {
                entites.get(i).setIdPers((Long) cle[i][0]);
            }
        }
        return modifierPlusieurs(entites);
    }

    @Override
    public List<Personnes> modifierPlusieurs4(List<Personnes> entites, Object[][] cle) {
        return modifierPlusieurs3(entites, cle);
    }

    @Override
    public Personnes modifierPartielle(Object cle, Map<String, Object> champs) {
        return null;
    }

    @Override
    public Personnes modifierPartielle2(Object cle, Map<String, Object> champs) {
        return modifierPartielle(cle, champs);
    }

    @Override
    public Personnes modifierPartielle3(Object cle, Map<String, Object> champs) {
        return modifierPartielle(cle, champs);
    }

    @Override
    public void supprimer(long id) {
    }

    @Override
    public void supprimer(Personnes entite) {
        if (entite != null) {
            supprimer(entite.getIdPers());
        }
    }

    @Override
    public void supprimer2(Personnes entite) {
        supprimer(entite);
    }

    @Override
    public void supprimer3(Personnes entite) {
        supprimer(entite);
    }

    @Override
    public void supprimer4(Object cle) {
    }

    @Override
    public void supprimer5(Object cle) {
    }

    @Override
    public void supprimerPlusieurs(Personnes entite) {
    }

    @Override
    public void supprimerPlusieurs2(Personnes entite) {
    }

    @Override
    public void supprimerPlusieurs3(Personnes entite) {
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
        supprimerPlusieursParPlusieursCritere(criteres);
    }

    @Override
    public void supprimerPlusieursParPlusieursCritere3(Map<String, Object> criteres) {
        supprimerPlusieursParPlusieursCritere(criteres);
    }

    @Override
    public void supprimerParIntervalle(Object min, Object max) {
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
    public List<Personnes> rechercherParChamp(String champ, Object valeur) {
        return null;
    }

    @Override
    public List<Personnes> rechercherAvecFiltres(Map<String, Object> criteres) {
        return rechercherAvecFiltres(criteres, 0, Integer.MAX_VALUE);
    }

    @Override
    public List<Personnes> rechercherAvecFiltres(Map<String, Object> criteres, int debut, int nombre) {
        return null;
    }

    public Personnes trouverParOrdonnance(long idMouv) {

        // 1. Construction de la requête SQL simple
        // On utilise cle.toString() car id_pers est numérique
        String sql = "SELECT p.*"
                + " FROM personne p"
                + " INNER JOIN mouvement m ON p.idPers = m.idPersonneMouv"
                + " WHERE m.idMouv = " + idMouv;

        // 2. Initialisation et ouverture de la connexion
        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        try {
            // 3. Exécution de la requête Select
            ResultSet rs = bd.executeurdeRequeteSelect(sql);

            // 4. Si un résultat existe, on transforme la ligne SQL en objet Java
            if (rs != null && rs.next()) {
                return restructureObjet(rs);
            }
        } catch (SQLException e) {
            System.err.println("trouverParOrdonnance(long idMouv) :: Erreur lors de la récupération de la personne : " + e.getMessage());
        } finally {
            // 5. Fermeture impérative de la connexion
            bd.fermetureConnexion();
        }

        return null; // Retourne null si aucune personne n'a été trouvée
    }

    @Override
    public Personnes trouverUn(Object cle) {
        // 1. Construction de la requête SQL simple
        // On utilise cle.toString() car id_pers est numérique
        String sql = "SELECT * FROM personne WHERE idPers = " + cle.toString();

        // 2. Initialisation et ouverture de la connexion
        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        try {
            // 3. Exécution de la requête Select
            ResultSet rs = bd.executeurdeRequeteSelect(sql);

            // 4. Si un résultat existe, on transforme la ligne SQL en objet Java
            if (rs != null && rs.next()) {
                return restructureObjet(rs);
            }
        } catch (SQLException e) {
            System.err.println("trouverUn(Object cle) :: Erreur lors de la récupération de la personne : " + e.getMessage());
        } finally {
            // 5. Fermeture impérative de la connexion
            bd.fermetureConnexion();
        }

        return null; // Retourne null si aucune personne n'a été trouvée
    }

    @Override
    public Personnes trouverUn2(Object cle) {
        return null;
    }

    @Override
    public Personnes trouverUn3(Object cle) {
        return null;
    }

    @Override
    public List<Personnes> trouverPlusieurs() {
        List<Personnes> personnes = new ArrayList<>();
        String sql = "SELECT * FROM personne ORDER BY nomPers";

        // 1. Initialisation via ton moteur de connexion
        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        try {
            // 2. Exécution du Select
            ResultSet rs = bd.executeurdeRequeteSelect(sql);

            if (rs != null) {
                while (rs.next()) {
                    personnes.add(restructureObjet(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("trouverPlusieurs() :: Erreur lors de la récupération de la liste : " + e.getMessage());
        } finally {
            // 4. Fermeture propre de la connexion
            bd.fermetureConnexion();
        }

        return personnes;
    }

    public Object[][] trouverPlusieursParOrdonnances() {
        List<Object[]> rows = new ArrayList<>();

        // Instance de ton service pour calculer l'âge
        String sql = "SELECT p.idPers, p.nomPers, p.genrePers, p.dataNaisPers, m.codeMouv, m.typeMouv, m.dateHeureMouv"
                + " FROM personne p"
                + " INNER JOIN mouvement m ON p.idPers = m.idPersonneMouv"
                + " WHERE m.typeMouv = 'sortie' "
                + " ORDER BY m.dateHeureMouv DESC";

        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        try {
            ResultSet rs = bd.executeurdeRequeteSelect(sql);
            if (rs != null) {
                int index = 1;
                while (rs.next()) {
                    // 1. On récupère la DATE SQL (indispensable car la colonne est de type DATE)
                    java.sql.Date dateNaisSql = rs.getDate("dataNaisPers");

                    // 2. UTILISATION DE TA MÉTHODE dateAge
                    // On passe la date SQL à ton service qui s'occupe du calcul
                    int ageCalcule = DateTraitementServiceAutre.dateAge(dateNaisSql);

                    // 3. Ajout au tableau
                    rows.add(new Object[]{
                        rs.getLong("idPers"), // Col 0
                        index++, // Col 1
                        rs.getString("nomPers"), // Col 2
                        rs.getString("genrePers"), // Col 3
                        ageCalcule, // Col 4 : Résultat de ta méthode dateAge
                        rs.getString("codeMouv"), // Col 5
                        "Effacer de la liste" // Col 6
                    });
                }
            }
        } catch (SQLException e) {
            System.err.println("Object[][] trouverPlusieursParOrdonnances :: Erreur lors de la récupération de la liste : " + e.getMessage());
        } finally {
            bd.fermetureConnexion();
        }

        return rows.toArray(new Object[0][]);
    }

    @Override
    public List<Personnes> trouverPlusieurs2() {
        return trouverPlusieurs();
    }

    @Override
    public List<Personnes> trouverPlusieurs(Object valeur) {
        return rechercherParChamp("nom_pers", valeur);
    }

    @Override
    public List<Personnes> trouverPlusieurs2(Object valeur) {
        return trouverPlusieurs(valeur);
    }

    @Override
    public List<Personnes> trouverPlusieurs3(Object valeur) {
        return trouverPlusieurs(valeur);
    }

    @Override
    public List<Personnes> trouverPlusieurs4(Map<String, Object> critere) {
        return rechercherAvecFiltres(critere);
    }

    @Override
    public List<Personnes> trouverPlusieurs5(Map<String, Object> critere) {
        return trouverPlusieurs4(critere);
    }

    @Override
    public List<Personnes> trouverPlusieurs6(Map<String, Object> critere) {
        return trouverPlusieurs4(critere);
    }

    @Override
    public List<Personnes> trouverPlusieursParIntervalle(List<Personnes> min, List<Personnes> max) {
        return null;
    }

    @Override
    public List<Personnes> trouverPlusieursParIntervalle2(List<Personnes> min, List<Personnes> max) {
        return null;
    }

    @Override
    public List<Personnes> trouverPlusieursParIntervalle3(List<Personnes> min, List<Personnes> max) {
        return trouverPlusieursParIntervalle(min, max);
    }

    @Override
    public List<Personnes> trouverPlusieursParIntervalle(String champTri, boolean ascendant, int page, int taillePage) {
        return null;
    }

    @Override
    public List<Personnes> trouverPlusieursParTri(String champTri, boolean ascendant) {
        return trouverPlusieursParIntervalle(champTri, ascendant, 0, Integer.MAX_VALUE);
    }

    @Override
    public List<Personnes> trouverPlusieursParPagination(int page, int taillePage) {
        return trouverPlusieursParIntervalle("id_pers", true, page, taillePage);
    }

    public Object[][] trouverPlusieursPersonnesAvecOrdonnance() {
        List<Object[]> rows = new ArrayList<>();

        String sql = "SELECT "
                + "    p.idPers, "
                + "    p.nomPers, "
                + "    p.genrePers, "
                + "    p.dataNaisPers, "
                + "    COUNT(m.idMouv) AS nbrMouv "
                + "FROM personne p "
                + "LEFT JOIN mouvement m ON p.idPers = m.idPersonneMouv "
                + "    AND m.typeMouv = 'sortie' "
                + "    AND m.initiateurMouv = 'medecin' "
                + "GROUP BY p.idPers, p.nomPers, p.genrePers, p.dataNaisPers "
                + "ORDER BY p.nomPers ASC ";

        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        try {
            ResultSet rs = bd.executeurdeRequeteSelect(sql);
            int indice = 0;
            while (rs.next()) {
                java.sql.Date dateNaisSql = rs.getDate("dataNaisPers");

                // 2. UTILISATION DE TA MÉTHODE dateAge
                // On passe la date SQL à ton service qui s'occupe du calcul
                int ageCalcule = DateTraitementServiceAutre.dateAge(dateNaisSql);

                // 3. Ajout au tableau
                rows.add(new Object[]{
                    rs.getLong("idPers"), // Col 0
                    indice, // Col 1
                    rs.getString("nomPers"), // Col 2
                    rs.getString("genrePers"), // Col 3
                    ageCalcule, // Col 4 : Résultat de ta méthode dateAge
                    rs.getString("nbrMouv"), // Col 5
                    "Effacer de la liste" // Col 6
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            bd.fermetureConnexion();// Toujours fermer pour libérer les ressources
        }

        return rows.toArray(new Object[0][]);
    }

    // Méthode utilitaire pour mapper un ResultSet vers un objet Personnes
    private Personnes restructureObjet(ResultSet rs) throws SQLException {
        Personnes personne = new Personnes();
        personne.setIdPers(rs.getLong("idPers"));
        personne.setNomPers(rs.getString("nomPers"));
        personne.setGenrePers(rs.getString("genrePers"));

        java.sql.Date dateSql = rs.getDate("dataNaisPers");

        if (dateSql != null) {
            // Si votre objet Personnes attend un java.util.Date :
            java.util.Date dateUtil = new java.util.Date(dateSql.getTime());
            personne.setAgePers(dateUtil);
        }

        personne.setAutreInfoPers(rs.getString("autreInfoPers"));
        return personne;
    }
}
