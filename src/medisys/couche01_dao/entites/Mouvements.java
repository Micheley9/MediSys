package medisys.couche01_dao.entites;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Mouvements {
    private long idMouv;
    private String typeMouv;
    private String codeMouv;
    private LocalDateTime dateMouv;
    private String motifMouv;
    private String autreInfoMouv;
    private String etatMouv;
    private String initiateur;
    private long idPersMouv;
    
    public Mouvements() {
        this.dateMouv = LocalDateTime.now();
    }
    
    public Mouvements(String typeMouv, String motifMouv) {
        this();
        this.typeMouv = typeMouv;
        this.motifMouv = motifMouv;
    }
    
    public long getIdMouv() { return idMouv; }
    public void setIdMouv(long idMouv) { this.idMouv = idMouv; }
    
    public long getIdPersMouv() { return idPersMouv; }
    public void setIdPersMouv(long idPersMouv) { this.idPersMouv = idPersMouv; }
    
    public String getTypeMouv() { return typeMouv; }
    public void setTypeMouv(String typeMouv) { this.typeMouv = typeMouv; }
    
    public String getCodeMouv() { return codeMouv; }
    public void setCodeMouv(String codeMouv) { this.codeMouv = codeMouv; }
    
    public LocalDateTime getDateMouv() { return dateMouv; }
    public void setDateMouv(LocalDateTime dateMouv) { this.dateMouv = dateMouv; }
    
    public String getMotifMouv() { return motifMouv; }
    public void setMotifMouv(String motifMouv) { this.motifMouv = motifMouv; }
    
    public String getAutreInfoMouv() { return autreInfoMouv; }
    public void setAutreInfoMouv(String autreInfoMouv) { this.autreInfoMouv = autreInfoMouv; }
    
    public String getEtatMouv() { return etatMouv; }
    public void setEtatMouv(String autreInfoMouv) { this.etatMouv = autreInfoMouv; }
    
    public String getInitiateur() { return initiateur; }
    public void setInitiateur(String initiateur) { this.initiateur = initiateur; }
    
    
    public boolean isEntree() {
        return "ENTREE".equals(typeMouv);
    }
    
    public boolean isSortie() {
        return "SORTIE".equals(typeMouv);
    }
    
    @Override
    public String toString() {
        return typeMouv + " - " + dateMouv + " (" + motifMouv + ")";
    }

}
