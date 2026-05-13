/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package medisys.couche03_presentation.controlleur.interfaces;

import javax.swing.JLabel;

/**
 *
 * @author imanikalumuna
 */
public interface IOrdonnanceEntete {
    JLabel getTxtNumOrdonnance();
    JLabel getTxtNomPatient();
    JLabel getTxtDateCreation();
}
