/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche01_dao.entiteSys;

import java.util.Date;

/**
 *
 * @author HP ELITEBOOK
 */
public class SysJournalOperation {
    //
    private long idJo;
    private String intituleJo;
    private Date dateHeureJo;
    private SysUtilisateur idUtilisateurJo;
    //

    public SysJournalOperation() {
    }

    public SysJournalOperation(long idJo, String intituleJo, Date dateHeureJo, SysUtilisateur idUtilisateurJo) {
        this.idJo = idJo;
        this.intituleJo = intituleJo;
        this.dateHeureJo = dateHeureJo;
        this.idUtilisateurJo = idUtilisateurJo;
    }
   //

    public long getIdJo() {
        return idJo;
    }

    public void setIdJo(long idJo) {
        this.idJo = idJo;
    }

    public String getIntituleJo() {
        return intituleJo;
    }

    public void setIntituleJo(String intituleJo) {
        this.intituleJo = intituleJo;
    }

    public Date getDateHeureJo() {
        return dateHeureJo;
    }

    public void setDateHeureJo(Date dateHeureJo) {
        this.dateHeureJo = dateHeureJo;
    }

    public SysUtilisateur getIdUtilisateurJo() {
        return idUtilisateurJo;
    }

    public void setIdUtilisateurJo(SysUtilisateur idUtilisateurJo) {
        this.idUtilisateurJo = idUtilisateurJo;
    }
    
}
