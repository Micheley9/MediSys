package medisys.couche01_dao.entites;

import java.time.LocalDate;

public class Produits {
    private Long idProd;
    private String nomProd;
    private Integer quantiteStockProd;
    private Integer seuilMaxProd;
    private Integer seuilMinProd;
    private LocalDate dateMajProd;
    private String etatProd;
    private String descriptionProd;
    private Integer idEmballageProd;
    private Integer idRynProd;
    private String nomEmballage;
    private String nomRayon;
    
    public Produits() {
        this.dateMajProd = LocalDate.now();
        this.etatProd = "DISPONIBLE";
        this.seuilMaxProd = 100;
        this.seuilMinProd = 10;
    }
    
    public Produits(String nomProd, int idEmballageProd, int idRynProd) {
        this();
        this.nomProd = nomProd;
        this.idEmballageProd = idEmballageProd;
        this.idRynProd = idRynProd;
    }
    
    public Long getIdProd() { return idProd; }
    public void setIdProd(Long idProd) { this.idProd = idProd; }
    
    public String getNomProd() { return nomProd; }
    public void setNomProd(String nomProd) { this.nomProd = nomProd; }
    
    public int getQuantiteStockProd() { return quantiteStockProd; }
    public void setQuantiteStockProd(int quantiteStockProd) { 
        this.quantiteStockProd = quantiteStockProd;
        updateEtat();
    }
    
    public int getSeuilMaxProd() { return seuilMaxProd; }
    public void setSeuilMaxProd(int seuilMaxProd) { this.seuilMaxProd = seuilMaxProd; }
    
    public int getSeuilMinProd() { return seuilMinProd; }
    public void setSeuilMinProd(int seuilMinProd) { this.seuilMinProd = seuilMinProd; }
    
    public LocalDate getDateMajProd() { return dateMajProd; }
    public void setDateMajProd(LocalDate dateMajProd) { this.dateMajProd = dateMajProd; }
    
    public String getEtatProd() { return etatProd; }
    public void setEtatProd(String etatProd) { this.etatProd = etatProd; }
    
    public String getDescriptionProd() { return descriptionProd; }
    public void setDescriptionProd(String descriptionProd) { this.descriptionProd = descriptionProd; }
    
    public int getIdEmballageProd() { return idEmballageProd; }
    public void setIdEmballageProd(int idEmballageProd) { this.idEmballageProd = idEmballageProd; }
    
    public int getIdRynProd() { return idRynProd; }
    public void setIdRynProd(int idRynProd) { this.idRynProd = idRynProd; }
    
    public String getNomEmballage() { return nomEmballage; }
    public void setNomEmballage(String nomEmballage) { this.nomEmballage = nomEmballage; }
    
    public String getNomRayon() { return nomRayon; }
    public void setNomRayon(String nomRayon) { this.nomRayon = nomRayon; }
    
    private void updateEtat() {
        if (quantiteStockProd <= 0) {
            etatProd = "RUPTURE";
        } else if (quantiteStockProd <= seuilMinProd) {
            etatProd = "FAIBLE";
        } else if (quantiteStockProd >= seuilMaxProd) {
            etatProd = "SURSTOCK";
        } else {
            etatProd = "DISPONIBLE";
        }
    }
    
    @Override
    public String toString() {
        return nomProd + " (" + nomEmballage + ") - Stock: " + quantiteStockProd;
    }
}
