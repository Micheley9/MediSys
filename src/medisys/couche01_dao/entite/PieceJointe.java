/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche01_dao.entite;

/**
 *
 * @author HP ELITEBOOK
 */
public class PieceJointe {
    private  long idPcJ;
    private String nomPcJ;
    private byte[] pieceJointePcJ;
    private String urlPcJ;
    private Mouvement idMouvementPcj;
    //

    public PieceJointe() {
    }

    public PieceJointe(long idPcJ, String nomPcJ, byte[] pieceJointePcJ, String urlPcJ, Mouvement idMouvementPcj) {
        this.idPcJ = idPcJ;
        this.nomPcJ = nomPcJ;
        this.pieceJointePcJ = pieceJointePcJ;
        this.urlPcJ = urlPcJ;
        this.idMouvementPcj = idMouvementPcj;
    }
    //

    public long getIdPcJ() {
        return idPcJ;
    }

    public void setIdPcJ(long idPcJ) {
        this.idPcJ = idPcJ;
    }

    public String getNomPcJ() {
        return nomPcJ;
    }

    public void setNomPcJ(String nomPcJ) {
        this.nomPcJ = nomPcJ;
    }

    public byte[] getPieceJointePcJ() {
        return pieceJointePcJ;
    }

    public void setPieceJointePcJ(byte[] pieceJointePcJ) {
        this.pieceJointePcJ = pieceJointePcJ;
    }

    public String getUrlPcJ() {
        return urlPcJ;
    }

    public void setUrlPcJ(String urlPcJ) {
        this.urlPcJ = urlPcJ;
    }

    public Mouvement getIdMouvementPcj() {
        return idMouvementPcj;
    }

    public void setIdMouvementPcj(Mouvement idMouvementPcj) {
        this.idMouvementPcj = idMouvementPcj;
    }
    
}
