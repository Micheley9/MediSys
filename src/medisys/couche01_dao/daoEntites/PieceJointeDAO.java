/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche01_dao.daoEntites;

import java.awt.Image;
import java.io.File;
import java.io.FileInputStream;
import java.sql.Blob;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import medisys.couche01_dao.entite.PieceJointe;
import medisys.couche01_dao.modeleOperationBd.DaoModel;
import java.util.List;
import java.util.Map;
import javax.imageio.ImageIO;
import javax.swing.JOptionPane;
import medisys.couche01_dao.entite.Mouvement;
import medisys.couche01_dao.entite.Produit;
import medisys.couche02_service.autreService.DateTraitement;

/**
 *
 * @author HP ELITEBOOK
 */
public class PieceJointeDAO extends DaoModel<PieceJointe> {
    
    @Override
    public PieceJointe inserer(PieceJointe entite) {
        PieceJointe pjO = new PieceJointe();
        try {
            String requete = "INSERT INTO piecejointe ( idPj, nomPj, pieceJointePj, urlPj, idMouvementPj) VALUES (?,?, ?,? ,?) ";
        } catch (Exception e) {
        }
        return pjO;
    }
    
    @Override
    public PieceJointe inserer2(PieceJointe entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public PieceJointe inserer3(PieceJointe entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public List<PieceJointe> insererPlusieurs(List<PieceJointe> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public List<PieceJointe> insererPlusieurs2(List<PieceJointe> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public List<PieceJointe> insererPlusieurs3(List<PieceJointe> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public PieceJointe modifier(PieceJointe entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public PieceJointe modifier2(PieceJointe entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public PieceJointe modifier3(PieceJointe nouveau, PieceJointe ancien) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public PieceJointe modifier4(PieceJointe nouveau, PieceJointe ancien) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public PieceJointe modifier5(PieceJointe entite, Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public PieceJointe modifier6(PieceJointe entite, Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public List<PieceJointe> modifierPlusieurs(List<PieceJointe> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public List<PieceJointe> modifierPlusieurs2(List<PieceJointe> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public List<PieceJointe> modifierPlusieurs3(List<PieceJointe> entites, Object[][] cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public List<PieceJointe> modifierPlusieurs4(List<PieceJointe> entites, Object[][] cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public PieceJointe modifierPartielle(Object cle, Map<String, Object> champs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public PieceJointe modifierPartielle2(Object cle, Map<String, Object> champs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public PieceJointe modifierPartielle3(Object cle, Map<String, Object> champs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public PieceJointe supprimer(PieceJointe entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public PieceJointe upprimer2(PieceJointe entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public PieceJointe supprimer3(PieceJointe entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public PieceJointe supprimer4(Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public PieceJointe supprimer5(Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public void supprimerPlusieurs(PieceJointe entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public void supprimerPlusieurs2(PieceJointe entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public void supprimerPlusieurs3(PieceJointe entite) {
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
    public List<PieceJointe> rechercherParChamp(String champ, Object valeur) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public List<PieceJointe> rechercherAvecFiltres(Map<String, Object> criteres) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public List<PieceJointe> rechercherAvecFiltres(Map<String, Object> criteres, int debut, int nombre) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public List<PieceJointe> rechercherParRequete(String requete, Object... parametres) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public PieceJointe trouverUn(Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public PieceJointe trouverUn2(Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public PieceJointe trouverUn3(Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public List<PieceJointe> trouverTous() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public List<PieceJointe> trouverTous2() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public List<PieceJointe> trouverPlusieurs(Object valeur) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public List<PieceJointe> trouverPlusieurs2(Object valeur) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public List<PieceJointe> trouverPlusieurs3(Object valeur) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public List<PieceJointe> trouverPlusieurs4(Map<String, Object> critere) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public List<PieceJointe> trouverPlusieurs5(Map<String, Object> critere) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public List<PieceJointe> trouverPlusieurs6(Map<String, Object> critere) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public List<PieceJointe> trouverPlusieursParIntervalle(List<PieceJointe> min, List<PieceJointe> max) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public List<PieceJointe> trouverPlusieursParIntervalle2(List<PieceJointe> min, List<PieceJointe> max) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public List<PieceJointe> trouverPlusieursParIntervalle3(List<PieceJointe> min, List<PieceJointe> max) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public List<PieceJointe> trouverPlusieursParIntervalle(String champTri, boolean ascendant, int page, int taillePage) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public List<PieceJointe> trouverPlusieursParTri(String champTri, boolean ascendant) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    @Override
    public List<PieceJointe> trouverPlusieursParPagination(int page, int taillePage) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    public int inserer2(PieceJointe entite, String cheminFichier) {
        // On reçoit le cheminFichier depuis l'interface ou le service
        int resultat = 0;
        String url = "jdbc:mysql://localhost:3306/gestion_medicaments_bd";
        String login = "root";
        String pwd = "";
        
        try {
            // 1. Récupération des IDs des objets liés
            long idMouv = entite.getIdMouvementPcj().getIdMouv();

            // 2. Connexion
            Connection con = DriverManager.getConnection(url, login, pwd);

            // 3. Préparation de la requête
            String requete = "INSERT INTO piecejointe ( idPj, nomPj, pieceJointePj, urlPj, idMouvementPj) VALUES (?,?, ?,? ,?) ";
            PreparedStatement prep = con.prepareStatement(requete);

            // 4. Traitement de l'image (C'est ici que le DAO transforme le fichier en flux binaire)
            File f = new File(cheminFichier);
            FileInputStream stream = new FileInputStream(f);

            // 5. Remplissage des paramètres (Attention à bien mapper chaque champ)
            prep.setLong(1, entite.getIdPcJ());
            prep.setString(2, entite.getNomPcJ());
            //
            // C'est ici que l'image est injectée dans la colonne BLOB
            prep.setBinaryStream(3, stream, (int) f.length());
            //
            prep.setString(4, entite.getUrlPcJ());     // Nombre de pièces
            prep.setLong(5, idMouv);

            // 6. Exécution
            resultat = prep.executeUpdate();

            // Fermeture des ressources
            stream.close();
            prep.close();
            con.close();
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : PieceJointeDAO :: inserer avec image \n " + e.getMessage());
        }
        return resultat;
    }
//

    public static Image selectImageFixed(Object cleO, int page, int taillePage) {
        Image img = null;
        int offset = (page - 1) * taillePage;
        //
        String req = "SELECT pieceJointePj FROM piecejointe WHERE idMouvementPj = ? LIMIT LIMIT ? OFFSET ?";
        
        try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/gestion_medicaments_bd", "root", ""); PreparedStatement prep = con.prepareStatement(req)) {
            
            prep.setObject(1, cleO);
            prep.setInt(2, taillePage);
            prep.setInt(3, offset);
            try (ResultSet rs = prep.executeQuery()) {
                if (rs.next()) {
                    Blob blob = rs.getBlob("pieceJointePj");
                    if (blob != null && blob.length() > 0) {
                        img = ImageIO.read(blob.getBinaryStream());
                    }
                }
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "DAO Image Error: " + e.getMessage());
        }
        return img; // Retourne null si pas d'image, sans faire planter l'appli
    }

    //
    public static List<PieceJointe> selectPieceJointesParMouvement(Object cleO, int page, int taillePage) {
        
        List<PieceJointe> liste = new ArrayList<>();
        int offset = (page - 1) * taillePage;
        
        String req = "SELECT idPcJ, nomPcJ, pieceJointePj, urlPcJ, idMouvementPj "
                + "FROM piecejointe WHERE idMouvementPj = ? LIMIT ? OFFSET ?";
        
        try (Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/gestion_medicaments_bd", "root", ""); PreparedStatement prep = con.prepareStatement(req)) {
            
            prep.setObject(1, cleO);
            prep.setInt(2, taillePage);
            prep.setInt(3, offset);
            
            try (ResultSet rs = prep.executeQuery()) {
                
                while (rs.next()) {
                    
                    PieceJointe pj = new PieceJointe();
                    
                    pj.setIdPcJ(rs.getLong("idPcJ"));
                    pj.setNomPcJ(rs.getString("nomPcJ"));
                    pj.setUrlPcJ(rs.getString("urlPcJ"));

                    // Récupération image en byte[]
                    Blob blob = rs.getBlob("pieceJointePj");
                    if (blob != null && blob.length() > 0) {
                        pj.setPieceJointePcJ(blob.getBytes(1, (int) blob.length()));
                    }

                    // Gestion du mouvement (simplifiée)
                    long idMouv = rs.getLong("idMouvementPj"); // adapte selon ton modèle
                    pj.setIdMouvementPcj(new MouvementDAO().trouverUn(idMouv));
                    
                    liste.add(pj);
                }
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "DAO Error: " + e.getMessage());
        }
        
        return liste;
    }
}
