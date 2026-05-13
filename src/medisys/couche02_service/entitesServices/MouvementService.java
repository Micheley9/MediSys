/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche02_service.entitesServices;

import medisys.couche01_dao.daoEntites.MouvementDAO;
import medisys.couche01_dao.entite.LigneEntree;
import medisys.couche01_dao.entite.Mouvement;
import medisys.couche01_dao.entite.Personne;
import medisys.couche01_dao.modeleOperationBd.DaoModel;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;
import medisys.couche01_dao.daoEntites.PieceJointeDAO;
import medisys.couche01_dao.daoEntites.ProduitDAO;
import medisys.couche01_dao.entite.PieceJointe;

/**
 *
 * @author HP ELITEBOOK
 */
public class MouvementService {

    DaoModel<Mouvement> dao = new MouvementDAO();

    //
    public Mouvement insertionMouvement(long idMouv, String typeMouv, String codeMouv, Date dateMouv, String motifMouv, String etatMouv, String intiateurMouv, String autreInfoMouv, long idPersonneMouv) {
        Mouvement mouvO = new Mouvement();
        //
        mouvO.setIdMouv(idMouv);
        mouvO.setTypeMouv(typeMouv);
        mouvO.setCodeMouv(codeMouv);
        mouvO.setDateMouv(new Date());
        mouvO.setMotifMouv(motifMouv);
        mouvO.setEtatMouv(etatMouv);
        mouvO.setIntiateurMouv(intiateurMouv);
        mouvO.setAutreInfoMouv(autreInfoMouv);
        //
        Personne persO = new Personne();
        persO.setIdPers(idPersonneMouv);
        mouvO.setIdPersonneMouv(persO);
        //
        return dao.inserer(mouvO);
    }

    public Mouvement insertionMouvement2(Mouvement mouvO) {

        return dao.inserer2(mouvO);
    }

    public Mouvement enregistreOrdonnance(Mouvement mouvO) {

        if (mouvO == null) {
            throw new RuntimeException("Le mouvement est nul");
        }

        if (mouvO.getLigneEntreeList() == null || mouvO.getLigneEntreeList().isEmpty()) {
            throw new RuntimeException("Aucune ligne d'entrée pour cette ordonnance");
        }

        // 1️⃣ Insertion du mouvement
        Mouvement mouvementInsere = dao.inserer(mouvO);

        if (mouvementInsere == null) {
            throw new RuntimeException("Échec de l'enregistrement du mouvement");
        }

        // 2️⃣ Affecter l'id du mouvement aux lignes
        for (LigneEntree ligne : mouvO.getLigneEntreeList()) {
            ligne.setIdMouvementLgnEntree(mouvementInsere);
        }

        // 3️⃣ Insertion des lignes d'entrée
        LigneEntreeService ligneService = new LigneEntreeService();
        List<LigneEntree> lignesInserees = ligneService.insertionPlusieurs(mouvO.getLigneEntreeList());

        if (lignesInserees == null || lignesInserees.isEmpty()) {
            throw new RuntimeException("Échec de l'enregistrement des lignes d'entrée");
        }

        // 4️⃣ Attacher les lignes insérées au mouvement
        mouvementInsere.getLigneEntreeList();

        return mouvementInsere;
    }

    public List<Mouvement> trouverTous() {
        MouvementDAO mouvDao = new MouvementDAO();
        return mouvDao.trouverTous();
    }

    public List<Mouvement> trouverTous2() {
        MouvementDAO mouvDao = new MouvementDAO();
        return mouvDao.trouverTous();
    }

    public Mouvement trouverUn(long idMouv) {
        MouvementDAO mouvDao = new MouvementDAO();
        Mouvement mouvO = mouvDao.trouverUn(idMouv);
        //
        return mouvO;

    }

    //
    public List<Mouvement> affichageMouvDuJour() {
        MouvementDAO mouvDao = new MouvementDAO();
        return mouvDao.trouverMouvementsAujourdhui();
    }
    //

    public List<Mouvement> affichageMouvDeLaSemaine() {
        MouvementDAO mouvDao = new MouvementDAO();
        return mouvDao.trouverMouvementsSemaine();
    }
    //

    public List<Mouvement> affichageMouvDuMois() {
        MouvementDAO mouvDao = new MouvementDAO();
        return mouvDao.trouverMouvementsMois();
    }
    //

    public List<Mouvement> trouverTousEntrees() {
        MouvementDAO mouvDao = new MouvementDAO();
        return mouvDao.trouverTousEntrees();
    }
    //

    public List<Mouvement> trouverTousSorties() {
        MouvementDAO mouvDao = new MouvementDAO();
        return mouvDao.trouverTousSorties();
    }

    //
    public List<Mouvement> chargerListMouv() {
        MouvementDAO mouvDao = new MouvementDAO();
        return mouvDao.trouverTous2();
    }

    //
    public List<Mouvement> trouverMouvements(String type, int mois, int annee) {
        // On passe un tableau Object[] comme attendu par le DAO
        MouvementDAO mouvDao = new MouvementDAO();
        //
        Object[] params = new Object[]{type, mois, annee};
        //
        return mouvDao.trouverPlusieurs2(params);
    }

    public List<Mouvement> trouverMouvementSansType(int mois, int annee) {
        // On passe un tableau Object[] comme attendu par le DAO
        MouvementDAO mouvDao = new MouvementDAO();
        //
        Object[] params = new Object[]{mois, annee};
        //
        return mouvDao.trouverPlusieursSans(params);
    }

    //
    public List<Mouvement> trouverMouvementSansTypeBetweenSrv(Date debutDate, Date finDate) {
        // On passe un tableau Object[] comme attendu par le DAO
        MouvementDAO mouvDao = new MouvementDAO();
        //
        Object[] params = new Object[]{debutDate, finDate};
        //
        return mouvDao.trouverPlusieursSansTypeBetween(params);
    }

    //
    public List<Mouvement> trouverMouvementTypeBetweenSrv(String type, Date debutDate, Date finDate) {
        // On passe un tableau Object[] comme attendu par le DAO
        MouvementDAO mouvDao = new MouvementDAO();
        //
        Object[] params = new Object[]{type, debutDate, finDate};
        //
        return mouvDao.trouverPlusieursBetween(params);
    }

    //
    public int compterMouvementsAvecFiltre(String motCher) {
        MouvementDAO mouvDao = new MouvementDAO();
        return mouvDao.compterMouvementsParCode(motCher);
    }

    public List<Mouvement> rechercherParCodeEtPagination(String valeur, int page, int taillePage) {
        MouvementDAO mouvDao = new MouvementDAO();
        return mouvDao.rechercherParCodeAvecPagination(valeur, page, taillePage);
    }
//----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------
 
}
