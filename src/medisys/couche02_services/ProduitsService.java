/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche02_services;

import java.util.List;
import medisys.couche01_dao.dao.ProduitsDAO;
import medisys.couche01_dao.entites.Produits;

/**
 *
 * @author imanikalumuna
 */
public class ProduitsService {


        public List<Produits> trouverPlusieur() {

            ProduitsDAO dao = new ProduitsDAO();            
            return dao.trouverPlusieurs();
        }

    }
