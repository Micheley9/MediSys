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
public class EmballageProduit {
    private  int idEmb;
    private String  nomEmb;
    private String autreInfo;
   private List<Produit> produitList;
    //

    public EmballageProduit() {
    }

    public EmballageProduit(int idEmb, String nomEmb, String autreInfo) {
        this.idEmb = idEmb;
        this.nomEmb = nomEmb;
        this.autreInfo = autreInfo;
    }
    //

    public int getIdEmb() {
        return idEmb;
    }

    public void setIdEmb(int idEmb) {
        this.idEmb = idEmb;
    }

    public String getNomEmb() {
        return nomEmb;
    }

    public void setNomEmb(String nomEmb) {
        this.nomEmb = nomEmb;
    }

    public String getAutreInfo() {
        return autreInfo;
    }

    public void setAutreInfo(String autreInfo) {
        this.autreInfo = autreInfo;
    }

    public List<Produit> getProduitList() {
        return produitList;
    }

    public void setProduitList(List<Produit> produitList) {
        this.produitList = produitList;
    }

    @Override
    public String toString() {
        return getNomEmb();
    }

}
