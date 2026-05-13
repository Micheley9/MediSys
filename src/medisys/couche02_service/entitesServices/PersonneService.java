/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche02_service.entitesServices;

import medisys.couche01_dao.daoEntites.PersonneDAO;
import medisys.couche01_dao.entite.Personne;
import medisys.couche01_dao.modeleOperationBd.DaoModel;

/**
 *
 * @author HP ELITEBOOK
 */
public class PersonneService {
    DaoModel<Personne> dao = new PersonneDAO();
    //
    public Personne insertionPersonne(long idPers, String nomPers, String genrePes, String autreInfoPes){
        Personne persO = new Personne();
        if (nomPers == null) {
            throw new RuntimeException("Le nom est vide");
        } 
        //
        persO.setIdPers(idPers);
        persO.setNomPers(nomPers);
        persO.setGenrePers(genrePes);
        persO.setAutreInfoPes(autreInfoPes);
        //
        return  dao.inserer(persO);
    }
    
}
