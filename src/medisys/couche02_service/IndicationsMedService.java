/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche02_services;

import medisys.couche01_dao.dao.IndicationsMedDAO;
import medisys.couche01_dao.entites.IndicationsMed;

/**
 *
 * @author imanikalumuna
 */
public class IndicationsMedService {
    
    private final IndicationsMedDAO dao;

    public IndicationsMedService() {
        this.dao = new IndicationsMedDAO();
    }
    
    public IndicationsMed insertIndicationMed(IndicationsMed im){
        if(im.getIdLigneSortieIm()<=0) return null;
        return dao.inserer(im);
    }
    
}
