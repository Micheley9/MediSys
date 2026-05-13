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
public class Mouvement {

    private long idMouv;
    private String typeMouv;
    private Date dateMouv;
    private String motifMouv;
    private String codeMouv;
    private String etatMouv;
    private String intiateurMouv;
    private String autreInfoMouv;
    private Personne idPersonneMouv;
    private long nbLigneEntree;
    private List<LigneEntree> ligneEntreeList;
    private List<LigneSortie> ligneSortieList;
    private  List<PieceJointe>  pieceJointeList;
    //

    public Mouvement() {
    }

    public Mouvement(long idMouv, String typeMouv, String codeMouv ,Date dateMouv, String motifMouv, String etatMouv, String intiateurMouv, String autreInfoMouv, Personne idPersonneMouv,long nbLigneEntree) {
        this.idMouv = idMouv;
        this.typeMouv = typeMouv;
        this.dateMouv = dateMouv;
        this.motifMouv = motifMouv;
        this.etatMouv = etatMouv;
        this.intiateurMouv = intiateurMouv;
        this.autreInfoMouv = autreInfoMouv;
        this.idPersonneMouv = idPersonneMouv;
        this.codeMouv = codeMouv;
    }

    
//

    public long getIdMouv() {
        return idMouv;
    }

    public void setIdMouv(long idMouv) {
        this.idMouv = idMouv;
    }

    public String getTypeMouv() {
        return typeMouv;
    }

    public void setTypeMouv(String typeMouv) {
        this.typeMouv = typeMouv;
    }

    public Date getDateMouv() {
        return dateMouv;
    }

    public void setDateMouv(Date dateMouv) {
        this.dateMouv = dateMouv;
    }

    public String getMotifMouv() {
        return motifMouv;
    }

    public void setMotifMouv(String motifMouv) {
        this.motifMouv = motifMouv;
    }

    public String getAutreInfoMouv() {
        return autreInfoMouv;
    }

    public void setAutreInfoMouv(String autreInfoMouv) {
        this.autreInfoMouv = autreInfoMouv;
    }

    public Personne getIdPersonneMouv() {
        return idPersonneMouv;
    }

    public void setIdPersonneMouv(Personne idPersonneMouv) {
        this.idPersonneMouv = idPersonneMouv;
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

    public List<PieceJointe> getPieceJointeList() {
        return pieceJointeList;
    }

    public void setPieceJointeList(List<PieceJointe> pieceJointeList) {
        this.pieceJointeList = pieceJointeList;
    }

    public String getEtatMouv() {
        return etatMouv;
    }

    public void setEtatMouv(String etatMouv) {
        this.etatMouv = etatMouv;
    }

    public String getIntiateurMouv() {
        return intiateurMouv;
    }

    public void setIntiateurMouv(String intiateurMouv) {
        this.intiateurMouv = intiateurMouv;
    }

    public String getCodeMouv() {
        return codeMouv;
    }

    public void setCodeMouv(String codeMouv) {
        this.codeMouv = codeMouv;
    }

    public long getNbLigneEntree() {
        return nbLigneEntree;
    }

    public void setNbLigneEntree(long nbLigneEntree) {
        this.nbLigneEntree = nbLigneEntree;
    }

    @Override
    public String toString() {
        return getCodeMouv();
    }
    
}
