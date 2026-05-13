/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche02_service.entitesServices;

import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import medisys.couche01_dao.daoEntites.PieceJointeDAO;
import medisys.couche01_dao.daoEntites.ProduitDAO;
import medisys.couche01_dao.entite.PieceJointe;
import medisys.couche02_service.autreService.ImageTraitementService;

/**
 *
 * @author HP ELITEBOOK
 */
public class PieceJointeService {
       public boolean enregistrerPieceJointe(PieceJointe pjO, String cheminImage) {
        //
        PieceJointeDAO pjDao = new PieceJointeDAO();
        // Appel au DAO pour l'insertion en base de données
        int resultat = pjDao.inserer2(pjO, cheminImage);

        // Analyse du résultat
        if (resultat > 0) {
            JOptionPane.showMessageDialog(null, "Image enregistré avec succès !");
            return true;
        } else {
            // Le message d'erreur spécifique est déjà géré par le try-catch du DAO
            JOptionPane.showMessageDialog(null, "ECHEC !");
            return false;
        }
    }
//
        public ImageIcon chargerImagePourLabel(Object idPj, JLabel labelCible) {
//        // 1. Récupération de l'image brute
//        Image img = PieceJointeDAO.selectImageFixed(idPj);
//
//        // 2. Traitement via la méthode utilitaire
//        ImageIcon icon = ImageTraitementService.imageIntoLabel2(img, labelCible);
//
//        // 3. Si null (pas d'image), on peut mettre un texte ou une image par défaut
//        if (icon == null) {
//            labelCible.setIcon(null);
//            labelCible.setHorizontalAlignment(SwingConstants.CENTER);
//        }
//
//        return icon;
    return  null;
    }
       //
           // Appel direct à la méthode DAO
    public static ImageIcon getImageProduit(Object cleO, int page, int taillePage,JLabel labelCible ) {

        // Validation simple
        if (cleO == null) {
            throw new IllegalArgumentException("L'identifiant ne peut pas être null");
        }

        if (page <= 0 || taillePage <= 0) {
            throw new IllegalArgumentException("Page ou taille invalide");
        }

        // Appel DAO
        Image img = PieceJointeDAO.selectImageFixed(cleO, page, taillePage);
        //
         // 2. Traitement via la méthode utilitaire
        ImageIcon icon = ImageTraitementService.imageIntoLabel2(img, labelCible);

         // 3. Si null (pas d'image), on peut mettre un texte ou une image par défaut
        if (icon == null) {
            labelCible.setIcon(null);
            labelCible.setHorizontalAlignment(SwingConstants.CENTER);
        }

        return icon;
    }
}
