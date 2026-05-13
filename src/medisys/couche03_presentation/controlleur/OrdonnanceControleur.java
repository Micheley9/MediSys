/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche03_presentation.controlleur;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import medisys.couche02_service.autreService.DateTraitementServiceAutre;
import medisys.couche03_presentation.controlleur.interfaces.IOrdonnanceEntete;

/**
 *
 * @author imanikalumuna
 */
public class OrdonnanceControleur {

    /**
     * @param <T> Le type de la fenêtre (doit être une JFrame et implémenter
     * IOrdonnance)
     * @param frame La fenêtre générique
     */
    public static <T extends javax.swing.JFrame & IOrdonnanceEntete> void afficherEntete(T frame, String num, String nom, String date) {
        if (frame == null) {
            return;
        }

        // Dans ta méthode :
        try {
            // Transforme "yyyy-mm-dd" en objet date
            LocalDate localDate = LocalDate.parse(date);
            // Formate en "dd/mm/yyyy"
            String dateFr = localDate.format(DateTimeFormatter.ofPattern("dd/MM/yyyy à HH:mm:ss"));
        } catch (Exception e) {
            // En cas d'erreur, on affiche la date brute pour ne pas faire planter le programme
            frame.getTxtDateCreation().setText(date);
        }

        // Grâce au Generic borné, Java autorise l'accès aux méthodes de l'interface
        frame.getTxtNumOrdonnance().setText(num);
        frame.getTxtNomPatient().setText(nom);

    }
    
    
}
