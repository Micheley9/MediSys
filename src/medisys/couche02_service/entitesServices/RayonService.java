/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche02_service.entitesServices;

import medisys.couche01_dao.daoEntites.RayonDAO;
import medisys.couche01_dao.entite.Rayon;
import medisys.couche01_dao.modeleOperationBd.DaoModel;
import java.util.List;

/**
 *
 * @author HP ELITEBOOK
 */
public class RayonService {

    DaoModel<Rayon> dao = new RayonDAO();

    //
    public Rayon insererRayon(int idRyn, String nomRyn, String codeRyn, String descriptionRyn) {
        Rayon ryn = new Rayon();
        //
        if (nomRyn == null) {
            throw new RuntimeException("Le nom est vide !!");
        }
        if (codeRyn == null) {
            throw new RuntimeException("Le code est vide !!");
        }

        ryn.setIdRyn(idRyn);
        ryn.setNomRyn(nomRyn);
        ryn.setCodeRyn(codeRyn);
        ryn.setDescriptionRyn(descriptionRyn);

        return dao.inserer(ryn);
    }

    public List<Rayon> touverTous() {
        //
        RayonDAO rynDao = new RayonDAO();
        //
        List<Rayon> listRyn = rynDao.trouverTous();
        //
        return listRyn;
    }
}
