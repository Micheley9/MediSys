package medisys.couche01_dao.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import medisys.couche01_dao.connexionDb.MaConnexionBD;
import medisys.couche01_dao.entites.Rayons;

public class RayonsDAO extends ModelDAO<Rayons> {

    @Override
    public Rayons inserer(Rayons entity) {
        if (entity == null) {
            return null;
        }

        // 1. Construction de la requête SQL
        String sql = String.format(
                "INSERT INTO rayon (nom_ryn, code_ryn) VALUES (%s, %s)",
                espaceString(entity.getNomRyn()),
                espaceString(entity.getCodeRyn())
        );

        // 2. Utilisation de ton moteur de connexion
        MaConnexionBD bd = new MaConnexionBD();

        try {
            // 3. Exécution et récupération de l'ID généré
            long nouvelId = bd.executeInsertEtRecupererId(sql);

            if (nouvelId != -1) {
                entity.setIdRyn((int) nouvelId);
                System.out.println("Rayon inséré avec succès. ID : " + entity.getIdRyn());
            }
        } catch (Exception e) {
            System.err.println("Erreur lors de la création du rayon : " + e.getMessage());
        } finally {
            // 4. Fermeture impérative de la connexion
            bd.fermetureConnexion();
        }

        return entity;
    }

    @Override
    public Rayons trouverUn(Object cle) {
        // 1. Vérification de la clé
        if (cle == null) {
            return null;
        }

        // 2. Construction de la requête (on convertit l'objet en String pour le SQL)
        String sql = "SELECT * FROM rayon WHERE id_ryn = " + cle.toString();

        // 3. Gestion de la connexion
        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        try {
            // 4. Exécution
            ResultSet rs = bd.executeurdeRequeteSelect(sql);

            // 5. Mapping via ta méthode de restructuration
            if (rs != null && rs.next()) {
                return restructureObjet(rs);
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération du rayon (ID: " + cle + ") : " + e.getMessage());
        } finally {
            // 6. Fermeture impérative de la connexion
            bd.fermetureConnexion();
        }

        return null;
    }

    @Override
    public List<Rayons> trouverPlusieurs() {
        List<Rayons> liste = new ArrayList<>();
        // On garde ton tri par nom, c'est une excellente pratique
        String sql = "SELECT * FROM rayon ORDER BY nom_ryn ASC";

        // 1. Utilisation de ton moteur de connexion
        MaConnexionBD bd = new MaConnexionBD();

        try {
            // 2. Exécution du Select via ton exécuteur
            ResultSet rs = bd.executeurdeRequeteSelect(sql);

            if (rs != null) {
                // 3. Boucle de lecture
                while (rs.next()) {
                    liste.add(restructureObjet(rs));
                }
            }
        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération des rayons : " + e.getMessage());
        } finally {
            // 4. Libération de la ressource
            bd.fermetureConnexion();
        }

        return liste;
    }

    @Override
    public Rayons modifier(Rayons entity) {
        if (entity == null || entity.getIdRyn() <= 0) {
            System.err.println("Modification impossible : Rayon invalide ou sans ID.");
            return null;
        }

        // 1. Construction propre de la requête avec String.format
        String sql = String.format(
                "UPDATE rayon SET nom_ryn = %s, code_ryn = %s WHERE id_ryn = %d",
                espaceString(entity.getNomRyn()),
                espaceString(entity.getCodeRyn()),
                entity.getIdRyn()
        );

        // 2. Utilisation de ton moteur de connexion
        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        try {
            // 3. Exécution de la mise à jour
            int lignesModifiees = bd.executeurdeRequeteUpdate(sql);

            if (lignesModifiees > 0) {
                System.out.println("Rayon ID " + entity.getIdRyn() + " mis à jour avec succès.");
            } else {
                System.out.println("Aucune modification effectuée (ID non trouvé).");
            }
        } catch (Exception e) {
            System.err.println("Erreur lors de la modification du rayon : " + e.getMessage());
        } finally {
            // 4. Fermeture sécurisée de la connexion
            bd.fermetureConnexion();
        }
        return null;
    }

    @Override
    public void supprimer(long id) {
        if (id <= 0) {
            return;
        }

        // 1. Requête SQL
        String sql = "DELETE FROM rayon WHERE id_ryn = " + id;

        // 2. Gestion de la connexion via ton architecture
        MaConnexionBD bd = new MaConnexionBD();
        bd.ouvrirConnexion();

        try {
            // 3. Exécution et retour du nombre de lignes affectées
            int lignesImpactees = bd.executeurdeRequeteUpdate(sql);

            if (lignesImpactees > 0) {
                System.out.println("Rayon ID " + id + " supprimé avec succès.");
            } else {
                System.out.println("Aucun rayon trouvé avec l'ID " + id + ".");
            }
        } catch (Exception e) {
            System.err.println("Erreur lors de la suppression du rayon : " + e.getMessage());
        } finally {
            // 4. Libération impérative de la connexion
            bd.fermetureConnexion();
        }
    }

    private Rayons restructureObjet(ResultSet rs) throws SQLException {
        Rayons r = new Rayons();
        r.setIdRyn(rs.getInt("id_ryn"));
        r.setNomRyn(rs.getString("nom_ryn"));
        r.setCodeRyn(rs.getString("code_ryn"));
        return r;
    }

    @Override
    public Rayons inserer2(Rayons entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Rayons inserer3(Rayons entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayons> insererPlusieurs(List<Rayons> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayons> insererPlusieurs2(List<Rayons> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayons> insererPlusieurs3(List<Rayons> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Rayons modifier2(Rayons entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Rayons modifier3(Rayons nouveau, Rayons ancien) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Rayons modifier4(Rayons nouveau, Rayons ancien) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Rayons modifier5(Rayons entite, Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Rayons modifier6(Rayons entite, Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayons> modifierPlusieurs(List<Rayons> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayons> modifierPlusieurs2(List<Rayons> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayons> modifierPlusieurs3(List<Rayons> entites, Object[][] cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayons> modifierPlusieurs4(List<Rayons> entites, Object[][] cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Rayons modifierPartielle(Object cle, Map<String, Object> champs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Rayons modifierPartielle2(Object cle, Map<String, Object> champs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Rayons modifierPartielle3(Object cle, Map<String, Object> champs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimer(Rayons entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimer2(Rayons entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimer3(Rayons entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimer4(Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimer5(Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieurs(Rayons entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieurs2(Rayons entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieurs3(Rayons entite) {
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
    public List<Rayons> rechercherParChamp(String champ, Object valeur) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayons> rechercherAvecFiltres(Map<String, Object> criteres) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayons> rechercherAvecFiltres(Map<String, Object> criteres, int debut, int nombre) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Rayons trouverUn2(Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Rayons trouverUn3(Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayons> trouverPlusieurs2() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayons> trouverPlusieurs(Object valeur) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayons> trouverPlusieurs2(Object valeur) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayons> trouverPlusieurs3(Object valeur) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayons> trouverPlusieurs4(Map<String, Object> critere) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayons> trouverPlusieurs5(Map<String, Object> critere) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayons> trouverPlusieurs6(Map<String, Object> critere) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayons> trouverPlusieursParIntervalle(List<Rayons> min, List<Rayons> max) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayons> trouverPlusieursParIntervalle2(List<Rayons> min, List<Rayons> max) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayons> trouverPlusieursParIntervalle3(List<Rayons> min, List<Rayons> max) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayons> trouverPlusieursParIntervalle(String champTri, boolean ascendant, int page, int taillePage) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayons> trouverPlusieursParTri(String champTri, boolean ascendant) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Rayons> trouverPlusieursParPagination(int page, int taillePage) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
