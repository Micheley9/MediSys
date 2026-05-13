/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche01_dao.connexionDb;

/**
 *
 * @author Stage-DGDP : Developpeurs
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;

public class MaConnexionBD {

    private final String url = "jdbc:mysql://localhost:3306/gestion_medicaments_bd";
    private final String user = "root";
    private final String pwd = "";
    //
    private Connection connexion = null;

    public Connection getConnection() {
        return connexion;
    }

    //
    public MaConnexionBD() {
    }

    //
    public void ouvrirConnexion() {
        try {
            this.connexion = DriverManager.getConnection(this.url, this.user, this.pwd);
            System.out.println("connexion reussie !!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "erreur lors de la connexion " + e.getMessage());
        }
    }

    public ResultSet executeurdeRequeteSelect(String requete) {
        ResultSet rs = null;
        try {
            // .trim() permet d'ignorer les espaces au début de la chaîne
            if (requete.trim().toLowerCase().startsWith("select")) {

                // Note: On ne ferme PAS le Statement ici. 
                // C'est la fermeture de la connexion (ou du Statement par le DAO) 
                // qui libérera les ressources.
                Statement executReq = this.connexion.createStatement();
                rs = executReq.executeQuery(requete);

            } else {
                System.err.println("Erreur : executeurdeRequeteSelect utilisé pour une requête non-SELECT");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur lors de la lecture des données : " + e.getMessage());
        }
        return rs;
    }

    public int executeurdeRequeteUpdate(String requete) {
        int rs = 0;
        try {
            // 1. Vérification de sécurité (optionnelle mais prudente)
            if (!requete.trim().toLowerCase().startsWith("select")) {

                // 2. Création du Statement dans le try pour fermeture automatique
                try (Statement executReq = this.connexion.createStatement()) {
                    rs = executReq.executeUpdate(requete);
                }

            } else {
                System.err.println("Erreur : executeurdeRequeteUpdate utilisé pour un SELECT");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur lors de la mise à jour : " + e.getMessage());
        }
        return rs;
    }

    public long executeInsertEtRecupererId(String sql) throws SQLException { // Passage en long
        try (Statement stm = this.connexion.createStatement()) {
            stm.executeUpdate(sql, Statement.RETURN_GENERATED_KEYS);

            try (ResultSet rs = stm.getGeneratedKeys()) {
                if (rs.next()) {
                    long idGenere = rs.getLong(1); // Utilisation de getLong
                    System.out.println("✅ ID généré en base : " + idGenere);
                    return idGenere;
                }
            }
        } catch (SQLException e) {
            // Le message d'erreur sera capturé ici
            System.err.println("❌ Erreur SQL lors de l'exécution : " + e.getMessage());
            throw e;
        }
        return -1;
    }

    public void fermetureConnexion() {
        try {
            // On vérifie si la connexion existe ET si elle n'est pas déjà fermée
            if (this.connexion != null && !this.connexion.isClosed()) {
                this.connexion.close();
                System.out.println("Connexion fermée avec succès !!");
            }
        } catch (SQLException e) {
            // Utiliser SQLException est plus précis ici que Exception
            JOptionPane.showMessageDialog(null, "Erreur lors de la fermeture : " + e.getMessage());
        }
    }

}
