/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche02_service.entitesServices;

import medisys.couche01_dao.daoEntites.LigneEntreeDAO;
import medisys.couche01_dao.entite.LigneEntree;
import medisys.couche01_dao.entite.Mouvement;
import medisys.couche01_dao.entite.Produit;
import medisys.couche01_dao.modeleOperationBd.DaoModel;
import java.util.Date;
import java.util.List;

/**
 *
 * @author HP ELITEBOOK
 */
public class LigneEntreeService {

    DaoModel<LigneEntree> dao = new LigneEntreeDAO();

    //
    public LigneEntree insertionLigneEntre(int quantiteLe, int quantiteMouvementLe, Date dateFabricationProdLe, Date dateExpirationProdLe, long idMouvementLe, int idProduitLe) {
        LigneEntree lgnEtrO = new LigneEntree();
        //
        if (quantiteLe <= 0) {
            throw new RuntimeException("La quantité doit etre superieure à 0 !!");
        }
        if (dateExpirationProdLe == null || dateFabricationProdLe == null) {
            throw new RuntimeException("les dates sont obligatoire !!");
        }
        //
        lgnEtrO.setQteLgnEntree(quantiteLe);
        lgnEtrO.setQteLgnEntreeMouv(quantiteMouvementLe);
        lgnEtrO.setDateFabProdEntree(dateFabricationProdLe);
        lgnEtrO.setDateExpProdEntree(dateExpirationProdLe);
        //
        Mouvement Mouv = new Mouvement();
        Mouv.setIdMouv(idMouvementLe);

        Produit prod = new Produit();
        prod.setIdProd(idProduitLe);
        //
        lgnEtrO.setIdMouvementLgnEntree(Mouv);
        lgnEtrO.setIdProduitLgnEntree(prod);

        return dao.inserer(lgnEtrO);
    }

    public List<LigneEntree> insertionPlusieurs(List<LigneEntree> ligneEntree) {

        if (ligneEntree == null || ligneEntree.isEmpty()) {
            throw new RuntimeException("La liste des lignes d'entrée est vide");
        }

        for (LigneEntree ligne : ligneEntree) {

            if (ligne.getQteLgnEntree() <= 0) {
                throw new RuntimeException("La quantité doit être positive");
            }

        }

        LigneEntreeDAO ledao = new LigneEntreeDAO();
        List<LigneEntree> lgnEntList = ledao.insererPlusieurs(ligneEntree);

        if (lgnEntList == null || lgnEntList.isEmpty()) {
            throw new RuntimeException("Échec de l'insertion des lignes d'entrée");
        }

        return lgnEntList;
    }
//
    public List<LigneEntree> trouverPlusieursParCle(long idMouv) {
        //
        LigneEntreeDAO ledao = new LigneEntreeDAO();
        List<LigneEntree> ligneEntrees = ledao.trouverPlusieurs(idMouv);
        return ligneEntrees;
    }
    //
    public List<LigneEntree> produitExpireBientotFiltre() {
        //
        LigneEntreeDAO ledao = new LigneEntreeDAO();
        List<LigneEntree> ligneEntrees = ledao.produitExpireBientotFiltre();
        return ligneEntrees;
    }
    //
    public List<LigneEntree> produitExpireFiltre() {
        //
        LigneEntreeDAO ledao = new LigneEntreeDAO();
        List<LigneEntree> ligneEntrees = ledao.produitExpireFiltre();
        return ligneEntrees;
    }
    //
    public List<LigneEntree> produitExpireEtBientotFiltre() {
        //
        LigneEntreeDAO ledao = new LigneEntreeDAO();
        List<LigneEntree> ligneEntrees = ledao.produitExpireEtBientotFiltre();
        return ligneEntrees;
    }
}
