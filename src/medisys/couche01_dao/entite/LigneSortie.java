/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche01_dao.entite;

import java.util.Date;

/**
 *
 * @author HP ELITEBOOK
 */
public class LigneSortie {
   private  long idLgnSortie;
   private int qteLgnSortie;
   private Date dateFabProdSortie;
   private Date dateExpProdSortie;
   private Date dateLgnSortie;
   private Mouvement idMouvementLgnSortie;
   private Produit idProduitLgnSortie;
   //

    public LigneSortie() {
    }

    public LigneSortie(long idLgnSortie, int qteLgnSortie, Date dateFabProdSortie, Date dateExpProdSortie, Date dateLgnSortie, Mouvement idMouvementLgnSortie, Produit idProduitLgnSortie) {
        this.idLgnSortie = idLgnSortie;
        this.qteLgnSortie = qteLgnSortie;
        this.dateFabProdSortie = dateFabProdSortie;
        this.dateExpProdSortie = dateExpProdSortie;
        this.dateLgnSortie = dateLgnSortie;
        this.idMouvementLgnSortie = idMouvementLgnSortie;
        this.idProduitLgnSortie = idProduitLgnSortie;
    }

    public long getIdLgnSortie() {
        return idLgnSortie;
    }

    public void setIdLgnSortie(long idLgnSortie) {
        this.idLgnSortie = idLgnSortie;
    }

    public int getQteLgnSortie() {
        return qteLgnSortie;
    }

    public void setQteLgnSortie(int qteLgnSortie) {
        this.qteLgnSortie = qteLgnSortie;
    }

    public Date getDateFabProdSortie() {
        return dateFabProdSortie;
    }

    public void setDateFabProdSortie(Date dateFabProdSortie) {
        this.dateFabProdSortie = dateFabProdSortie;
    }

    public Date getDateExpProdSortie() {
        return dateExpProdSortie;
    }

    public void setDateExpProdSortie(Date dateExpProdSortie) {
        this.dateExpProdSortie = dateExpProdSortie;
    }

    public Date getDateLgnSortie() {
        return dateLgnSortie;
    }

    public void setDateLgnSortie(Date dateLgnSortie) {
        this.dateLgnSortie = dateLgnSortie;
    }

    public Mouvement getIdMouvementLgnSortie() {
        return idMouvementLgnSortie;
    }

    public void setIdMouvementLgnSortie(Mouvement idMouvementLgnSortie) {
        this.idMouvementLgnSortie = idMouvementLgnSortie;
    }

    public Produit getIdProduitLgnSortie() {
        return idProduitLgnSortie;
    }

    public void setIdProduitLgnSortie(Produit idProduitLgnSortie) {
        this.idProduitLgnSortie = idProduitLgnSortie;
    }
   
}
