/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche01_dao.entite;

import java.util.Date;
import java.util.List;

/**
 *
 * @author HP ELITEBOOK
 */
public class LigneEntree {

    private long idLgnEntree;
    private int qteLgnEntree;
    private int qteLgnEntreeMouv;
    private Date dateFabProdEntree;
    private Date dateExpProdEntree;
    private Mouvement idMouvementLgnEntree;
    private Produit idProduitLgnEntree;
    //
    private List<IndicationMed> indicationMedList;

    public LigneEntree() {
    }

    public LigneEntree(long idLgnEntree, int qteLgnEntree, int qteLgnEntreeMouv, Date dateFabProdEntree, Date dateExpProdEntree, Mouvement idMouvementLgnEntree, Produit idProduitLgnEntree) {
        this.idLgnEntree = idLgnEntree;
        this.qteLgnEntree = qteLgnEntree;
        this.qteLgnEntreeMouv = qteLgnEntreeMouv;
        this.dateFabProdEntree = dateFabProdEntree;
        this.dateExpProdEntree = dateExpProdEntree;
        this.idMouvementLgnEntree = idMouvementLgnEntree;
        this.idProduitLgnEntree = idProduitLgnEntree;
    }
    //

    public long getIdLgnEntree() {
        return idLgnEntree;
    }

    public void setIdLgnEntree(long idLgnEntree) {
        this.idLgnEntree = idLgnEntree;
    }

    public int getQteLgnEntree() {
        return qteLgnEntree;
    }

    public void setQteLgnEntree(int qteLgnEntree) {
        this.qteLgnEntree = qteLgnEntree;
    }

    public int getQteLgnEntreeMouv() {
        return qteLgnEntreeMouv;
    }

    public void setQteLgnEntreeMouv(int qteLgnEntreeMouv) {
        this.qteLgnEntreeMouv = qteLgnEntreeMouv;
    }

    public Date getDateFabProdEntree() {
        return dateFabProdEntree;
    }

    public void setDateFabProdEntree(Date dateFabProdEntree) {
        this.dateFabProdEntree = dateFabProdEntree;
    }

    public Date getDateExpProdEntree() {
        return dateExpProdEntree;
    }

    public void setDateExpProdEntree(Date dateExpProdEntree) {
        this.dateExpProdEntree = dateExpProdEntree;
    }

    public Mouvement getIdMouvementLgnEntree() {
        return idMouvementLgnEntree;
    }

    public void setIdMouvementLgnEntree(Mouvement idMouvementLgnEntree) {
        this.idMouvementLgnEntree = idMouvementLgnEntree;
    }

    public Produit getIdProduitLgnEntree() {
        return idProduitLgnEntree;
    }

    public void setIdProduitLgnEntree(Produit idProduitLgnEntree) {
        this.idProduitLgnEntree = idProduitLgnEntree;
    }

    public List<IndicationMed> getIndicationMedList() {
        return indicationMedList;
    }

    public void setIndicationMedList(List<IndicationMed> indicationMedList) {
        this.indicationMedList = indicationMedList;
    }

    @Override
    public String toString() {
        return "" + getQteLgnEntree();
    }

}
