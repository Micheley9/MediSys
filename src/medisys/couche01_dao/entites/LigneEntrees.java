package medisys.couche01_dao.entites;

import java.time.LocalDate;

public class LigneEntrees {
    private long idLe;
    private int qteLe;
    private int qteLeMouv;
    private LocalDate dateFabProdEntree;
    private LocalDate dateExpProdEntree;
    private long idMouvLe;
    private long idProdLe;
    
    private String nomProduit;
    private String nomEmballage;
    
    public LigneEntrees() {}
    
    public LigneEntrees(int qteLe, LocalDate dateFab, LocalDate dateExp, long idMouv, int idProd) {
        this.qteLe = qteLe;
        this.qteLeMouv = qteLe;
        this.dateFabProdEntree = dateFab;
        this.dateExpProdEntree = dateExp;
        this.idMouvLe = idMouv;
        this.idProdLe = idProd;
    }
    
    public long getIdLe() { return idLe; }
    public void setIdLe(long idLe) { this.idLe = idLe; }
    
    public int getQteLe() { return qteLe; }
    public void setQteLe(int qteLe) { this.qteLe = qteLe; }
    
    public int getQteLeMouv() { return qteLeMouv; }
    public void setQteLeMouv(int qteLeMouv) { this.qteLeMouv = qteLeMouv; }
    
    public LocalDate getDateFabProdEntree() { return dateFabProdEntree; }
    public void setDateFabProdEntree(LocalDate dateFabProdEntree) { this.dateFabProdEntree = dateFabProdEntree; }
    
    public LocalDate getDateExpProdEntree() { return dateExpProdEntree; }
    public void setDateExpProdEntree(LocalDate dateExpProdEntree) { this.dateExpProdEntree = dateExpProdEntree; }
    
    public long getIdMouvLe() { return idMouvLe; }
    public void setIdMouvLe(long idMouvLe) { this.idMouvLe = idMouvLe; }
    
    public long getIdProdLe() { return idProdLe; }
    public void setIdProdLe(long idProdLe) { this.idProdLe = idProdLe; }
    
    public String getNomProduit() { return nomProduit; }
    public void setNomProduit(String nomProduit) { this.nomProduit = nomProduit; }
    
    public String getNomEmballage() { return nomEmballage; }
    public void setNomEmballage(String nomEmballage) { this.nomEmballage = nomEmballage; }
}
