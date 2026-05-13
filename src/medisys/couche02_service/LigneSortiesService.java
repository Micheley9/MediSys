/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche02_services;

/**
 *
 * @author imanikalumuna
 */
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import medisys.couche01_dao.dao.LigneSortiesDAO;
import medisys.couche01_dao.entites.IndicationsMed;
import medisys.couche01_dao.entites.LigneSorties;
import medisys.couche01_dao.entites.Produits;

public class LigneSortiesService {

    private final LigneSortiesDAO dao;

    public LigneSortiesService() {
        this.dao = new LigneSortiesDAO();
    }
    
    public List<LigneSorties> detailsOrdPourValider(long idMouv) {
        // On initialise une Map vide par défaut pour éviter les NullPointerException
        List<LigneSorties> ordonnance = new ArrayList<>();

        try {
            // Appel au DAO
            ordonnance = dao.trouverDetailsOrdPourValider(idMouv);

            // Log de performance/suivi
            if (ordonnance.isEmpty()) {
                System.out.println("Service : Aucune donnée trouvée pour le mouvement " + idMouv);
            } else {
                System.out.println("Service : Ordonnance chargée avec " + ordonnance.size() + " médicaments.");
            }

        } catch (Exception e) {
            System.err.println("Erreur Service lors du chargement de l'ordonnance : " + e.getMessage());
        }

        return ordonnance;
    }


    public Object[][] ligneSortieOrdonnance(int idMouv) {

        Object[][] data = dao.trouverPlusieursLigneSortieOrdonnance(idMouv);

        if (data == null || data.length == 0) {
            System.out.println("Le tableau est vide (0 ligne).");
            return new Object[0][6];
        } else {
            System.out.println("Le tableau contient : " + data.length + " lignes.");
        }

        return data;
    }

    public void insertLordonnance(List<Produits> lps, List<IndicationsMed> lims, long idMouv) {

        IndicationsMedService imServ = new IndicationsMedService();
        for (int i = 0; i < lps.size(); i++) {
            Produits p = lps.get(i);
            IndicationsMed im = lims.get(i);

            LigneSorties ls = new LigneSorties(p.getQuantiteStockProd(), idMouv, p.getIdProd());
            ls.setDateExpProdSortie(LocalDate.of(1950, 1, 1));
            ls.setDateFabProdSortie(LocalDate.of(1950, 1, 1));

            LigneSorties lsDao = new LigneSortiesDAO().inserer(ls);

            im.setIdLigneSortieIm(lsDao.getIdLs());

            imServ.insertIndicationMed(im);

            System.out.println("Enregistrement : Produit ID " + p.getIdProd() + " | Qté: " + p.getQuantiteStockProd() + " | Indication ID:" + im.getIdIm()+"DateExp : "+ls.getDateExpProdSortie()+" DateFab : "+ls.getDateFabProdSortie());
        }

    }

    /**
     * Récupère l'ordonnance complète sous forme de Map
     *
     * @param idMouv L'identifiant du mouvement (ordonnance)
     * @return Une Map liant chaque LigneSorties à son IndicationsMed
     */
    public Map<LigneSorties, IndicationsMed> getDetailOrdonnance(long idMouv) {
        // On initialise une Map vide par défaut pour éviter les NullPointerException
        Map<LigneSorties, IndicationsMed> ordonnance = new LinkedHashMap<>();

        try {
            
            // Appel au DAO
            ordonnance = dao.trouverOrdonnanceDetaillee(idMouv);

            // Log de performance/suivi
            if (ordonnance.isEmpty()) {
                System.out.println("Service : Aucune donnée trouvée pour le mouvement " + idMouv);
            } else {
                System.out.println("Service : Ordonnance chargée avec " + ordonnance.size() + " médicaments.");
            }

        } catch (Exception e) {
            System.err.println("Erreur Service lors du chargement de l'ordonnance : " + e.getMessage());
        }

        return ordonnance;
    }

}
