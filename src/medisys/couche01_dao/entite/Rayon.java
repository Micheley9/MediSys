/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche01_dao.entite;

import java.util.List;

/**
 *
 * @author HP ELITEBOOK
 */
public class Rayon {
    private  int idRyn;
    private  String nomRyn;
    private String codeRyn;
    private String descriptionRyn;
    private List <Produit> produitList;
    //
    public Rayon() {
    }

    public Rayon(int idRyn, String nomRyn, String codeRyn, String descriptionRyn) {
        this.idRyn = idRyn;
        this.nomRyn = nomRyn;
        this.codeRyn = codeRyn;
        this.descriptionRyn = descriptionRyn;
        
    }

  
    //

    public int getIdRyn() {
        return idRyn;
    }

    public void setIdRyn(int idRyn) {
        this.idRyn = idRyn;
    }

    public String getNomRyn() {
        return nomRyn;
    }

    public void setNomRyn(String nomRyn) {
        this.nomRyn = nomRyn;
    }

    public String getCodeRyn() {
        return codeRyn;
    }

    public void setCodeRyn(String codeRyn) {
        this.codeRyn = codeRyn;
    }

    public List <Produit> getProduitList() {
        return produitList;
    }

    public void setProduitList(List <Produit> produitList) {
        this.produitList = produitList;
    }

    public String getDescriptionRyn() {
        return descriptionRyn;
    }

    public void setDescriptionRyn(String descriptionRyn) {
        this.descriptionRyn = descriptionRyn;
    }

    @Override
    public String toString() {
        return getNomRyn();
    }
    
    
}
