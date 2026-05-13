/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche02_service.entitesServices;

import medisys.couche01_dao.daoEntites.ProduitDAO;
import medisys.couche01_dao.entite.EmballageProduit;
import medisys.couche01_dao.entite.Produit;
import medisys.couche01_dao.entite.Rayon;
import medisys.couche01_dao.modeleOperationBd.DaoModel;
import java.awt.Image;
import java.io.File;
import java.util.Date;
import java.util.List;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import medisys.couche02_service.autreService.ImageTraitementService;

/**
 *
 * @author HP ELITEBOOK
 */
public class ProduitService {

    public Produit inserProduit(long idPro, String nomProd, String nomEmbPtProd, int nbrPcEmbPtProd, int qteProd, int seuilMax, int seuilMin,
            Date dateMaj, String etatProd, String descripProd, EmballageProduit idEmbProd, Rayon idRynProd) {
        DaoModel<Produit> dao = new ProduitDAO();
        Produit prod = new Produit();

        // Validation métier
        if (nomProd == null || nomProd.isEmpty()) {
            throw new RuntimeException("Le nom est obligatoire !!");
        }

        if (seuilMax == 0 || seuilMax < seuilMin) {
            throw new RuntimeException("Le Seuil Max ne peut pas etre inferiere au Seuil Min !!");
        }

        // Affectation des champs
        prod.setIdProd(idPro);
        prod.setNomProd(nomProd);
        prod.setNomEmbPtProd(nomEmbPtProd);
        prod.setNbrPcEmbPtProd(nbrPcEmbPtProd);
        prod.setQteStockProd(qteProd);
        prod.setSeuilMaxProd(seuilMax);
        prod.setSeuilMinProd(seuilMin);
        prod.setDateMajProd(new Date());
        prod.setEtatProd(etatProd);
        prod.setDescriptionProd(descripProd);
        // Objets liés
        prod.setIdEmballageProd(idEmbProd);
        prod.setIdRayonProd(idRynProd);

        // Insertion
        return dao.inserer(prod);

    }

    public Produit modifierProduit(long idPro, String nomProd, String nomEmbPtProd, int nbrPcEmbPtProd, int seuilMax, int seuilMin,
            Date dateMaj, String etatProd, String descripProd, EmballageProduit idEmbProd, Rayon idRynProd) {
        DaoModel<Produit> dao = new ProduitDAO();
        Produit prod = new Produit();
        // Validation métier
        if (nomProd == null || nomProd.isEmpty()) {
            throw new RuntimeException("Le nom est obligatoire !!");
        }
        if (seuilMax == 0 || seuilMax < seuilMin) {
            throw new RuntimeException("Le Seuil Max ne peut pas etre inferiere au Seuil Min !!");
        }
        //
        // Affectation des champs
        prod.setIdProd(idPro);
        prod.setNomProd(nomProd);
        prod.setNomEmbPtProd(nomEmbPtProd);
        prod.setNbrPcEmbPtProd(nbrPcEmbPtProd);
        prod.setSeuilMaxProd(seuilMax);
        prod.setSeuilMinProd(seuilMin);
        prod.setDateMajProd(new Date());
        prod.setEtatProd(etatProd);
        prod.setDescriptionProd(descripProd);
        // Objets liés
        prod.setIdEmballageProd(idEmbProd);
        prod.setIdRayonProd(idRynProd);
        // Modification
        return dao.modifier5(prod, idPro);
    }

    //
    public Produit surpprimerProduit(int idProd) {
        DaoModel<Produit> dao = new ProduitDAO();
        Produit prod = new Produit();
        if (idProd == 0) {
            throw new RuntimeException("Aucun produit");
        }
        prod.setIdProd(idProd);

        return dao.supprimer4(idProd);
    }

    //
    public Produit surpprimerProduitMod(long idProd, String etatProd) {
        ProduitDAO dao = new ProduitDAO();
        Produit prodO = new Produit();

        prodO.setIdProd(idProd);
        prodO.setDateMajProd(new Date());
        prodO.setEtatProd(etatProd);

        return dao.modifierSupp(prodO, idProd);
    }

    //
    public List<Produit> trouverPlusieurs(String dateMajStr) {
        DaoModel<Produit> dao = new ProduitDAO();
        //
        if (dateMajStr == null || dateMajStr.isEmpty()) {
            throw new RuntimeException("La date de recherche est obligatoire !");
        }

        return dao.trouverPlusieurs(dateMajStr);
    }

    //
    public List<Produit> afficherTousProduits() {
        //
        ProduitDAO dao = new ProduitDAO();

        return dao.trouverTous();
    }

    public Produit modificationEntree(long idProd, int qteApprov, Date dateMajProd) {
        DaoModel<Produit> dao = new ProduitDAO();
        //
        if (qteApprov < 0) {
            throw new RuntimeException("Quantité invalide");
        }

        Produit prodOO = dao.trouverUn(idProd);
        if (prodOO == null) {
            throw new RuntimeException("Produit introuvable !");
        }

        int nouveauStock = prodOO.getQteStockProd() + qteApprov;
        //
        prodOO.setQteStockProd(nouveauStock);
        prodOO.setDateMajProd(new Date());
        //
        return dao.modifier6(prodOO, idProd);
    }

    public Produit afficheQte(int idProd) {
        DaoModel<Produit> dao = new ProduitDAO();
        Produit prodOO = dao.trouverUn(idProd);
        //
        int quantiteStockProd = prodOO.getQteStockProd();

        return dao.trouverUn(idProd);
    }

    public Produit modificationEntree2(int idProd, int qteApprov, Date dateMajProd) {
        DaoModel<Produit> dao = new ProduitDAO();
        if (qteApprov <= 0) {
            throw new RuntimeException("Quantité invalide !");
        }

        Produit prodOO = dao.trouverUn(idProd);

        if (prodOO == null) {
            throw new RuntimeException("Produit introuvable !");
        }

        int nouveauStock = prodOO.getQteStockProd() + qteApprov;

        Produit prodO = new Produit();
        prodO.setIdProd(idProd);
        prodO.setQteStockProd(nouveauStock);
        prodO.setDateMajProd(dateMajProd);

        return dao.modifier6(prodO, idProd);
    }

    public List<Produit> rechercheProduit(String nomProd) {
        ProduitDAO prodDao = new ProduitDAO();
        List<Produit> listProd = prodDao.trouverPlusieurs2(nomProd);
        return listProd;
    }

    public boolean enregistrerProduit(Produit prodO, String cheminImage) {
        ProduitDAO produitDAO = new ProduitDAO();

        // Validation métier (Exemple : vérifier si le nom n'est pas vide)
        if (prodO.getNomProd() == null || prodO.getNomProd().trim().isEmpty()) {
            throw new RuntimeException("Le nom du produit est obligatoire.");
        }

        // Vérification de l'image
        if (cheminImage == null || cheminImage.isEmpty()) {
            throw new RuntimeException("Veuillez sélectionner une image pour le produit.");
        }

        if (prodO.getNbrPcEmbPtProd() <= 0) {
            throw new RuntimeException("SLe nombre de pièces ne doit  etre superieur à 0");
        }
        if (prodO.getSeuilMaxProd() <= prodO.getSeuilMinProd()) {
            throw new RuntimeException("Le seuil maximal doit etre toujours superieur au seuiil minimal.");
        }

        File fichierImage = new File(cheminImage);
        if (!fichierImage.exists()) {
            throw new RuntimeException("Le fichier image sélectionné est introuvable.");
        }

        // Appel au DAO pour l'insertion en base de données
        int resultat = produitDAO.inserer2(prodO, cheminImage);

        // Analyse du résultat
        if (resultat > 0) {
            JOptionPane.showMessageDialog(null, "Produit enregistré avec succès !");
            return true;
        } else {
            // Le message d'erreur spécifique est déjà géré par le try-catch du DAO
            JOptionPane.showMessageDialog(null, "ECHECCCCCC !");
            return false;
        }
    }

    //
    public ImageIcon chargerImagePourLabel(Object idProd, JLabel labelCible) {
        // 1. Récupération de l'image brute
        Image img = ProduitDAO.selectImageFixed(idProd);

        // 2. Traitement via la méthode utilitaire
        ImageIcon icon = ImageTraitementService.imageIntoLabel(img, labelCible);

        // 3. Si null (pas d'image), on peut mettre un texte ou une image par défaut
        if (icon == null) {
            labelCible.setIcon(null);
            labelCible.setHorizontalAlignment(SwingConstants.CENTER);
        }

        return icon;
    }
//

    public List<Produit> afficherTousProduitDetail() {
        //
        ProduitDAO dao = new ProduitDAO();

        return dao.trouverTous2();
    }

    //
    public boolean modifierProduit(Produit prodO, String cheminImage) {
        ProduitDAO produitDAO = new ProduitDAO();

        //  Validation métier (Le nom est obligatoire)
        if (prodO.getNomProd() == null || prodO.getNomProd().trim().isEmpty()) {
            throw new RuntimeException("Le nom du produit est obligatoire.");
        }

        //  Vérification de l'image
        // Note : On s'assure qu'un chemin est fourni pour la mise à jour
        if (cheminImage == null || cheminImage.isEmpty()) {
            throw new RuntimeException("Veuillez sélectionner une image pour le produit.");
        }
        if (prodO.getNbrPcEmbPtProd() <= 0) {
            throw new RuntimeException("Le nombre de pièces ne doit  etre superieur à 0 ");
        }
        if (prodO.getSeuilMaxProd() <= prodO.getSeuilMinProd()) {
            throw new RuntimeException("Le seuil maximal doit etre toujours superieur au seuiil minimal.");
        }
        File fichierImage = new File(cheminImage);
        if (!fichierImage.exists()) {
            throw new RuntimeException("Le fichier image sélectionné est introuvable.");
        }

        // Appel au DAO pour la modification en base de données
        // On appelle ici la méthode modifier2 que nous avons créée précédemment
        int resultat = produitDAO.modifier2(prodO, cheminImage);

        // Analyse du résultat
        if (resultat > 0) {
            JOptionPane.showMessageDialog(null, "Produit modifié avec succès !");
            return true;
        } else {
            // Le message d'erreur spécifique est déjà géré par le try-catch du DAO
            JOptionPane.showMessageDialog(null, "ECHECCCCCC de la modification !");
            return false;
        }
    }

    //
    public List<Produit> afficherProduitsParPage(int page, int taillePage) {
        ProduitDAO dao = new ProduitDAO();
        return dao.trouverPlusieursParPagination(page, taillePage);
    }

    //
    public List<Produit> rechercheProduitsParNomPagination(int page, int taillePage, String nomProd) {
        ProduitDAO dao = new ProduitDAO();
        return dao.rechercherParNomEtPagination(nomProd, page, taillePage);
    }

    //
    public int compterProduitsActifs() {
        ProduitDAO dao = new ProduitDAO();
        return dao.compterProduitsActifs();
    }

    //
    public int compterProduitsRupture() {
        ProduitDAO dao = new ProduitDAO();
        return dao.compterProduitsEnRupture();
    }
    //

    public int compterProduitsExpirentDansUnMois() {
        ProduitDAO dao = new ProduitDAO();
        return dao.compterProduitsExpirentDansUnMois();
    }

    //
    public int compterProduitsFaibleStock() {
        ProduitDAO dao = new ProduitDAO();
        return dao.compterProduitsFaibleStock();
    }

    //
    public int compterProduitsExpire() {
        ProduitDAO dao = new ProduitDAO();
        return dao.compterProduitsExpires();
    }

    //==================================
    public List<Produit> produitRuptureFiltre() {
        ProduitDAO dao = new ProduitDAO();
        return dao.produitRuptureFiltre();
    }

    //
    public List<Produit> produitAtteintSeuilMinFiltre() {
        ProduitDAO dao = new ProduitDAO();
        return dao.produitAtteintSeuilMinFiltre();
    }
}
