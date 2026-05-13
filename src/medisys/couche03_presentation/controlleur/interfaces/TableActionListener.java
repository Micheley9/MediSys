/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package medisys.couche03_presentation.controlleur.interfaces;

/**
 *
 * @author gabriel
 */
public interface TableActionListener {

    void onConsultOrdonnance(Long id, String code, String date, String typeMouv);

    void onSupprimerOrdonnance(Object idMouv, Object codeMouv);
    
    void onSupprimerPers(Object id, String nom);
    
    void onConsultOrdPers(Long id, int nbrOrd);
    void onSupprimerLigne();
}