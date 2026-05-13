package medisys.couche01_dao.dao;

import medisys.couche01_dao.entites.Mouvements;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;
import javax.swing.JOptionPane;
import medisys.couche01_dao.connexionDb.MaConnexionBD;
import medisys.couche02_service.autreService.DateTraitementServiceAutre;

public class MouvementsDAO extends ModelDAO<Mouvements> {

    @Override
    public Mouvements inserer(Mouvements m) {

        String datePourSQL = m.getDateMouv().toString().replace("T", " ").split("\\.")[0];

        String sql = "INSERT INTO mouvement (codeMouv, idPersonneMouv, typeMouv, etatMouv, motifMouv, initiateurMouv, autreInfoMouv, dateHeureMouv) VALUES ("
                + "'" + m.getCodeMouv() + "', "
                + m.getIdPersMouv() + ", "
                + "'" + m.getTypeMouv() + "', "
                + "'" + m.getEtatMouv() + "', "
                + "'" + m.getMotifMouv() + "', "
                + "'" + m.getInitiateur() + "', "
                + "'RAS', "
                + "'" + m.getDateMouv().toString().replace("T", " ") + "')";

        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        try {
            // 2. Vérification de la connexion avant d'agir
            long id = bd.executeInsertEtRecupererId(sql);
            m.setIdMouv(id);
            System.out.println("✅ ID généré récupéré : " + id);

        } catch (SQLException e) {
            System.err.println("❌ Erreur lors de la création du mouvement : " + e.getMessage());
        } finally {
            // 3. FERMETURE IMPÉRATIVE (Évite de saturer la base de données)
            bd.fermetureConnexion();
        }

        return m;
    }

    public Mouvements mofierEtat(Mouvements m) {

        String sql = "UPDATE mouvement SET  etatMouv = '" + m.getEtatMouv() + "' WHERE idMouv = " + m.getIdMouv();

        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();
        Mouvements mvt = new Mouvements();
        try {

            long rs = bd.executeurdeRequeteUpdate(sql);

            if (rs > 0) {
                return trouverUn(m.getIdMouv());
            } else {
                System.out.println("Element non trouvé");
            }
        } catch (Exception e) {
            System.err.println("Erreur de mise a jour [LigneSortie :: modifier]: " + e.getMessage());
        } finally {
            bd.fermetureConnexion();
        }
        return null;
    }

    public Object[][] trouverPlusieursOrdonnanceParPersonne(long idPers) {
        List<Object[]> rows = new ArrayList<>();
        String sql = "SELECT * FROM mouvement WHERE idPersonneMouv = " + idPers + " ORDER BY dateHeureMouv DESC";

        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();
        int index = 1;

        try (Statement stmt = bd.getConnection().createStatement(); ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                // Gestion de la date (pour éviter le 0000-00-00 ou null)
                LocalDateTime d = rs.getObject("dateHeureMouv", LocalDateTime.class);
                String dateFormatee = "";
                if (d != null) {
                    dateFormatee = DateTraitementServiceAutre.dateHeureComplete(d);
                }
                // On ajoute la ligne exactement comme tu l'as demandé
                rows.add(new Object[]{
                    rs.getLong("idMouv"), // Index 0 (Technique, à cacher)
                    index++, // Index 1 (Visuel)
                    rs.getString("codeMouv"), // Index 2
                    rs.getString("etatMouv"), // Index 3
                    dateFormatee, // Index 4
                    "Action" // Index 5 (Déclencheur bouton)
                });
            }
        } catch (SQLException e) {
            System.err.println("Erreur DAO Mouvement: " + e.getMessage());
        } finally {
            bd.fermetureConnexion();
        }
        return rows.toArray(new Object[0][]);
    }

    public boolean supprimerParCode(String codeMouv) {
        System.out.print("Suppression reussie");
        // 1. Construction de la requête SQL (attention aux apostrophes autour du code)
        String sql = "DELETE FROM mouvement WHERE codeMouv = '" + codeMouv + "'";

        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        boolean success = false;
        try {
            // On suppose que ta classe possède une méthode pour les mises à jour/suppressions
            // Si elle s'appelle autrement (ex: executeUpdate), adapte le nom ici.
            int rows = bd.executeurdeRequeteUpdate(sql);

            success = (rows > 0);
            if (success) {
                System.out.println("✅ Mouvement " + codeMouv + " supprimé avec succès.");
            }

        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la suppression du mouvement : " + e.getMessage());
        } finally {
            // Toujours fermer comme dans ton exemple
            bd.fermetureConnexion();
        }

        return success;
    }

    public boolean supprimerParId(long idMouv) {
        System.out.print("Suppression reussie");
        // 1. Construction de la requête SQL (attention aux apostrophes autour du code)
        String sql = "DELETE FROM mouvement WHERE idMouv = '" + idMouv + "'";

        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        boolean success = false;
        try {
            // On suppose que ta classe possède une méthode pour les mises à jour/suppressions
            // Si elle s'appelle autrement (ex: executeUpdate), adapte le nom ici.
            int rows = bd.executeurdeRequeteUpdate(sql);

            success = (rows > 0);
            if (success) {
                System.out.println("✅ Mouvement " + idMouv + " supprimé avec succès.");
            }

        } catch (Exception e) {
            System.err.println("❌ Erreur lors de la suppression du mouvement : " + e.getMessage());
        } finally {
            // Toujours fermer comme dans ton exemple
            bd.fermetureConnexion();
        }

        return success;
    }
    
    public Object[][] trouverOrdonnanceParPeriodeTous(String dateDebut, String dateFin) {
        List<Object[]> rows = new ArrayList<>();
        
        StringBuilder sql = new StringBuilder("SELECT m.idMouv, m.codeMouv, p.nomPers, m.etatMouv, m.dateHeureMouv, COUNT(ls.idLs) AS nbrProd "
                + "FROM mouvement m "
                + "INNER JOIN personne p ON m.idPersonneMouv = p.idPers "
                + "LEFT JOIN lignesortie ls ON m.idMouv = ls.idMouvementLs " 
                + "WHERE m.initiateurMouv = 'medecin' AND m.typeMouv = 'sortie' "
        );

        if (dateDebut != null && !dateDebut.isEmpty()) {
            sql.append(" AND m.dateHeureMouv >= '").append(dateDebut).append("' ");
        }
        if (dateFin != null && !dateFin.isEmpty()) {
            sql.append(" AND m.dateHeureMouv <= '").append(dateFin).append("' ");
        }

        sql.append(" GROUP BY m.idMouv, m.codeMouv, p.nomPers, m.etatMouv, m.dateHeureMouv ");
        sql.append(" ORDER BY m.dateHeureMouv DESC ");

        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();
        try {
            int indexVisuel = 1;
            ResultSet rs = bd.executeurdeRequeteSelect(sql.toString());
            while (rs.next()) {
                LocalDateTime d = rs.getObject("dateHeureMouv", LocalDateTime.class);
                String dateAffichage = DateTraitementServiceAutre.dateHeureComplete(d);

                rows.add(new Object[]{
                    rs.getLong("idMouv"), indexVisuel++, rs.getString("codeMouv"),
                    rs.getString("nbrProd"), rs.getString("etatMouv"),
                    dateAffichage, rs.getString("nomPers"), "Action"
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            bd.fermetureConnexion();
        }
        return rows.toArray(new Object[0][]);
    }


    @Override
    public Mouvements trouverUn(Object cle) {

        Mouvements m = new Mouvements();
        String sql = "SELECT * FROM mouvement WHERE idMouv=" + cle;

        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        try {

            ResultSet rs = bd.executeurdeRequeteSelect(sql);
            while (rs.next()) {
                return restructureObjet(rs);
            }
        } catch (SQLException e) {
            System.err.println("Erreur DAO trouverPlusieurs: " + e.getMessage());
        }

        return null;
    }

    @Override
    public void supprimerParIntervalle2(Object min, Object max) {
    }

    public List<Mouvements> trouverParType(String type) {
        return null;
    }

    public List<Mouvements> trouverParIntervalleDate(LocalDate debut, LocalDate fin) {
        // 1. On utilise directement formatDate car elle accepte LocalDate
        // et elle ajoute déjà les apostrophes (')
        String dateDebut = formatDate(debut);
        String dateFin = formatDate(fin);

        // 2. Construction de la requête
        String sql = "SELECT m.*, u.nom_complet as nom_utilisateur FROM mouvement m "
                + "LEFT JOIN utilisateur u ON m.id_utilisateur = u.id "
                + "WHERE m.date_mouv BETWEEN " + dateDebut + " AND " + dateFin + " "
                + "ORDER BY m.date_mouv DESC";

        return executerRequeteListe(sql);
    }

    public Mouvements trouverParUtilisateur(Object cle) {
        // 1. On prépare la clé avec ta fonction espaceString
        // Si cle est un String, elle ajoute les ' '. Si c'est un nombre, 
        // assure-toi de le transformer en String d'abord.
        String valeurFormatee = (cle instanceof String) ? espaceString((String) cle) : cle.toString();

        // 2. Construction de la requête (on injecte la valeur au lieu du ?)
        String sql = "SELECT m.*, u.nom_complet as nom_utilisateur FROM mouvement m "
                + "LEFT JOIN utilisateur u ON m.id_utilisateur = u.id "
                + "WHERE m.id_mouv = " + valeurFormatee;

        // 3. Appel de la méthode (un seul argument désormais)
        List<Mouvements> resultats = executerRequeteListe(sql);

        // 4. Retourne l'objet ou null s'il n'y a rien
        return resultats.isEmpty() ? null : resultats.get(0);
    }

    /**
     * Cette methode renvoie une tableau matriciel qui doit contenir les donnees
     * a bien remplacer dans le tableau correpondant
     *
     * @return Object[][]
     *
     *
     */
    public Object[][] trouverParOrdonnanceMedecin() {
        List<Object[]> rows = new ArrayList<>();
        String sql = "select idMouv, codeMouv, etatMouv, dateHeureMouv from mouvement where initiateurMouv='medecin' and typeMouv='sortie' and etatMouv='attente'";
        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        try {
            int index = 1;

            ResultSet rs = bd.executeurdeRequeteSelect(sql);
            while (rs.next()) {
                LocalDateTime d = rs.getObject("dateHeureMouv", LocalDateTime.class);
                String dateFormatee = "";
                if (d != null) {
                    dateFormatee = DateTraitementServiceAutre.dateHeureComplete(d);
                }
                rows.add(new Object[]{
                    rs.getLong("idMouv"),
                    index++, // Numéro visuel
                    rs.getString("codeMouv"),
                    rs.getString("etatMouv"),
                    dateFormatee,
                    "Action" // Texte pour ton bouton
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rows.toArray(new Object[0][]);
    }
    
    public Object[][] trouverParOrdonnanceMedecinTous() {
        List<Object[]> rows = new ArrayList<>();
        String sql = "select idMouv, codeMouv, etatMouv, dateHeureMouv from mouvement where initiateurMouv='medecin' and typeMouv='sortie'";
        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        try {
            int index = 1;

            ResultSet rs = bd.executeurdeRequeteSelect(sql);
            while (rs.next()) {
                LocalDateTime d = rs.getObject("dateHeureMouv", LocalDateTime.class);
                String dateFormatee = "";
                if (d != null) {
                    dateFormatee = DateTraitementServiceAutre.dateHeureComplete(d);
                }
                rows.add(new Object[]{
                    rs.getLong("idMouv"),
                    index++, // Numéro visuel
                    rs.getString("codeMouv"),
                    rs.getString("etatMouv"),
                    dateFormatee,
                    "Action" // Texte pour ton bouton
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rows.toArray(new Object[0][]);
    }
    
    
    public Object[][] rechercheTextOrdonannce(String saisie, int taillePage, int offset) {
        List<Object[]> rows = new ArrayList<>();
        String recherche = "'%" + saisie + "%'";

        String sql = "SELECT m.idMouv, m.codeMouv, p.nomPers, m.etatMouv, m.dateHeureMouv, COUNT(ls.idLs) AS nbrProd "
                + "FROM mouvement m "
                + "INNER JOIN personne p ON m.idPersonneMouv = p.idPers "
                + "LEFT JOIN lignesortie ls ON m.idMouv = ls.idMouvementLs "
                + "LEFT JOIN produit pr ON ls.idProduitLs = pr.idProd "
                + "WHERE m.initiateurMouv = 'medecin' AND m.typeMouv = 'sortie' "
                + "AND ("
                + "   m.codeMouv LIKE " + recherche
                + "   OR p.nomPers LIKE " + recherche
                + "   OR m.etatMouv LIKE " + recherche
                + "   OR pr.nomProd LIKE " + recherche
                + "   OR m.motifMouv LIKE " + recherche
                + ") "
                + "GROUP BY m.idMouv, m.codeMouv, p.nomPers, m.etatMouv, m.dateHeureMouv "
                + "ORDER BY m.dateHeureMouv DESC "
                + "LIMIT " + taillePage + " OFFSET " + offset;

        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();
        try (ResultSet rs = bd.executeurdeRequeteSelect(sql)) {
            int indexVisuel = offset + 1;
            while (rs.next()) {
                LocalDateTime d = rs.getObject("dateHeureMouv", LocalDateTime.class);
                // Utilisation de ta méthode de formatage jj/mm/aaaa à hh:mm:ss
                String dateAffichage = DateTraitementServiceAutre.dateHeureComplete(d);
                rows.add(new Object[]{
                    rs.getLong("idMouv"),
                    indexVisuel++,
                    rs.getString("codeMouv"),
                    rs.getString("nbrProd"),
                    rs.getString("etatMouv"),
                    dateAffichage,
                    rs.getString("nomPers"),
                    "Action"
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            bd.fermetureConnexion();
        }

        return rows.toArray(new Object[0][]);

    }


    public Object[][] trouverOrdonnancesParStatut(String statut, int page, int taillePage) {
        List<Object[]> rows = new ArrayList<>();
        int offset = (page - 1) * taillePage;

        // Construction de la requête
        String sql = "SELECT m.idMouv, m.codeMouv, p.nomPers, m.etatMouv, m.dateHeureMouv, COUNT(ls.idLs) AS nbrProd "
                + "FROM mouvement m "
                + "INNER JOIN personne p ON m.idPersonneMouv = p.idPers "
                + "LEFT JOIN lignesortie ls ON m.idMouv = ls.idMouvementLs "
                + "WHERE m.initiateurMouv = 'medecin' AND m.typeMouv = 'sortie' ";

        // Ajout dynamique du filtre statut
        if (statut != null && !statut.isEmpty() && !statut.equalsIgnoreCase("Tous")) {
            sql += " AND m.etatMouv = '" + statut + "' ";
        }

        sql += " GROUP BY m.idMouv, m.codeMouv, p.nomPers, m.etatMouv, m.dateHeureMouv "
                + " ORDER BY m.dateHeureMouv DESC LIMIT " + taillePage + " OFFSET " + offset;

        System.out.print("Requette statut : "+ sql);
        
        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();
        try (ResultSet rs = bd.executeurdeRequeteSelect(sql)) {
            int indexVisuel = offset + 1;
            while (rs.next()) {
                LocalDateTime d = rs.getObject("dateHeureMouv", LocalDateTime.class);
                // Utilisation de ta méthode de formatage jj/mm/aaaa à hh:mm:ss
                String dateAffichage = DateTraitementServiceAutre.dateHeureComplete(d);
                rows.add(new Object[]{
                    rs.getLong("idMouv"),
                    indexVisuel++,
                    rs.getString("codeMouv"),
                    rs.getString("nbrProd"),
                    rs.getString("etatMouv"),
                    dateAffichage, // Ta méthode jj/mm/aaaa à hh:mm:ss
                    rs.getString("nomPers"),
                    "Action"
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            bd.fermetureConnexion();
        }

        return rows.toArray(new Object[0][]);
    }

    public Object[][] trouverOrdonnanceParPeriode(String dateDebut, String dateFin, int page, int taillePage) {
        List<Object[]> rows = new ArrayList<>();
        int offset = (page - 1) * taillePage;

        StringBuilder sql = new StringBuilder(
                "SELECT m.idMouv, m.codeMouv, p.nomPers, m.etatMouv, m.dateHeureMouv, COUNT(ls.idLs) AS nbrProd "
                + "FROM mouvement m "
                + "INNER JOIN personne p ON m.idPersonneMouv = p.idPers "
                + "LEFT JOIN lignesortie ls ON m.idMouv = ls.idMouvementLs "
                + "WHERE m.initiateurMouv = 'medecin' AND m.typeMouv = 'sortie' "
        );

        if (dateDebut != null && !dateDebut.isEmpty()) {
            sql.append(" AND m.dateHeureMouv >= '").append(dateDebut).append("' ");
        }
        if (dateFin != null && !dateFin.isEmpty()) {
            sql.append(" AND m.dateHeureMouv <= '").append(dateFin).append("' ");
        }

        sql.append(" GROUP BY m.idMouv, m.codeMouv, p.nomPers, m.etatMouv, m.dateHeureMouv ");
        sql.append(" ORDER BY m.dateHeureMouv DESC ");
        sql.append(" LIMIT ").append(taillePage).append(" OFFSET ").append(offset);

        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();
        try {
            int indexVisuel = offset + 1;
            ResultSet rs = bd.executeurdeRequeteSelect(sql.toString());
            while (rs.next()) {
                LocalDateTime d = rs.getObject("dateHeureMouv", LocalDateTime.class);
                // Utilisation de ta méthode de formatage jj/mm/aaaa à hh:mm:ss
                String dateAffichage = DateTraitementServiceAutre.dateHeureComplete(d);

                rows.add(new Object[]{
                    rs.getLong("idMouv"), indexVisuel++, rs.getString("codeMouv"),
                    rs.getString("nbrProd"), rs.getString("etatMouv"),
                    dateAffichage, rs.getString("nomPers"), "Action"
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            bd.fermetureConnexion();
        }
        return rows.toArray(new Object[0][]);
    }

    public Object[][] trouverOrdonnanceMedecin() {
        List<Object[]> rows = new ArrayList<>();
        String sql = "SELECT m.idMouv, m.codeMouv, p.nomPers, m.etatMouv, m.dateHeureMouv, COUNT(ls.idLs) AS nbrProd "
                + "FROM mouvement m "
                + "INNER JOIN personne p ON m.idPersonneMouv = p.idPers "
                + "LEFT JOIN lignesortie ls ON m.idMouv = ls.idMouvementLs "
                + "WHERE m.initiateurMouv = 'medecin' "
                + "AND m.typeMouv = 'sortie' "
                + "GROUP BY m.idMouv, m.codeMouv, p.nomPers, m.etatMouv, m.dateHeureMouv ORDER BY dateHeureMouv DESC";
        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        try {
            int index = 1;

            ResultSet rs = bd.executeurdeRequeteSelect(sql);
            while (rs.next()) {
                LocalDateTime d = rs.getObject("dateHeureMouv", LocalDateTime.class);
                String dateFormatee = "";
                if (d != null) {
                    dateFormatee = DateTraitementServiceAutre.dateHeureComplete(d);
                }
                rows.add(new Object[]{
                    rs.getLong("idMouv"),
                    index++, // Numéro visuel
                    rs.getString("codeMouv"),
                    rs.getString("nbrProd"),
                    rs.getString("etatMouv"),
                    dateFormatee,
                    rs.getString("nomPers"),
                    "Action" // Texte pour ton bouton
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return rows.toArray(new Object[0][]);
    }

    public Object[][] trouverOrdonnanceIntervalleDate(String dateDebutComplet, String dateFinComplet, int page, int taillePage) {
        List<Object[]> rows = new ArrayList<>();
        int offset = (page - 1) * taillePage;

        StringBuilder sql = new StringBuilder(
                "SELECT m.idMouv, m.codeMouv, p.nomPers, m.etatMouv, m.dateHeureMouv, COUNT(ls.idLs) AS nbrProd "
                + "FROM mouvement m "
                + "INNER JOIN personne p ON m.idPersonneMouv = p.idPers "
                + "LEFT JOIN lignesortie ls ON m.idMouv = ls.idMouvementLs "
                + "WHERE m.initiateurMouv = 'medecin' AND m.typeMouv = 'sortie' "
        );

        // Concaténation pure des arguments fournis
        if (dateDebutComplet != null && !dateDebutComplet.isEmpty()) {
            sql.append(" AND m.dateHeureMouv >= '").append(dateDebutComplet).append("' ");
        }
        if (dateFinComplet != null && !dateFinComplet.isEmpty()) {
            sql.append(" AND m.dateHeureMouv <= '").append(dateFinComplet).append("' ");
        }

        sql.append(" GROUP BY m.idMouv, m.codeMouv, p.nomPers, m.etatMouv, m.dateHeureMouv ");
        sql.append(" ORDER BY m.dateHeureMouv DESC ");
        sql.append(" LIMIT ").append(taillePage).append(" OFFSET ").append(offset);

        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();
        try {
            int indexVisuel = offset + 1;
            ResultSet rs = bd.executeurdeRequeteSelect(sql.toString());
            while (rs.next()) {
                LocalDateTime d = rs.getObject("dateHeureMouv", LocalDateTime.class);
                String dateFormatee = (d != null) ? DateTraitementServiceAutre.dateHeureComplete(d) : "";

                rows.add(new Object[]{
                    rs.getLong("idMouv"),
                    indexVisuel++,
                    rs.getString("codeMouv"),
                    rs.getString("nbrProd"),
                    rs.getString("etatMouv"),
                    dateFormatee,
                    rs.getString("nomPers"),
                    "Action"
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            bd.fermetureConnexion();
        }

        return rows.toArray(new Object[0][]);
    }

    public Object[][] trouverOrdonnanceMedecinFiltree(String dateDebut, String dateFin, String statut, String periode) {
        List<Object[]> rows = new ArrayList<>();

        // 1. Calcul des périodes pour l'année en cours
        if (periode != null && !periode.isEmpty()) {
            LocalDate aujourdhui = LocalDate.now();
            int annee = aujourdhui.getYear();
            dateFin = aujourdhui.toString();

            switch (periode) {
                case "Journalier":
                    dateDebut = aujourdhui.toString();
                    break;
                case "Mensuel":
                    dateDebut = LocalDate.of(annee, aujourdhui.getMonth(), 1).toString();
                    break;
                case "Trimestriel":
                    dateDebut = LocalDate.of(annee, ((aujourdhui.getMonthValue() - 1) / 3) * 3 + 1, 1).toString();
                    break;
                case "Semestriel":
                    dateDebut = LocalDate.of(annee, (aujourdhui.getMonthValue() <= 6) ? 1 : 7, 1).toString();
                    break;
                case "Annuel":
                    dateDebut = LocalDate.of(annee, 1, 1).toString();
                    break;
            }
        }

        // 2. Construction SQL
        StringBuilder sql = new StringBuilder(
                "SELECT m.idMouv, m.codeMouv, p.nomPers, m.etatMouv, m.dateHeureMouv, COUNT(ls.idLs) AS nbrProd "
                + "FROM mouvement m "
                + "INNER JOIN personne p ON m.idPersonneMouv = p.idPers "
                + "LEFT JOIN lignesortie ls ON m.idMouv = ls.idMouvementLs "
                + "WHERE m.initiateurMouv = 'medecin' AND m.typeMouv = 'sortie' "
        );

        if (dateDebut != null && !dateDebut.isEmpty()) {
            sql.append(" AND m.dateHeureMouv >= '").append(dateDebut).append(" 00:00:00' ");
        }
        if (dateFin != null && !dateFin.isEmpty()) {
            sql.append(" AND m.dateHeureMouv <= '").append(dateFin).append(" 23:59:59' ");
        }
        if (statut != null && !statut.isEmpty()) {
            sql.append(" AND m.etatMouv = '").append(statut).append("' ");
        }

        sql.append(" GROUP BY m.idMouv, m.codeMouv, p.nomPers, m.etatMouv, m.dateHeureMouv ORDER BY dateHeureMouv DESC");

        // 3. Exécution
        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();
        try {
            int indexVisuel = 1;
            ResultSet rs = bd.executeurdeRequeteSelect(sql.toString());
            while (rs.next()) {
                LocalDateTime d = rs.getObject("dateHeureMouv", LocalDateTime.class);
                String dateFormatee = (d != null) ? DateTraitementServiceAutre.dateHeureComplete(d) : "";

                rows.add(new Object[]{
                    rs.getLong("idMouv"),
                    indexVisuel++,
                    rs.getString("codeMouv"),
                    rs.getString("nbrProd"),
                    rs.getString("etatMouv"),
                    dateFormatee,
                    rs.getString("nomPers"),
                    "Action"
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            bd.fermetureConnexion();
        }
        return rows.toArray(new Object[0][]);
    }

    public Object[][] trouverOrdonnancePersMedecin(long idPers) {
        List<Object[]> rows = new ArrayList<>();
        // Ajout d'espaces stratégiques au début de chaque ligne pour éviter les collages de mots
        String sql = "SELECT m.idMouv, m.codeMouv, p.nomPers, m.etatMouv, m.dateHeureMouv, COUNT(ls.idLs) AS nbrProd "
                + " FROM mouvement m "
                + " INNER JOIN personne p ON m.idPersonneMouv = p.idPers "
                + " LEFT JOIN lignesortie ls ON m.idMouv = ls.idMouvementLs "
                + " WHERE m.initiateurMouv = 'medecin' "
                + " AND m.typeMouv = 'sortie' AND p.idPers = " + idPers
                + " GROUP BY m.idMouv, m.codeMouv, p.nomPers, m.etatMouv, m.dateHeureMouv";

        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();
        System.out.print(sql);
        try {
            int index = 1;
            ResultSet rs = bd.executeurdeRequeteSelect(sql);
            while (rs.next()) {
                LocalDateTime d = rs.getObject("dateHeureMouv", LocalDateTime.class);
                String dateFormatee = (d != null) ? DateTraitementServiceAutre.dateHeureComplete(d) : "";

                rows.add(new Object[]{
                    rs.getLong("idMouv"),
                    index++, // Numéro visuel
                    rs.getString("codeMouv"),
                    rs.getString("nbrProd"),
                    rs.getString("etatMouv"),
                    dateFormatee,
                    rs.getString("nomPers"),
                    "Action" // Texte pour ton bouton
                });
            }
        } catch (SQLException e) {
            System.err.println("Erreur SQL : " + e.getMessage());
            e.printStackTrace();
        } finally {
            bd.fermetureConnexion(); // N'oublie jamais de fermer la connexion !
        }
        return rows.toArray(new Object[0][]);
    }

    @Override
    public List<Mouvements> trouverPlusieurs() {

        List<Mouvements> liste = new ArrayList<>();
        String sql = "SELECT * FROM mouvement ORDER BY dateHeureMouv DESC";
        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        try {

            ResultSet rs = bd.executeurdeRequeteSelect(sql);
            while (rs.next()) {
                // On délègue la création de l'objet à la méthode mapper:restructureObjet
                liste.add(restructureObjet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Erreur DAO trouverPlusieurs: " + e.getMessage());
        }

        return liste;
    }

    @Override
    public Mouvements modifier(Mouvements entity) {
        // 1. Construction de la requête SQL en injectant directement les valeurs formatées
        String sql = "UPDATE mouvement SET "
                + "typeMouv = " + espaceString(entity.getTypeMouv()) + ", "
                + "date_mouv = " + entity.getDateMouv() + ", "
                + "motif_mouv = " + espaceString(entity.getEtatMouv()) + ", "
                + "autre_info_mouv = " + espaceString(entity.getAutreInfoMouv()) + ", "
                + "id_utilisateur = " + entity.getInitiateur() + " "
                + "WHERE id_mouv = " + entity.getIdMouv();

        // 2. Initialisation de la connexion avant le try
        MaConnexionBD bd = new MaConnexionBD();

        try {
            // Utilisation de ta méthode de mise à jour
            int affectedRows = bd.executeurdeRequeteUpdate(sql);

            if (affectedRows == 0) {
                System.err.println("Aucune mise à jour effectuée : ID introuvable.");
                return null;
            }

            return entity;

        } catch (Exception e) {
            System.err.println("Erreur lors de la modification: " + e.getMessage());
            return null;
        } finally {
            // 3. FERMETURE GARANTIE : Très important pour libérer le serveur
            bd.fermetureConnexion();
        }
    }

    @Override
    public void supprimer(long id) {
        // 1. Construction de la requête SQL directe
        String sql = "DELETE FROM mouvement WHERE idMouv = " + id;

        // 2. Initialisation de la connexion avant le try
        MaConnexionBD bd = new MaConnexionBD();

        try {
            // 3. Exécution de la suppression
            int nbLignes = bd.executeurdeRequeteUpdate(sql);

            if (nbLignes > 0) {
                System.out.println("Mouvement supprimé avec succès.");
            } else {
                System.out.println("Aucun mouvement trouvé avec l'ID : " + id);
            }
        } catch (Exception e) {
            // 4. Gestion de l'erreur (important !)
            System.err.println("Erreur lors de la suppression: " + e.getMessage());
        } finally {
            // 5. Fermeture garantie de la connexion pour le multi-utilisateur
            bd.fermetureConnexion();
        }
    }

    @Override
    public void supprimer(Mouvements entite) {
        if (entite != null && entite.getIdMouv() != 0) {
            // On appelle la méthode qui contient déjà le bloc try-catch-finally
            supprimer(entite.getIdMouv());
        } else {
            // Petit garde-fou au cas où l'objet est vide ou n'a pas d'ID
            System.err.println("Impossible de supprimer : l'entité Mouvement est nulle ou n'a pas d'ID.");
        }
    }

    @Override
    public List<Mouvements> rechercherAvecFiltres(Map<String, Object> criteres) {return null;}

// La gestion de paginations
    @Override
    public List<Mouvements> rechercherAvecFiltres(Map<String, Object> criteres, int debut, int nombre) { return null; }

    public List<Mouvements> searchSimple(String motif, LocalDate debut, LocalDate fin, String type) {
        List<Mouvements> list = new ArrayList<>();
        StringBuilder sql = new StringBuilder(
                "SELECT m.*, u.nom_complet as nom_utilisateur FROM mouvement m "
                + "LEFT JOIN utilisateur u ON m.id_utilisateur = u.id WHERE 1=1 "
        );

        if (motif != null && !motif.trim().isEmpty()) {
            sql.append("AND (LOWER(m.motif_mouv) LIKE LOWER('%").append(motif.replace("'", "''")).append("%') ");
            sql.append("OR LOWER(m.autre_info_mouv) LIKE LOWER('%").append(motif.replace("'", "''")).append("%')) ");
        }
        if (debut != null) {
            sql.append("AND m.date_mouv >= ").append(formatDate(debut)).append(" ");
        }
        if (fin != null) {
            sql.append("AND m.date_mouv <= ").append(formatDate(fin)).append(" ");
        }
        if (type != null && !type.isEmpty()) {
            sql.append("AND m.type_mouv = ").append(espaceString(type)).append(" ");
        }
        sql.append("ORDER BY m.date_mouv DESC");

        MaConnexionBD bd = new MaConnexionBD();
        try {
            ResultSet rs = bd.executeurdeRequeteSelect(sql.toString());
            while (rs.next()) {
                list.add(restructureObjet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Erreur search: " + e.getMessage());
        }
        return list;
    }

    private Mouvements restructureObjet(ResultSet rs) throws SQLException {
        if (rs == null) {
            return null;
        }

        Mouvements m = new Mouvements();
        m.setIdMouv(rs.getLong("idMouv"));
        m.setTypeMouv(rs.getString("typeMouv"));
        m.setCodeMouv(rs.getString("codeMouv"));
        m.setIdPersMouv(rs.getLong("idPersonneMouv"));
        LocalDateTime d = rs.getObject("dateHeureMouv", LocalDateTime.class);
        if (d != null) {
            m.setDateMouv(d);
        }
        m.setEtatMouv(rs.getString("etatMouv"));
        m.setMotifMouv(rs.getString("motifMouv"));
        m.setAutreInfoMouv(rs.getString("autreInfoMouv"));
        m.setInitiateur(rs.getString("initiateurMouv"));
        return m;
    }

    // Méthode utilitaire pour exécuter une requête et retourner une liste de résultats
    private List<Mouvements> executerRequeteListe(String sql) {
// On construit la requête manuellement avec les valeurs échappées
        List<Mouvements> mouvements = new ArrayList<>();

        // On initialise bd avant le try comme tu le préfères
        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        try {
            // Avec Statement, on exécute la String SQL brute directement
            ResultSet rs = bd.executeurdeRequeteSelect(sql);

            while (rs.next()) {
                mouvements.add(restructureObjet(rs));
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de l'exécution de la requête [Statement]: " + e.getMessage());
        } finally {
            // Le bloc finally est CRUCIAL ici pour fermer la connexion
            // même si le ResultSet ou le mapping échoue.
            bd.fermetureConnexion();
        }

        return mouvements;
    }

    // Implémentations des méthodes de suppression multiples
    @Override
    public void supprimerPlusieurs(Mouvements entite) {
        supprimer(entite);
    }

    @Override
    public void supprimerPlusieurs2(Mouvements entite) {
        supprimer(entite);
    }

    @Override
    public void supprimerPlusieurs3(Mouvements entite) {
        supprimer(entite);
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
        supprimerPlusieursParCritere(criteres);
    }

    @Override
    public List<Mouvements> rechercherParChamp(String champ, Object valeur) {
        return null;
    }

    // Implémentations des méthodes manquantes
    @Override
    public Mouvements inserer2(Mouvements entite) {
        return inserer(entite);
    }

    @Override
    public Mouvements inserer3(Mouvements entite) {
        return null;
    }

    @Override
    public List<Mouvements> insererPlusieurs(List<Mouvements> entites) {
        List<Mouvements> result = new ArrayList<>();
        for (Mouvements entite : entites) {
            result.add(inserer(entite));
        }
        return result;
    }

    @Override
    public List<Mouvements> insererPlusieurs2(List<Mouvements> entites) {
        return insererPlusieurs(entites);
    }

    @Override
    public List<Mouvements> insererPlusieurs3(List<Mouvements> entites) {
        return insererPlusieurs(entites);
    }

    @Override
    public Mouvements modifier2(Mouvements entite) {
        return modifier(entite);
    }

    @Override
    public Mouvements modifier3(Mouvements nouveau, Mouvements ancien) {
        return modifier(nouveau);
    }

    @Override
    public Mouvements modifier4(Mouvements nouveau, Mouvements ancien) {
        return modifier(nouveau);
    }

    @Override
    public Mouvements modifier5(Mouvements entite, Object cle) {
        entite.setIdMouv(Long.parseLong(cle.toString()));
        return modifier(entite);
    }

    @Override
    public Mouvements modifier6(Mouvements entite, Object cle) {
        return modifier5(entite, cle);
    }

    @Override
    public List<Mouvements> modifierPlusieurs(List<Mouvements> entites) {
        List<Mouvements> result = new ArrayList<>();
        for (Mouvements entite : entites) {
            result.add(modifier(entite));
        }
        return result;
    }

    @Override
    public List<Mouvements> modifierPlusieurs2(List<Mouvements> entites) {
        return modifierPlusieurs(entites);
    }

    @Override
    public List<Mouvements> modifierPlusieurs3(List<Mouvements> entites, Object[][] cle) {
        return modifierPlusieurs(entites);
    }

    @Override
    public List<Mouvements> modifierPlusieurs4(List<Mouvements> entites, Object[][] cle) {
        return modifierPlusieurs(entites);
    }

    @Override
    public void supprimer2(Mouvements entite) {
        supprimer(entite);
    }

    @Override
    public void supprimer3(Mouvements entite) {
        supprimer(entite);
    }

    @Override
    public void supprimer4(Object cle) {
        if (cle != null) {
            supprimer(Long.parseLong(cle.toString()));
        }
    }

    @Override
    public void supprimer5(Object cle) {
        supprimer4(cle);
    }

    @Override
    public Mouvements modifierPartielle(Object cle, Map<String, Object> champs) {
        return null;
    }

    @Override
    public Mouvements modifierPartielle2(Object cle, Map<String, Object> champs) {
        return modifierPartielle(cle, champs);
    }

    @Override
    public Mouvements modifierPartielle3(Object cle, Map<String, Object> champs) {
        return modifierPartielle(cle, champs);
    }

    @Override
    public void supprimerParIntervalle(Object min, Object max) {
    }

    @Override
    public void supprimerParIntervalle3(Object min, Object max) {
    }

    @Override
    public Mouvements trouverUn2(Object cle) {
        return trouverUn(cle);
    }

    @Override
    public Mouvements trouverUn3(Object cle) {
        return null;
    }

    @Override
    public List<Mouvements> trouverPlusieurs2() {
        return null;
    }

    @Override
    public List<Mouvements> trouverPlusieurs(Object valeur) {
        return null;
    }

    @Override
    public List<Mouvements> trouverPlusieurs2(Object valeur) {
        return null;
    }

    @Override
    public List<Mouvements> trouverPlusieurs3(Object valeur) {
        return null;
    }

    @Override
    public List<Mouvements> trouverPlusieurs4(Map<String, Object> critere) {
        return null;
    }

    @Override
    public List<Mouvements> trouverPlusieurs5(Map<String, Object> critere) {
        return null;
    }

    @Override
    public List<Mouvements> trouverPlusieurs6(Map<String, Object> critere) {
        return null;
    }

    @Override
    public List<Mouvements> trouverPlusieursParIntervalle(List<Mouvements> min, List<Mouvements> max) {
        return trouverPlusieurs();
    }

    @Override
    public List<Mouvements> trouverPlusieursParIntervalle2(List<Mouvements> min, List<Mouvements> max) {
        return trouverPlusieursParIntervalle(min, max);
    }

    @Override
    public List<Mouvements> trouverPlusieursParIntervalle3(List<Mouvements> min, List<Mouvements> max) {
        return trouverPlusieursParIntervalle(min, max);
    }

    @Override
    public List<Mouvements> trouverPlusieursParIntervalle(String champTri, boolean ascendant, int page, int taillePage) {
        return null;
    }

    @Override
    public List<Mouvements> trouverPlusieursParTri(String champTri, boolean ascendant) {
        return null;
    }

    @Override
    public List<Mouvements> trouverPlusieursParPagination(int page, int taillePage) {
        return null;
    }

    public Object[][] trouverPlusieursParPaginations(int page, int taillePage) {
        List<Object[]> rows = new ArrayList<>();

        // Calcul de l'offset (ex: page 1 -> 0, page 2 -> 10)
        int offset = (page - 1) * taillePage;

        // Initialisation de l'index visuel pour qu'il suive la pagination
        int indexVisuel = offset + 1;

        String sql = "SELECT "
                + "    p.idPers, "
                + "    p.nomPers, "
                + "    p.genrePers, "
                + "    p.dataNaisPers, "
                + "    COUNT(m.idMouv) AS nbrProd "
                + "FROM personne p "
                + "LEFT JOIN mouvement m ON p.idPers = m.idPersonneMouv "
                + "    AND m.typeMouv = 'sortie' "
                + "    AND m.initiateurMouv = 'medecin' "
                + "GROUP BY p.idPers, p.nomPers, p.genrePers, p.dataNaisPers "
                + "ORDER BY p.nomPers ASC "
                + "LIMIT " + taillePage + " OFFSET " + offset;

        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        try {
            ResultSet rs = bd.executeurdeRequeteSelect(sql);
            while (rs.next()) {
                // Traitement de la date
                LocalDateTime d = rs.getObject("dateHeureMouv", LocalDateTime.class);
                String dateFormatee = "";
                if (d != null) {
                    dateFormatee = DateTraitementServiceAutre.dateHeureComplete(d);
                }

                // Ajout de la ligne exactement comme tu le souhaites
                rows.add(new Object[]{
                    rs.getLong("idMouv"), // [0] ID caché ou technique
                    indexVisuel++, // [1] Numéro (1, 2, 3...)
                    rs.getString("nomPers"), // [2] Nom du médecin/personne
                    rs.getString("genrePers"),
                    rs.getString("nbrProd"), // [3] Nombre de produits
                    rs.getString("etatMouv"), // [4] État
                    dateFormatee, // [5] Date
                    "Action" // [6] Libellé bouton
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            bd.fermetureConnexion();// Toujours fermer pour libérer les ressources
        }

        return rows.toArray(new Object[0][]);
    }

    public int compterTotalMouvements() {
        String sql = "SELECT COUNT(*) AS total FROM mouvement "
                + "WHERE initiateurMouv = 'medecin' AND typeMouv = 'sortie'";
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
}
