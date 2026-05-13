/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche01_dao.entites;

/**
 *
 * @author imanikalumuna
 */
public class IndicationsMed {

    private long idIm;
    private int quantiteIm;
    private String uniteQteIm;
    private int dureeIm;
    private int frequenceIm;
    private String autreInfoIm;
    private long idLigneSortieIm;

    public IndicationsMed() {
    }

    // --- ACCESSEURS (Getters & Setters) ---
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

    public int getDureeIm() {
        return dureeIm;
    }

    public void setDureeIm(int dureeIm) {
        this.dureeIm = dureeIm;
    }

    public int getFrequenceIm() {
        return frequenceIm;
    }

    public void setFrequenceIm(int frequenceIm) {
        this.frequenceIm = frequenceIm;
    }

    public String getAutreInfoIm() {
        return autreInfoIm;
    }

    public void setAutreInfoIm(String autreInfoIm) {
        this.autreInfoIm = autreInfoIm;
    }

    public long getIdLigneSortieIm() {
        return idLigneSortieIm;
    }

    public void setIdLigneSortieIm(long idLigneSortieIm) {
        this.idLigneSortieIm = idLigneSortieIm;
    }

    @Override
    public String toString() {
        return  quantiteIm + " " + uniteQteIm
                + ", durée : " + dureeIm
                + " (Fréq : " + frequenceIm + " fois)"
                + (autreInfoIm != null && !autreInfoIm.isEmpty() ? " - Info : " + autreInfoIm : "");
    }
}
