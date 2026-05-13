/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche02_service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.List;
import javax.swing.JOptionPane;
import medisys.couche01_dao.dao.LigneEntreesDAO;
import medisys.couche01_dao.dao.LigneSortiesDAO;
import medisys.couche01_dao.dao.MouvementsDAO;
import medisys.couche01_dao.dao.ProduitsDAO;
import medisys.couche01_dao.entites.LigneEntrees;
import medisys.couche01_dao.entites.LigneSorties;
import medisys.couche01_dao.entites.Mouvements;
import medisys.couche01_dao.entites.Personnes;
import medisys.couche02_services.PersonneService;

/**
 *
 * @author imanikalumuna
 */
public class MouvementsService {

    private final MouvementsDAO dao;

    public MouvementsService() {
        this.dao = new MouvementsDAO();
    }

    public Mouvements insererNouveau(Mouvements m, Personnes ps) {
        // Si l'ID n'existe pas (est égal à 0), on enregistre la personne d'abord
        if (ps.getIdPers() == 0) {
            PersonneService serviceP = new PersonneService();
            Personnes pe = serviceP.enregistrerPersonne(ps);

            if (pe != null) {
                // On met à jour l'objet ps avec l'ID tout juste généré
                ps = pe;
                // On lie cet ID au mouvement avant de continuer
                m.setIdPersMouv(ps.getIdPers());
            } else {
                // Si l'enregistrement de la personne échoue, on ne peut pas faire le mouvement
                return null;
            }
        } else {
            m.setIdPersMouv(ps.getIdPers());
        }

        if (m.getCodeMouv() == null || m.getCodeMouv().isEmpty() || m.getIdPersMouv() <= 0) {
            return null;
        }

        //m.setDateMouv(LocalDateTime.now()); // A modifier en LocalDateTime pour le DATETIME SQL
        return dao.inserer(m);
    }

    public Object[][] trouverParOrdonnanceMedecin() {
        // On vérifie que l'ID est valide avant d'appeler la base
        return dao.trouverParOrdonnanceMedecin();
    }
    
    public Object[][] trouverParOrdonnanceMedecinTous() {
        // On vérifie que l'ID est valide avant d'appeler la base
        return dao.trouverParOrdonnanceMedecinTous();
    }
    
    public Object[][] trouverOrdonnanceParPeriodeTous(String periode) {
        LocalDate aujourdhui = LocalDate.now();
        LocalDate debut = null;
        LocalDate fin = aujourdhui; // La fin est toujours aujourd'hui

        switch (periode) {
            case "Journalier":
                debut = aujourdhui;
                System.out.print("Perdiode du temps : "+debut);
                break;

            case "Hebdomadaire":
                // Lundi de la semaine actuelle
                debut = aujourdhui.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
                break;

            case "Mensuel":
                // 1er jour du mois actuel
                debut = aujourdhui.with(TemporalAdjusters.firstDayOfMonth());
                break;

            case "Trimestriel":
                // Calculer le mois de début du trimestre (1, 4, 7 ou 10)
                int moisTrim = ((aujourdhui.getMonthValue() - 1) / 3) * 3 + 1;
                debut = LocalDate.of(aujourdhui.getYear(), moisTrim, 1);
                break;
            
            case "Semestriel":   debut = aujourdhui.withMonth(aujourdhui.getMonthValue() <= 6 ? 1 : 7).with(TemporalAdjusters.firstDayOfMonth()); break;

            case "Annuel":
                // 1er Janvier de l'année
                debut = aujourdhui.with(TemporalAdjusters.firstDayOfYear());
                break;
        }
        String strDebut = debut.toString() + " 00:00:00";
        String strFin = fin.toString() + " 23:59:59";

        return dao.trouverOrdonnanceParPeriodeTous(strDebut, strFin);

    }
    
    public Object[][] rechercherMouvementsPagine(String saisie, int page, int taillePage) {
        // Calcul de l'offset : Page 1 -> 0, Page 2 -> 15, etc.
        int offset = (page - 1) * taillePage;
        
        // Nettoyage de la saisie pour éviter les erreurs
        String recherche = (saisie == null) ? "" : saisie.trim();
        
        return dao.rechercheTextOrdonannce(recherche, taillePage, offset);
    }


    public Mouvements modifierEtatMouvements(Mouvements m) {
        if (m.getCodeMouv() == null || m.getCodeMouv().isEmpty() || m.getIdMouv() <= 0) {
            return null;
        }

        return m = dao.mofierEtat(m);
    }

    public Mouvements trouverParId(long idMouv) {

        // Logique métier : on pourrait vérifier ici si le mouvement 
        // n'est pas trop ancien pour être supprimé, par exemple.
        if (idMouv <= 0) {
            return null;
        }

        return dao.trouverUn(idMouv);

    }

    public boolean supprimerMouvementsParCode(String codeMouv) {

        // Logique métier : on pourrait vérifier ici si le mouvement 
        // n'est pas trop ancien pour être supprimé, par exemple.
        if (codeMouv == null || codeMouv.trim().isEmpty()) {
            return false;
        }

        return dao.supprimerParCode(codeMouv);

    }

    public boolean supprimerMouvementParId(long idMouv) {

        // Logique métier : on pourrait vérifier ici si le mouvement 
        // n'est pas trop ancien pour être supprimé, par exemple.
        if (idMouv <= 0) {
            return false;
        }

        return dao.supprimerParId(idMouv);

    }

    public Object[][] trouverPlusieursOrdonnanceParPersonnes(long idPers) {
        // On vérifie que l'ID est valide avant d'appeler la base
        if (idPers <= 0) {
            return new Object[0][0]; // Retourne un tableau vide si l'ID est incorrect
        }
        return dao.trouverPlusieursOrdonnanceParPersonne(idPers);
    }
    //trouverOrdonnanceMedecin

    public Object[][] trouverOrdonnanceMedecin() {
        return dao.trouverOrdonnanceMedecin();
    }

    public Object[][] trouverOrdonnancePersMedecin(long idPers) {
        if (idPers <= 0) {
            return new Object[0][0];
        }
        return dao.trouverOrdonnancePersMedecin(idPers);
    }

    public Object[][] trouverOrdonnanceIntervalleDate(String dateD, String dateF, int page, int taillePage) {
        
        String debutParam = (dateD != null && !dateD.isEmpty()) ? dateD + " 00:00:00" : null;
        String finParam = (dateF != null && !dateF.isEmpty()) ? dateF + " 23:59:59" : null;

        return dao.trouverOrdonnanceIntervalleDate(debutParam, finParam, page, taillePage);
    }

    public Object[][] trouverOrdonnanceParPeriode(String periode, int page, int taillePage) {
        LocalDate aujourdhui = LocalDate.now();
        LocalDate debut = null;
        LocalDate fin = aujourdhui; // La fin est toujours aujourd'hui

        switch (periode) {
            case "Journalier":
                debut = aujourdhui;
                System.out.print("Perdiode du temps : " + debut);
                break;

            case "Hebdomadaire":
                // Lundi de la semaine actuelle
                debut = aujourdhui.with(TemporalAdjusters.previousOrSame(DayOfWeek.MONDAY));
                break;

            case "Mensuel":
                // 1er jour du mois actuel
                debut = aujourdhui.with(TemporalAdjusters.firstDayOfMonth());
                break;

            case "Trimestriel":
                // Calculer le mois de début du trimestre (1, 4, 7 ou 10)
                int moisTrim = ((aujourdhui.getMonthValue() - 1) / 3) * 3 + 1;
                debut = LocalDate.of(aujourdhui.getYear(), moisTrim, 1);
                break;

            case "Semestriel":
                debut = aujourdhui.withMonth(aujourdhui.getMonthValue() <= 6 ? 1 : 7).with(TemporalAdjusters.firstDayOfMonth());
                break;

            case "Annuel":
                // 1er Janvier de l'année
                debut = aujourdhui.with(TemporalAdjusters.firstDayOfYear());
                break;
        }
        String strDebut = debut.toString() + " 00:00:00";
        String strFin = fin.toString() + " 23:59:59";

        return dao.trouverOrdonnanceParPeriode(strDebut, strFin, page, taillePage);

    }

    public Object[][] getListeParStatut(String statut, int page, int taillePage) {
        // On définit la taille de page à 15 par défaut
        return dao.trouverOrdonnancesParStatut(statut, page, taillePage);
    }

    public void validerMouvementsSortie(Mouvements mv, List<LigneSorties> lignesSortie) {
        try {
            LigneSorties lsValid = new LigneSorties();
            LigneEntreesDAO ligneEntreeDAO = new LigneEntreesDAO();
            LigneSortiesDAO ligneSortieDAO = new LigneSortiesDAO();
            ProduitsDAO produitDAO = new ProduitsDAO();

            //  Pour chaque ligne de sortie
            for (LigneSorties ls : lignesSortie) {
                int reste = ls.getQteLs();
                LocalDate derniereExp = null;
                LocalDate derniereFab = null;
                System.out.print("DANS MODIFICATION : Produits : " + ls.getNomProduit() + ", DateExp : " + ls.getDateExpProdSortie() + ", DateFab : " + ls.getDateFabProdSortie() + "\n*************************");

                //  Récupérer les lignes d'entrée sous forme de liste
                List<LigneEntrees> entrees = ligneEntreeDAO.trouverParProduit(ls.getIdProdLs());
                for (LigneEntrees le : entrees) {
                    System.out.print("\nEntrees lignes : " + le.getIdProdLe() + ", DateExp : " + le.getDateExpProdEntree() + ", DateFab : " + le.getDateFabProdEntree() + "\n");
                }

                for (LigneEntrees le : entrees) {
                    if (reste <= 0) {
                        break;
                    }

                    int qteLe = le.getQteLe();
                    if (qteLe >= reste) {
                        qteLe -= reste;
                        reste = 0;
                    } else {
                        reste -= qteLe;
                        qteLe = 0;
                    }
                    System.out.print("\n=====\n LIGNE ENTREE \n======\nDateExp :" + le.getDateExpProdEntree()
                            + " > DateFab : "
                            + le.getDateFabProdEntree() + "\n\n"
                    );
                    //  Mise à jour ligne entrée
                    ligneEntreeDAO.updateQuantite(le.getIdLe(), qteLe);

                    //  Garder la dernière date utilisée
                    derniereExp = le.getDateExpProdEntree();
                    derniereFab = le.getDateFabProdEntree();

                }
                System.out.print("\n=====\n Avnat modification\n======\nLigne-sortie id:" + ls.getIdLs()
                        + " > Id-Mouvements : "
                        + mv.getIdMouv() + "\n\n"
                );

                // Mise à jour ligne sortie liée au mouvement
                ls.setDateExpProdSortie(derniereExp);
                ls.setDateFabProdSortie(derniereFab);
                ls.setIdMouvLs(mv.getIdMouv());
                lsValid = ligneSortieDAO.modifier(ls);

                System.out.print("Ligne-sortie :" + lsValid.getIdLs() + " > Id-Mouvements : "
                        + lsValid.getIdMouvLs() + " : DateExp"
                        + lsValid.getDateExpProdSortie() + " DateFab : "
                        + lsValid.getDateFabProdSortie()
                );

                // Mise à jour stock produit
                produitDAO.modifierQteStock(ls.getQteLs(), ls.getIdProdLs());
            }

        } catch (Exception e) {
            System.err.println("Erreur Service::validerMouvementsSortie " + e.getMessage());
        }
    }

    public Object[][] getListeOrdonnancesPaginees(int page, int taillePage) {

        MouvementsDAO dao = new MouvementsDAO();

        if (page < 1) {
            page = 1;
        }

        // Appel au DAO que nous avons corrigé ensemble
        return dao.trouverPlusieursParPaginations(page, taillePage);
    }

    public int getTotalPages(int taillePage) {

        MouvementsDAO dao = new MouvementsDAO();
        int totalLignes = dao.compterTotalMouvements();

        if (totalLignes == 0) {
            return 1; 
        }
        return (int) Math.ceil((double) totalLignes / taillePage);
    }
    
    public int toutesOrdonnance() {

        MouvementsDAO dao = new MouvementsDAO();
        int totalLignes = dao.compterTotalMouvements();
        return (int) totalLignes;
    }

    public Object[][] getDonneesPaginees(int page, int taillePage) {
        MouvementsDAO dao = new MouvementsDAO();
        
        int pageAjustee = (page < 1) ? 1 : page;

        return dao.trouverPlusieursParPaginations(pageAjustee, taillePage);
    }

    public String getTextePagination(int pageActuelle, int taillePage) {
        int total = getTotalPages(taillePage);
        return "Page " + pageActuelle + " / " + total;
    }

}
