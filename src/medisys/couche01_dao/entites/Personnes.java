package medisys.couche01_dao.entites;

import java.util.Date;

public class Personnes {
    private long idPers;
    private String nomPers;
    private Date agePers;
    private String autreInfoPers;
    private String genrePers;
    
    public Personnes() {}
    
    public Personnes(String nomPers) {
        this.nomPers = nomPers;
    }
    
    public long getIdPers() { return idPers; }
    public void setIdPers(long idPers) { this.idPers = idPers; }
    
    public Date getAgePers() { return agePers; }
    public void setAgePers(Date idPers) { this.agePers = idPers; }

    public String getGenrePers() { return genrePers; }
    public void setGenrePers(String genrePers) { this.genrePers = genrePers; }
    
    public String getNomPers() { return nomPers; }
    public void setNomPers(String nomPers) { this.nomPers = nomPers; }
    
    public String getAutreInfoPers() { return autreInfoPers; }
    public void setAutreInfoPers(String autreInfoPers) { this.autreInfoPers = autreInfoPers; }
    
    
    @Override
    public String toString() {
        return nomPers;
    }
}
