package medisys.couche01_dao.entites;

import java.time.LocalDate;

public class LigneSorties {
    private long idLs;
    private int qteLs;
    private LocalDate dateFabProdSortie;
    private LocalDate dateExpProdSortie;
    private long idMouvLs;
    private long idProdLs;
    private String nomProduit;
    private String nomEmballage;
    
    public LigneSorties() {}
    
    public LigneSorties(int qteLs, long idMouv, long idProd) {
        this();
        this.qteLs = qteLs;
        this.idMouvLs = idMouv;
        this.idProdLs = idProd;
    }
    
    public long getIdLs() { return idLs; }
    public void setIdLs(long idLs) { this.idLs = idLs; }
    
    public int getQteLs() { return qteLs; }
    public void setQteLs(int qteLs) { this.qteLs = qteLs; }
    
    public LocalDate getDateFabProdSortie() { return dateFabProdSortie; }
    public void setDateFabProdSortie(LocalDate dateFabProdSortie) { this.dateFabProdSortie = dateFabProdSortie; }
    
    public LocalDate getDateExpProdSortie() { return dateExpProdSortie; }
    public void setDateExpProdSortie(LocalDate dateExpProdSortie) { this.dateExpProdSortie = dateExpProdSortie; }
    
    
    public long getIdMouvLs() { return idMouvLs; }
    public void setIdMouvLs(long idMouvLs) { this.idMouvLs = idMouvLs; }
    
    public long getIdProdLs() { return idProdLs; }
    public void setIdProdLs(long idProdLs) { this.idProdLs = idProdLs; }
    
    public String getNomProduit() { return nomProduit; }
    public void setNomProduit(String nomProduit) { this.nomProduit = nomProduit; }
    
    public String getNomEmballage() { return nomEmballage; }
    public void setNomEmballage(String nomEmballage) { this.nomEmballage = nomEmballage; }
}
