/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche02_service.entitesServices;

import medisys.couche01_dao.daoEntites.EmballageProduitDAO;
import medisys.couche01_dao.entite.EmballageProduit;
import medisys.couche01_dao.modeleOperationBd.DaoModel;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author HP ELITEBOOK
 */
public class EmballageServise {

    DaoModel<EmballageProduit> dao = new EmballageProduitDAO();
    //Méthode f'insertion 

    public EmballageProduit insererEmballage(int idEmb, String nomEmb, String autreInfoEmb) {
        //
        EmballageProduit emb = new EmballageProduit();
        //
        if (nomEmb.isEmpty()) {
            throw new RuntimeException("LE NOM EST OBLIGATOIRE  !! ");
        }
        if (idEmb == 0) {
            throw new RuntimeException("ID est null !! ");
        }
        emb.setIdEmb(idEmb);
        emb.setNomEmb(nomEmb);
        emb.setAutreInfo(autreInfoEmb);
        //
        return dao.inserer(emb);
    }
//Méthode d'insertion

    public EmballageProduit modifierEmballage(int idEmb, String nomEmb, String autreInfoEmb) {
        //
        EmballageProduit emb = new EmballageProduit();
        //
        if (nomEmb.isEmpty()) {
            throw new RuntimeException("Le nom est vide!!");
        }
        //
        emb.setIdEmb(idEmb);
        emb.setNomEmb(nomEmb);
        emb.setAutreInfo(autreInfoEmb);
        //
        return dao.modifier5(emb,idEmb);
    }

//Méthode Suppression
    public EmballageProduit suppressionEmballage(int idEmb) {
        //
        EmballageProduit emb = new EmballageProduit();
        //
        emb.setIdEmb(idEmb);
        //
        return dao.supprimer4(idEmb);
    }
//Méthode Affiche avec parametre

    public List<EmballageProduit> listeEmballageProduitAvecParametre(String nomEmb) {
        //
        if (nomEmb.isEmpty()) {
            throw new RuntimeException("paramettre vide !!");
        }
        return dao.trouverPlusieurs2(nomEmb);
    }
    //Méthode Affiche 

    public List<EmballageProduit> listeEmballage() {
        //
        return dao.trouverTous();
    }
}
