package medisys.couche01_dao.entites;

public class Rayons {
    private int idRyn;
    private String nomRyn;
    private String codeRyn;
    private String descriptionRyn;
    
    public Rayons() {};
    
    public Rayons(String nomRyn, String codeRyn, String descriptionRyn) {
        this.nomRyn = nomRyn;
        this.codeRyn = codeRyn;
        this.descriptionRyn = descriptionRyn;
    }
    
    public int getIdRyn() { return idRyn; }
    public void setIdRyn(int idRyn) { this.idRyn = idRyn; }
    
    public String getNomRyn() { return nomRyn; }
    public void setNomRyn(String nomRyn) { this.nomRyn = nomRyn; }
    
    public String getCodeRyn() { return codeRyn; }
    public void setCodeRyn(String codeRyn) { this.codeRyn = codeRyn; }


    public String getDescriptionRyn() { return descriptionRyn; }
    public void setDescriptionRyn(String codeRyn) { this.descriptionRyn = codeRyn; }
    
    @Override
    public String toString() {
        return nomRyn + " [" + codeRyn + "] : ["+descriptionRyn+"]";
    }
}
