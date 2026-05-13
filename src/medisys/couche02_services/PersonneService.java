/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche02_services;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.List;
import medisys.couche01_dao.dao.PersonnesDAO;
import medisys.couche01_dao.entites.Personnes;
import medisys.couche02_service.autreService.DateTraitementServiceAutre;

/**
 *
 * @author imanikalumuna
 */
public class PersonneService {

   
    public Personnes obtenirPersonne(long id) {
        
        PersonnesDAO dao = new PersonnesDAO();
        // Logique métier optionnelle : 
        // On vérifie par exemple que l'ID est valide avant de déranger la base de données
        if (id <= 0) {
            return null;
        }

        // Appel au DAO pour la partie technique
        return dao.trouverParOrdonnance(id);
    }

    public List<Personnes> listerToutesLesPersonnes() {
        // 1. Instanciation du DAO
        PersonnesDAO dao = new PersonnesDAO();

        // 2. Appel de la méthode DAO
        List<Personnes> liste = dao.trouverPlusieurs();

        // 3. Petite vérification ou log de sécurité
        if (liste == null || liste.isEmpty()) {
            System.out.println("ℹ️ Information : Aucune personne trouvée dans la base.");
        } else {
            System.out.println("✅ " + liste.size() + " personnes récupérées avec succès.");
        }

        return liste;
    }
    
    public Object[][] rechercherContextPersonnne(String texte, int page, int taillePage ) {
        PersonnesDAO dao = new PersonnesDAO();
        int offset = (page - 1) * taillePage;

        // Si la barre de recherche est vide, on envoie une chaîne vide pour que le LIKE '%%' affiche tout
        String recherche = (texte == null) ? "" : texte;

        return dao.rechercherContextPersonnne(recherche, taillePage, offset);
    }

    
    public Object[][] getDonneesPaginees(int page, int taillePage) {
        PersonnesDAO dao = new PersonnesDAO();
        // Sécurité : on ne descend jamais en dessous de la page 1
        int pageAjustee = (page < 1) ? 1 : page;
        
        return dao.trouverPlusieursParPaginations(pageAjustee, taillePage);
    }
    
    public Object[][] trouverPlusieursPersonnesAvecOrdonnance() {
        PersonnesDAO dao = new PersonnesDAO();
        
        return dao.trouverPlusieursPersonnesAvecOrdonnance();
    }

    public int getTotalPages(int taillePage) {
        
        PersonnesDAO dao = new PersonnesDAO();
        int totalLignes = dao.compterTotalMouvements();
        
        if (totalLignes == 0) return 1; // Au moins une page vide
        
        // Formule de calcul avec arrondi supérieur
        // Exemple : 21 lignes / 10 = 2.1 -> 3 pages
        return (int) Math.ceil((double) totalLignes / taillePage);
    }
    
    public String getTextePagination(int pageActuelle, int taillePage) {
        int total = getTotalPages(taillePage);
        return "Page " + pageActuelle + " / " + total;
    }
    
    public Personnes enregistrerPersonne(Personnes p) {
        PersonnesDAO dao = new PersonnesDAO();

        if (p.getNomPers() == null || p.getNomPers().trim().isEmpty()) {
            System.err.println("Erreur : Le nom est obligatoire.");
            return null;
        }

        if (p.getAgePers() == null) {
            System.err.println("Erreur : La date de naissance est obligatoire.");
            return null;
        }

        int age = DateTraitementServiceAutre.dateAge(p.getAgePers());

        if (age < 18 || age > 100) {
            System.err.println("Erreur : L'âge calculé est de " + age + " ans. Il doit être entre 18 et 100 !");
            return null;
        }

        String genre = (p.getGenrePers() != null && p.getGenrePers().startsWith("M")) ? "M" : "F";
        p.setGenrePers(genre);

        return dao.inserer(p);
    }
    
    public Object[][] trouverPatientConsulteParPeriode(String periode, int page, int taillePage) {
        PersonnesDAO dao = new PersonnesDAO();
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

        return dao.trouverPatientConsulteParPeriode(strDebut, strFin, page, taillePage);

    }
    
    public Object[][] trouverPatientConsulteParPeriodeTous(String periode) {
        PersonnesDAO dao = new PersonnesDAO();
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

        return dao.trouverPatientConsulteParPeriodeTous(strDebut, strFin);

    }
    
    
    public boolean supprimerPersonne(long id) {
        PersonnesDAO dao = new PersonnesDAO();
        // Logique métier : on valide l'ID avant d'appeler le DAO
        if (id <= 0) {
            System.err.println("ID invalide pour la suppression.");
            return false;
        }
        
        return dao.supprimerParId(id);
    }

}
