package medisys.couche01_dao.dao;

import java.util.List;
import java.util.Map;
import medisys.couche01_dao.connexionDb.MaConnexionBD;

public abstract class ModelDAO<T> {
    protected MaConnexionBD connexion;

    public ModelDAO() {
        this.connexion = new MaConnexionBD();
        this.connexion.ouvrirConnexion();
    }

    public void fermerConnexion() {
        this.connexion.fermetureConnexion();
    }

    // Opérations de création
    public abstract T inserer(T entite);
    public abstract T inserer2(T entite);
    public abstract T inserer3(T entite);
    public abstract List<T> insererPlusieurs(List<T> entites);
    public abstract List<T> insererPlusieurs2(List<T> entites);
    public abstract List<T> insererPlusieurs3(List<T> entites);

    // Opérations de mise à jour
    public abstract T modifier(T entite);
    public abstract T modifier2(T entite);
    public abstract T modifier3(T nouveau, T ancien);
    public abstract T modifier4(T nouveau, T ancien);
    public abstract T modifier5(T entite, Object cle);
    public abstract T modifier6(T entite, Object cle);
    public abstract List<T> modifierPlusieurs(List<T> entites);
    public abstract List<T> modifierPlusieurs2(List<T> entites);
    public abstract List<T> modifierPlusieurs3(List<T> entites, Object [][] cle);
    public abstract List<T> modifierPlusieurs4(List<T> entites, Object [][] cle);
    public abstract T modifierPartielle(Object cle, Map<String, Object> champs);
    public abstract T modifierPartielle2(Object cle, Map<String, Object> champs);
    public abstract T modifierPartielle3(Object cle, Map<String, Object> champs);

    // Opérations de suppression
    public abstract void supprimer(long id);
    public abstract void supprimer(T entite);
    public abstract void supprimer2(T entite);
    public abstract void supprimer3(T entite);
    public abstract void supprimer4(Object cle);
    public abstract void supprimer5(Object cle);
    public abstract void supprimerPlusieurs(T entite);
    public abstract void supprimerPlusieurs2(T entite);
    public abstract void supprimerPlusieurs3(T entite);
    public abstract void supprimerPlusieursParCritere(Map<String, Object> criteres);
    public abstract void supprimerPlusieursParCritere2(Map<String, Object> criteres);
    public abstract void supprimerPlusieursParCritere3(Map<String, Object> criteres);
    public abstract void supprimerPlusieursParPlusieursCritere(Map<String, Object> criteres);
    public abstract void supprimerPlusieursParPlusieursCritere2(Map<String, Object> criteres);
    public abstract void supprimerPlusieursParPlusieursCritere3(Map<String, Object> criteres);
    public abstract void supprimerParIntervalle(Object min, Object max);
    public abstract void supprimerParIntervalle2(Object min, Object max);
    public abstract void supprimerParIntervalle3(Object min, Object max);

    // Méthodes de recherche avancées   
    public abstract List<T> rechercherParChamp(String champ, Object valeur);
    public abstract List<T> rechercherAvecFiltres(Map<String, Object> criteres);
    public abstract List<T> rechercherAvecFiltres(Map<String, Object> criteres, int debut, int nombre);

    // Opérations de lecture
    public abstract T trouverUn(Object cle);
    public abstract T trouverUn2(Object cle);
    public abstract T trouverUn3(Object cle);
    public abstract List<T> trouverPlusieurs();
    public abstract List<T> trouverPlusieurs2();
    public abstract List<T> trouverPlusieurs(Object valeur);
    public abstract List<T> trouverPlusieurs2(Object valeur);
    public abstract List<T> trouverPlusieurs3(Object valeur);
    public abstract List<T> trouverPlusieurs4(Map<String, Object> critere);
    public abstract List<T> trouverPlusieurs5(Map<String, Object> critere);
    public abstract List<T> trouverPlusieurs6(Map<String, Object> critere);
    public abstract List<T> trouverPlusieursParIntervalle(List<T>min, List<T> max);
    public abstract List<T> trouverPlusieursParIntervalle2(List<T>min, List<T> max);
    public abstract List<T> trouverPlusieursParIntervalle3(List<T>min, List<T> max);
    public abstract List<T> trouverPlusieursParIntervalle(String champTri, boolean ascendant, int page, int taillePage);
    public abstract List<T> trouverPlusieursParTri(String champTri, boolean ascendant);
    public abstract List<T> trouverPlusieursParPagination(int page, int taillePage);
    
    protected String formatDate(java.time.LocalDate date) {
        if (date == null) return "NULL";
        return "'" + date.toString() + "'";
    }
    
    
    protected String espaceString(Object value) {
        if (value == null) return "NULL";
    
        // Si c'est un nombre (Integer, Long, Double), pas besoin de quotes
        if (value instanceof Number) {
            return value.toString();
        }

        // Pour tout le reste (String, LocalDate, etc.), on échappe et on met des quotes
        String s = String.valueOf(value).replace("'", "''");
        return "'" + s + "'";
    }
}
