/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche02_service.sysService;

import java.util.Date;
import java.util.List;
import medisys.couche01_dao.daoSys.SysJournalOperationDAO;
import medisys.couche01_dao.entiteSys.SysJournalOperation;
import medisys.couche01_dao.entiteSys.SysUtilisateur;


/**
 *
 * @author HP ELITEBOOK
 */
public class SysJournalOperationService {
    
    public SysJournalOperation journalisationOperation( String  intituleJo,  SysUtilisateur idUtilisateurJo) {
        SysJournalOperationDAO  sjodao = new SysJournalOperationDAO();
        //
        SysJournalOperation sjo = new SysJournalOperation();
        //
        sjo.setIntituleJo(intituleJo);
        sjo.setDateHeureJo(new Date());
        sjo.setIdUtilisateurJo(idUtilisateurJo);
        
        return sjodao.inserer(sjo);
    }
    //
        public List<SysJournalOperation> afficheUtilisateurs() {
        //
        SysJournalOperationDAO sudao = new SysJournalOperationDAO();
        List<SysJournalOperation> sjoList = sudao.trouverTous();
        //
        return sjoList;
    }
}
