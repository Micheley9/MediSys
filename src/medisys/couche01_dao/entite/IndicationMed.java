/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche01_dao.entite;

/**
 *
 * @author HP ELITEBOOK
 */
public class IndicationMed {

    //
    private long idIm;
    private int quantiteIm;
    private String uniteQteIm;
    private int frequenceIm;
    private int dureeIm;
    private String autreInfoIm;
    private LigneEntree idLigneEntreeIm;
    //

    public IndicationMed() {
    }

    public IndicationMed(long idIm, int quantiteIm, String uniteQteIm, int frequenceIm, int dureeIm, String autreInfoIm, LigneEntree idLigneEntreeIm) {
        this.idIm = idIm;
        this.quantiteIm = quantiteIm;
        this.uniteQteIm = uniteQteIm;
        this.frequenceIm = frequenceIm;
        this.dureeIm = dureeIm;
        this.autreInfoIm = autreInfoIm;
        this.idLigneEntreeIm = idLigneEntreeIm;
    }
    //

    public long getIdIm() {
        return idIm;
    }

    public void setIdIm(long idIm) {
        this.idIm = idIm;
    }

    public int getQuantiteIm() {
        return quantiteIm;
    }

    public void setQuantiteIm(int quantiteIm) {
        this.quantiteIm = quantiteIm;
    }

    public String getUniteQteIm() {
        return uniteQteIm;
    }

    public void setUniteQteIm(String uniteQteIm) {
        this.uniteQteIm = uniteQteIm;
    }

    public int getFrequenceIm() {
        return frequenceIm;
    }

    public void setFrequenceIm(int frequenceIm) {
        this.frequenceIm = frequenceIm;
    }

    public int getDureeIm() {
        return dureeIm;
    }

    public void setDureeIm(int dureeIm) {
        this.dureeIm = dureeIm;
    }

    public String getAutreInfoIm() {
        return autreInfoIm;
    }

    public void setAutreInfoIm(String autreInfoIm) {
        this.autreInfoIm = autreInfoIm;
    }

    public LigneEntree getIdLigneEntreeIm() {
        return idLigneEntreeIm;
    }

    public void setIdLigneEntreeIm(LigneEntree idLigneEntreeIm) {
        this.idLigneEntreeIm = idLigneEntreeIm;
    }

}
