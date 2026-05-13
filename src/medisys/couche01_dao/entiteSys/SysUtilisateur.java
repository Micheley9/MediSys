/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche01_dao.entiteSys;

import java.util.List;

/**
 *
 * @author HP ELITEBOOK
 */
public class SysUtilisateur {
    //
    private long idUt;
    private String loginUt;
    private String motpasseUt;
    private String nomsUt;
    private  String profilUt;
    private String etatUt;
    private List<SysJournalOperation>  listJoUt;
    //
    public SysUtilisateur() {
    }

    public SysUtilisateur(long idUt, String loginUt, String motpasseUt, String nomsUt, String profilUt, String etatUt) {
        this.idUt = idUt;
        this.loginUt = loginUt;
        this.motpasseUt = motpasseUt;
        this.nomsUt = nomsUt;
        this.profilUt = profilUt;
        this.etatUt = etatUt;
    }
    //

    public long getIdUt() {
        return idUt;
    }

    public void setIdUt(long idUt) {
        this.idUt = idUt;
    }

    public String getLoginUt() {
        return loginUt;
    }

    public void setLoginUt(String loginUt) {
        this.loginUt = loginUt;
    }

    public String getMotpasseUt() {
        return motpasseUt;
    }

    public void setMotpasseUt(String motpasseUt) {
        this.motpasseUt = motpasseUt;
    }

    public String getNomsUt() {
        return nomsUt;
    }

    public void setNomsUt(String nomsUt) {
        this.nomsUt = nomsUt;
    }

    public String getProfilUt() {
        return profilUt;
    }

    public void setProfilUt(String profilUt) {
        this.profilUt = profilUt;
    }

    public String getEtatUt() {
        return etatUt;
    }

    public void setEtatUt(String etatUt) {
        this.etatUt = etatUt;
    }

    public List<SysJournalOperation> getListJoUt() {
        return listJoUt;
    }

    public void setListJoUt(List<SysJournalOperation> listJoUt) {
        this.listJoUt = listJoUt;
    }

    @Override
    public String toString() {
        return getNomsUt();
    }
  
}
