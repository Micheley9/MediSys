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
public class Personne {
    private long idPers;
    private String nomPers;
    private String genrePers;
    private  String autreInfoPes;
    private  List<Mouvement> mouvementList;
//
    public Personne() {
    }

    public Personne(long idPers, String nomPers, String genrePers, String autreInfoPes) {
        this.idPers = idPers;
        this.nomPers = nomPers;
        this.genrePers = genrePers;
        this.autreInfoPes = autreInfoPes;
        
    }

 
    //

    public long getIdPers() {
        return idPers;
    }

    public void setIdPers(long idPers) {
        this.idPers = idPers;
    }

    public String getNomPers() {
        return nomPers;
    }

    public void setNomPers(String nomPers) {
        this.nomPers = nomPers;
    }

    public String getAutreInfoPes() {
        return autreInfoPes;
    }

    public void setAutreInfoPes(String autreInfoPes) {
        this.autreInfoPes = autreInfoPes;
    }

    public List<Mouvement> getMouvementList() {
        return mouvementList;
    }

    public void setMouvementList(List<Mouvement> mouvementList) {
        this.mouvementList = mouvementList;
    }

    public String getGenrePers() {
        return genrePers;
    }

    public void setGenrePers(String genrePers) {
        this.genrePers = genrePers;
    }
    
    
}
