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
public class Produit {
    private long idProd;
    private String nomProd;
    private  String nomEmbPtProd;
    private  int nbrPcEmbPtProd;
    private int qteStockProd;
    private int seuilMaxProd;
    private int seuilMinProd;
    private Date dateMajProd;
    private String etatProd;
    private String descriptionProd;
    private EmballageProduit idEmballageProd;
    private Rayon idRayonProd;
    private byte [] imageProd;
    private List<LigneEntree> ligneEntreeList;
    private  List<LigneSortie>  ligneSortieList;
    //

    public Produit() {
    }

    public Produit(long idProd, String nomProd, String nomEmbPtProd, int nbrPcEmbPtProd, int qteStockProd, int seuilMaxProd, int seuilMinProd, Date dateMajProd, String etatProd, String descriptionProd, EmballageProduit idEmballageProd, Rayon idRayonProd, byte[] imageProd) {
        this.idProd = idProd;
        this.nomProd = nomProd;
        this.nomEmbPtProd = nomEmbPtProd;
        this.nbrPcEmbPtProd = nbrPcEmbPtProd;
        this.qteStockProd = qteStockProd;
        this.seuilMaxProd = seuilMaxProd;
        this.seuilMinProd = seuilMinProd;
        this.dateMajProd = dateMajProd;
        this.etatProd = etatProd;
        this.descriptionProd = descriptionProd;
        this.idEmballageProd = idEmballageProd;
        this.idRayonProd = idRayonProd;
        this.imageProd = imageProd;
    }

  
    //

    public long getIdProd() {
        return idProd;
    }

    public void setIdProd(long idProd) {
        this.idProd = idProd;
    }

    public String getNomProd() {
        return nomProd;
    }

    public void setNomProd(String nomProd) {
        this.nomProd = nomProd;
    }

    public int getQteStockProd() {
        return qteStockProd;
    }

    public void setQteStockProd(int qteStockProd) {
        this.qteStockProd = qteStockProd;
    }

    public int getSeuilMaxProd() {
        return seuilMaxProd;
    }

    public void setSeuilMaxProd(int seuilMaxProd) {
        this.seuilMaxProd = seuilMaxProd;
    }

    public int getSeuilMinProd() {
        return seuilMinProd;
    }

    public void setSeuilMinProd(int seuilMinProd) {
        this.seuilMinProd = seuilMinProd;
    }

    public Date getDateMajProd() {
        return dateMajProd;
    }

    public void setDateMajProd(Date dateMajProd) {
        this.dateMajProd = dateMajProd;
    }

    public String getEtatProd() {
        return etatProd;
    }

    public void setEtatProd(String etatProd) {
        this.etatProd = etatProd;
    }

    public String getDescriptionProd() {
        return descriptionProd;
    }

    public void setDescriptionProd(String descriptionProd) {
        this.descriptionProd = descriptionProd;
    }

    public EmballageProduit getIdEmballageProd() {
        return idEmballageProd;
    }

    public void setIdEmballageProd(EmballageProduit idEmballageProd) {
        this.idEmballageProd = idEmballageProd;
    }

    public Rayon getIdRayonProd() {
        return idRayonProd;
    }

    public void setIdRayonProd(Rayon idRayonProd) {
        this.idRayonProd = idRayonProd;
    }

    public List<LigneEntree> getLigneEntreeList() {
        return ligneEntreeList;
    }

    public void setLigneEntreeList(List<LigneEntree> ligneEntreeList) {
        this.ligneEntreeList = ligneEntreeList;
    }

    public List<LigneSortie> getLigneSortieList() {
        return ligneSortieList;
    }

    public void setLigneSortieList(List<LigneSortie> ligneSortieList) {
        this.ligneSortieList = ligneSortieList;
    }

    public String getNomEmbPtProd() {
        return nomEmbPtProd;
    }

    public int getNbrPcEmbPtProd() {
        return nbrPcEmbPtProd;
    }

    public void setNbrPcEmbPtProd(int nbrPcEmbPtProd) {
        this.nbrPcEmbPtProd = nbrPcEmbPtProd;
    }

    public void setNomEmbPtProd(String nomEmbPtProd) {
        this.nomEmbPtProd = nomEmbPtProd;
    }

    public byte [] getImageProd() {
        return imageProd;
    }

    public void setImageProd(byte[] imageProd) {
        this.imageProd = imageProd;
    }
    

    @Override
    public String toString() {
        return getNomProd();
    }
    
}
