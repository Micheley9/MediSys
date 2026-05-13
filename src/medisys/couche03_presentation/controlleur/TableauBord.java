/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche03_presentation.controlleur;

import medisys.couche02_service.MouvementsService;
import medisys.couche02_services.PersonneService;

/**
 *
 * @author gabriel
 */
public class TableauBord {
    
    
    public static int ordonnanceAttente(){
        MouvementsService ms = new MouvementsService();
        Object[][] data = ms.trouverParOrdonnanceMedecin();
        
        return data.length;
    }
    
    public static int toutesOrdonnance(){
        MouvementsService ms = new MouvementsService();
        return ms.toutesOrdonnance();
    }
    
    public static int patientConsulterJour(){
        MouvementsService ms = new MouvementsService();
        Object[][] data = ms.trouverOrdonnanceParPeriodeTous("Journalier");
        return data.length;
    }
    
    public static int ordonnanceSemaine(){
        MouvementsService ms = new MouvementsService();
        Object[][] data = ms.trouverOrdonnanceParPeriodeTous("Hebdomadaire");
        return data.length;
    }
    
    public static int patientConsulterSemaine(){
        PersonneService ps = new PersonneService();
        Object[][] data = ps.trouverPatientConsulteParPeriodeTous("Hebdomadaire");
        return data.length;
    }
    
    public static int ordonnanceMois(){
        MouvementsService ms = new MouvementsService();
        Object[][] data = ms.trouverOrdonnanceParPeriodeTous("Mensuel");
        return data.length;
    }

}
