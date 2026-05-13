package medisys.couche01_dao.entites;

public class Emballages {
    private int idEmb;
    private String nomEmb;
    private int nbrPieceParEmb;
    private String nomUnitePieceEmb;
    
    public Emballages() {}
    
    public Emballages(String nomEmb, int nbrPieceParEmb, String nomUnitePieceEmb) {
        this.nomEmb = nomEmb;
        this.nbrPieceParEmb = nbrPieceParEmb;
        this.nomUnitePieceEmb = nomUnitePieceEmb;
    }
    
    public int getIdEmb() { return idEmb; }
    public void setIdEmb(int idEmb) { this.idEmb = idEmb; }
    
    public String getNomEmb() { return nomEmb; }
    public void setNomEmb(String nomEmb) { this.nomEmb = nomEmb; }
    
    public int getNbrPieceParEmb() { return nbrPieceParEmb; }
    public void setNbrPieceParEmb(int nbrPieceParEmb) { this.nbrPieceParEmb = nbrPieceParEmb; }
    
    public String getNomUnitePieceEmb() { return nomUnitePieceEmb; }
    public void setNomUnitePieceEmb(String nomUnitePieceEmb) { this.nomUnitePieceEmb = nomUnitePieceEmb; }
    
    @Override
    public String toString() {
        return nomEmb + " (" + nomUnitePieceEmb + ")";
    }
}
