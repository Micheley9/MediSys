/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche01_dao.daoEntites;

import medisys.couche01_dao.entite.Mouvement;
import medisys.couche01_dao.modeleOperationBd.DaoModel;
import medisys.couche02_service.autreService.*;
import java.util.List;
import java.util.Map;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import medisys.couche01_dao.connexionDb.MaConnexionBD;

/**
 *
 * @author HP ELITEBOOK
 */
public class MouvementDAO extends DaoModel<Mouvement> {

    @Override
    public Mouvement inserer(Mouvement entite) {
        Mouvement mouvO = new Mouvement();
        try {
            long idPers = entite.getIdPersonneMouv().getIdPers();
            String dateString = DateTraitement.dateToStringDdMmYyyyHhMmSs(entite.getDateMouv());
            String requete = "INSERT INTO mouvement (idMouv,typeMouv,codeMouv,dateHeureMouv,motifMouv,etatMouv,initiateurMouv, autreInfoMouv,idPersonneMouv ) "
                    + "VALUES ('" + entite.getIdMouv() + "','" + entite.getTypeMouv() + "','" + entite.getCodeMouv() + "','" + dateString + "','" + entite.getMotifMouv() + "','" + entite.getEtatMouv() + "','" + entite.getIntiateurMouv() + "','" + entite.getAutreInfoMouv() + "','" + idPers + "')";
            System.out.println("Requete : " + requete);
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            int rs = con.executeurdeRequeteUpdate(requete);
            if (rs > 0) {
                mouvO = trouverUn(entite.getIdMouv());

            } else {
                mouvO = null;
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : MouvementDAO :: inserer \n  " + e.getMessage());
        }
        return mouvO;
    }

    @Override
    public Mouvement inserer2(Mouvement entite) {
        Mouvement mouvO = new Mouvement();
        try {

            String dateString = DateTraitement.dateToStringDdMmYyyyHhMmSs(entite.getDateMouv());
            String requete = "INSERT INTO mouvement (idMouv,typeMouv,dateHeureMouv,motifMouv,etatMouv,intiateurMouv, autreInfoMouv ) "
                    + "VALUES ('" + entite.getIdMouv() + "','" + entite.getTypeMouv() + "','" + dateString + "','" + entite.getMotifMouv() + "','" + entite.getEtatMouv() + "','" + entite.getIntiateurMouv() + "','" + entite.getAutreInfoMouv() + "')";
            System.out.println("Requete : " + requete);
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            int rs = con.executeurdeRequeteUpdate(requete);
            if (rs > 0) {
                mouvO = trouverUn(entite.getIdMouv());

            } else {
                mouvO = null;
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : MouvementDAO :: inserer2 \n  " + e.getMessage());
        }
        return mouvO;
    }

    @Override
    public Mouvement inserer3(Mouvement entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Mouvement> insererPlusieurs(List<Mouvement> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Mouvement> insererPlusieurs2(List<Mouvement> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Mouvement> insererPlusieurs3(List<Mouvement> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Mouvement modifier(Mouvement entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Mouvement modifier2(Mouvement entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Mouvement modifier3(Mouvement nouveau, Mouvement ancien) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Mouvement modifier4(Mouvement nouveau, Mouvement ancien) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Mouvement modifier5(Mouvement entite, Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Mouvement modifier6(Mouvement entite, Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Mouvement> modifierPlusieurs(List<Mouvement> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Mouvement> modifierPlusieurs2(List<Mouvement> entites) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Mouvement> modifierPlusieurs3(List<Mouvement> entites, Object[][] cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Mouvement> modifierPlusieurs4(List<Mouvement> entites, Object[][] cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Mouvement modifierPartielle(Object cle, Map<String, Object> champs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Mouvement modifierPartielle2(Object cle, Map<String, Object> champs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Mouvement modifierPartielle3(Object cle, Map<String, Object> champs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Mouvement supprimer(Mouvement entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Mouvement upprimer2(Mouvement entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Mouvement supprimer3(Mouvement entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Mouvement supprimer4(Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Mouvement supprimer5(Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieurs(Mouvement entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieurs2(Mouvement entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieurs3(Mouvement entite) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieursParCritere(Map<String, Object> criteres) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieursParCritere2(Map<String, Object> criteres) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieursParCritere3(Map<String, Object> criteres) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieursParPlusieursCritere(Map<String, Object> criteres) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieursParPlusieursCritere2(Map<String, Object> criteres) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerPlusieursParPlusieursCritere3(Map<String, Object> criteres) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerParIntervalle(Object min, Object max) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerParIntervalle2(Object min, Object max) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void supprimerParIntervalle3(Object min, Object max) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Mouvement> rechercherParChamp(String champ, Object valeur) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Mouvement> rechercherAvecFiltres(Map<String, Object> criteres) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Mouvement> rechercherAvecFiltres(Map<String, Object> criteres, int debut, int nombre) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Mouvement> rechercherParRequete(String requete, Object... parametres) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Mouvement trouverUn(Object cle) {
        Mouvement mouvO = new Mouvement();
        try {
            String requete = "SELECT idMouv, typeMouv, codeMouv, dateHeureMouv, motifMouv, etatMouv, initiateurMouv, autreInfoMouv, idPersonneMouv FROM mouvement WHERE idMouv = " + cle;
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);
            while (rs.next()) {
                mouvO.setIdMouv(rs.getLong("idMouv"));
                mouvO.setTypeMouv(rs.getString("typeMouv"));
                mouvO.setCodeMouv(rs.getString("codeMouv"));
                mouvO.setDateMouv(rs.getTimestamp("dateHeureMouv"));
                mouvO.setMotifMouv(rs.getString("motifMouv"));
                mouvO.setEtatMouv(rs.getString("etatMouv"));
                mouvO.setIntiateurMouv(rs.getString("initiateurMouv"));
                mouvO.setAutreInfoMouv(rs.getString("autreInfoMouv"));
                //
                long idPers = rs.getLong("idPersonneMouv");
                mouvO.setIdPersonneMouv(new PersonneDAO().trouverUn(idPers));
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : MouvementDAO :: trouverUn \n  " + e.getMessage());
        }
        return mouvO;
    }

    @Override
    public Mouvement trouverUn2(Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Mouvement trouverUn3(Object cle) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Mouvement> trouverTous() {
        List<Mouvement> mouvList = new ArrayList<>();
        try {
            String req
                    = "SELECT m.idMouv, m.typeMouv, m.codeMouv, m.dateHeureMouv, "
                    + "m.motifMouv, m.etatMouv, m.initiateurMouv, m.autreInfoMouv, m.idPersonneMouv, "
                    + "(SELECT COUNT(le.idMouvementLe) FROM ligneentree le WHERE le.idMouvementLe = m.idMouv) AS nbLigneEntree "
                    + "FROM mouvement m WHERE  m.typeMouv = 'ENTREE' ORDER BY m.dateHeureMouv DESC";

            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(req);

            while (rs.next()) {
                Mouvement mouvO = new Mouvement();

                mouvO.setIdMouv(rs.getLong("idMouv"));
                mouvO.setTypeMouv(rs.getString("typeMouv"));
                mouvO.setCodeMouv(rs.getString("codeMouv"));
                mouvO.setDateMouv(rs.getTimestamp("dateHeureMouv"));
                mouvO.setMotifMouv(rs.getString("motifMouv"));
                mouvO.setEtatMouv(rs.getString("etatMouv"));
                mouvO.setIntiateurMouv(rs.getString("initiateurMouv"));
                mouvO.setAutreInfoMouv(rs.getString("autreInfoMouv"));

                //  nombre de lignes d’entrée
                mouvO.setNbLigneEntree(rs.getInt("nbLigneEntree"));

                // personne initiatrice
                long idPers = rs.getLong("idPersonneMouv");
                mouvO.setIdPersonneMouv(new PersonneDAO().trouverUn(idPers));

                mouvList.add(mouvO);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Erreur dans : MouvementDAO :: trouverTous \n" + e.getMessage()
            );
        }
        return mouvList;
    }

    @Override
    public List<Mouvement> trouverTous2() {
        List<Mouvement> mouvList = new ArrayList<>();
        try {
            String req
                    = "SELECT m.idMouv, m.typeMouv, m.codeMouv, m.dateHeureMouv, "
                    + "m.motifMouv, m.etatMouv, m.initiateurMouv, m.autreInfoMouv, m.idPersonneMouv, "
                    + "(SELECT COUNT(le.idMouvementLe) FROM ligneentree le WHERE le.idMouvementLe = m.idMouv) AS nbLigneEntree "
                    + "FROM mouvement m ORDER BY m.dateHeureMouv DESC";

            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(req);

            while (rs.next()) {
                Mouvement mouvO = new Mouvement();

                mouvO.setIdMouv(rs.getLong("idMouv"));
                mouvO.setTypeMouv(rs.getString("typeMouv"));
                mouvO.setCodeMouv(rs.getString("codeMouv"));
                mouvO.setDateMouv(rs.getTimestamp("dateHeureMouv"));
                mouvO.setMotifMouv(rs.getString("motifMouv"));
                mouvO.setEtatMouv(rs.getString("etatMouv"));
                mouvO.setIntiateurMouv(rs.getString("initiateurMouv"));
                mouvO.setAutreInfoMouv(rs.getString("autreInfoMouv"));

                //  nombre de lignes d’entrée
                mouvO.setNbLigneEntree(rs.getInt("nbLigneEntree"));

                // personne initiatrice
                long idPers = rs.getLong("idPersonneMouv");
                mouvO.setIdPersonneMouv(new PersonneDAO().trouverUn(idPers));

                mouvList.add(mouvO);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Erreur dans : MouvementDAO :: trouverTous2 \n" + e.getMessage()
            );
        }
        return mouvList;
    }

    @Override
    public List<Mouvement> trouverPlusieurs(Object valeur) {
        List<Mouvement> mouvList = new ArrayList<>();
        try {
            String requete = "SELECT idMouv, typeMouv, codeMouv, dateHeureMouv, motifMouv, etatMouv, initiateurMouv, autreInfoMouv, idPersonneMouv"
                    + " FROM mouvement WHERE idMouv = '%" + valeur + "%'";
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);
            while (rs.next()) {

                Mouvement mouvO = new Mouvement();
                mouvO.setIdMouv(rs.getLong("idMouv"));
                mouvO.setTypeMouv(rs.getString("typeMouv"));
                mouvO.setCodeMouv(rs.getString("codeMouv"));
                mouvO.setDateMouv(rs.getTimestamp("dateHeureMouv"));
                mouvO.setMotifMouv(rs.getString("motifMouv"));
                mouvO.setEtatMouv(rs.getString("etatMouv"));
                mouvO.setIntiateurMouv(rs.getString("initiateurMouv"));
                mouvO.setAutreInfoMouv(rs.getString("autreInfoMouv"));
                //
                long idPers = rs.getLong("idPersonneMouv");
                mouvO.setIdPersonneMouv(new PersonneDAO().trouverUn(idPers));
                //
                mouvList.add(mouvO);
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : MouvementDAO :: trouverPlusieurs \n" + e.getMessage());
        }
        return mouvList;
    }

    @Override
    public List<Mouvement> trouverPlusieurs2(Object valeur) {
        List<Mouvement> mouvList = new ArrayList<>();
        try {
            // On suppose que "valeur" est un tableau Object[] avec [type, mois, annee]
            Object[] params = (Object[]) valeur;
            String type = (String) params[0];
            int mois = (Integer) params[1];
            int annee = (Integer) params[2];

            // Construction de la requête avec Statement
            String requete = "SELECT idMouv, typeMouv, codeMouv, dateHeureMouv, motifMouv, etatMouv, "
                    + "initiateurMouv, autreInfoMouv, idPersonneMouv "
                    + "FROM mouvement "
                    + "WHERE typeMouv = '" + type + "' "
                    + "AND MONTH(dateHeureMouv) = " + mois + " "
                    + "AND YEAR(dateHeureMouv) = " + annee;
            System.out.println("Requete recherche plus =>" + requete);
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);

            while (rs.next()) {
                Mouvement mouvO = new Mouvement();
                mouvO.setIdMouv(rs.getLong("idMouv"));
                mouvO.setTypeMouv(rs.getString("typeMouv"));
                mouvO.setCodeMouv(rs.getString("codeMouv"));
                mouvO.setDateMouv(rs.getTimestamp("dateHeureMouv"));
                mouvO.setMotifMouv(rs.getString("motifMouv"));
                mouvO.setEtatMouv(rs.getString("etatMouv"));
                mouvO.setIntiateurMouv(rs.getString("initiateurMouv"));
                mouvO.setAutreInfoMouv(rs.getString("autreInfoMouv"));

                long idPers = rs.getLong("idPersonneMouv");
                mouvO.setIdPersonneMouv(new PersonneDAO().trouverUn(idPers));

                mouvList.add(mouvO);
            }

            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : MouvementDAO :: trouverPlusieurs2 \n" + e.getMessage());
        }
        return mouvList;
    }

    public List<Mouvement> trouverPlusieursSans(Object valeur) {
        List<Mouvement> mouvList = new ArrayList<>();
        try {
            // On suppose que "valeur" est un tableau Object[] avec [type, mois, annee]
            Object[] params = (Object[]) valeur;
            int mois = (Integer) params[0];
            int annee = (Integer) params[1];

            // Construction de la requête avec Statement
            String requete = "SELECT idMouv, typeMouv, codeMouv, dateHeureMouv, motifMouv, etatMouv, "
                    + "initiateurMouv, autreInfoMouv, idPersonneMouv "
                    + "FROM mouvement "
                    + "WHERE   MONTH(dateHeureMouv) = " + mois + " "
                    + "AND YEAR(dateHeureMouv) = " + annee;
            System.out.println("Requete recherche plus =>" + requete);
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);

            while (rs.next()) {
                Mouvement mouvO = new Mouvement();
                mouvO.setIdMouv(rs.getLong("idMouv"));
                mouvO.setTypeMouv(rs.getString("typeMouv"));
                mouvO.setCodeMouv(rs.getString("codeMouv"));
                mouvO.setDateMouv(rs.getTimestamp("dateHeureMouv"));
                mouvO.setMotifMouv(rs.getString("motifMouv"));
                mouvO.setEtatMouv(rs.getString("etatMouv"));
                mouvO.setIntiateurMouv(rs.getString("initiateurMouv"));
                mouvO.setAutreInfoMouv(rs.getString("autreInfoMouv"));

                long idPers = rs.getLong("idPersonneMouv");
                mouvO.setIdPersonneMouv(new PersonneDAO().trouverUn(idPers));

                mouvList.add(mouvO);
            }

            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : MouvementDAO :: trouverPlusieursSans \n" + e.getMessage());
        }
        return mouvList;
    }

    public int compteMouvement() {

        int total = 0;

        try {

            String requete = "SELECT COUNT(*) AS total FROM mouvement WHERE etatMouv = 'valider' AND typeMouv = 'ENTREE'";

            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();

            ResultSet rs = con.executeurdeRequeteSelect(requete);

            if (rs.next()) {
                total = rs.getInt("total");
            }

            rs.close();
            con.fermetureConnexion();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    "Erreur dans MouvemntDAO :: compteMouvement\n" + e.getMessage());
        }

        return total;
    }

    public List<Mouvement> trouverPlusieursSansTypeBetween(Object valeur) {
        List<Mouvement> mouvList = new ArrayList<>();
        try {
            // On suppose que "valeur" est un tableau Object[] avec [type, mois, annee]
            Object[] params = (Object[]) valeur;
            String DateDebut = DateTraitement.dateToStringDdMmYyyy((Date) params[0]);
            String DateFin = DateTraitement.dateToStringDdMmYyyy((Date) params[1]);

            // Construction de la requête avec Statement
            String requete = "SELECT idMouv, typeMouv, codeMouv, dateHeureMouv, motifMouv, etatMouv, "
                    + "initiateurMouv, autreInfoMouv, idPersonneMouv "
                    + "FROM mouvement "
                    + "WHERE   dateHeureMouv BETWEEN '" + DateDebut + "' AND '" + DateFin + "' ";
            System.out.println("Requete recherche plus =>" + requete);
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);

            while (rs.next()) {
                Mouvement mouvO = new Mouvement();
                mouvO.setIdMouv(rs.getLong("idMouv"));
                mouvO.setTypeMouv(rs.getString("typeMouv"));
                mouvO.setCodeMouv(rs.getString("codeMouv"));
                mouvO.setDateMouv(rs.getTimestamp("dateHeureMouv"));
                mouvO.setMotifMouv(rs.getString("motifMouv"));
                mouvO.setEtatMouv(rs.getString("etatMouv"));
                mouvO.setIntiateurMouv(rs.getString("initiateurMouv"));
                mouvO.setAutreInfoMouv(rs.getString("autreInfoMouv"));

                long idPers = rs.getLong("idPersonneMouv");
                mouvO.setIdPersonneMouv(new PersonneDAO().trouverUn(idPers));

                mouvList.add(mouvO);
            }

            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : MouvementDAO :: trouverPlusieursSansTypeBetween \n" + e.getMessage());
        }
        return mouvList;
    }

    public List<Mouvement> trouverPlusieursBetween(Object valeur) {
        List<Mouvement> mouvList = new ArrayList<>();
        try {
            // On suppose que "valeur" est un tableau Object[] avec [type, mois, annee]
            Object[] params = (Object[]) valeur;
            String type = (String) params[0];
            String DateDebut = DateTraitement.dateToStringDdMmYyyy((Date) params[1]);
            String DateFin = DateTraitement.dateToStringDdMmYyyy((Date) params[2]);

            // Construction de la requête avec Statement
            String requete = "SELECT idMouv, typeMouv, codeMouv, dateHeureMouv, motifMouv, etatMouv, "
                    + "initiateurMouv, autreInfoMouv, idPersonneMouv "
                    + "FROM mouvement "
                    + "WHERE typeMouv = '" + type + "'  AND   dateHeureMouv BETWEEN '" + DateDebut + "' AND '" + DateFin + "' ";
            System.out.println("Requete recherche plus =>" + requete);
            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);

            while (rs.next()) {
                Mouvement mouvO = new Mouvement();
                mouvO.setIdMouv(rs.getLong("idMouv"));
                mouvO.setTypeMouv(rs.getString("typeMouv"));
                mouvO.setCodeMouv(rs.getString("codeMouv"));
                mouvO.setDateMouv(rs.getTimestamp("dateHeureMouv"));
                mouvO.setMotifMouv(rs.getString("motifMouv"));
                mouvO.setEtatMouv(rs.getString("etatMouv"));
                mouvO.setIntiateurMouv(rs.getString("initiateurMouv"));
                mouvO.setAutreInfoMouv(rs.getString("autreInfoMouv"));

                long idPers = rs.getLong("idPersonneMouv");
                mouvO.setIdPersonneMouv(new PersonneDAO().trouverUn(idPers));

                mouvList.add(mouvO);
            }

            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : MouvementDAO :: trouverPlusieursBetween \n" + e.getMessage());
        }
        return mouvList;
    }

    @Override
    public List<Mouvement> trouverPlusieurs3(Object valeur
    ) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Mouvement> trouverPlusieurs4(Map<String, Object> critere
    ) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Mouvement> trouverPlusieurs5(Map<String, Object> critere
    ) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Mouvement> trouverPlusieurs6(Map<String, Object> critere
    ) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Mouvement> trouverPlusieursParIntervalle(List<Mouvement> min, List<Mouvement> max
    ) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Mouvement> trouverPlusieursParIntervalle2(List<Mouvement> min, List<Mouvement> max
    ) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Mouvement> trouverPlusieursParIntervalle3(List<Mouvement> min, List<Mouvement> max
    ) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Mouvement> trouverPlusieursParIntervalle(String champTri, boolean ascendant, int page, int taillePage
    ) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Mouvement> trouverPlusieursParTri(String champTri, boolean ascendant
    ) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<Mouvement> trouverPlusieursParPagination(int page, int taillePage
    ) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public List<Mouvement> trouverMouvementsAujourdhui() {
        List<Mouvement> listeMouv = new ArrayList<>();
        try {
            String requete = "SELECT idMouv, typeMouv, codeMouv, dateHeureMouv, motifMouv, etatMouv,initiateurMouv, autreInfoMouv,idPersonneMouv "
                    + " FROM mouvement WHERE DATE(dateHeureMouv) = CURDATE() ORDER BY dateHeureMouv DESC LIMIT 16";

            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);

            while (rs.next()) {
                Mouvement mouvO = new Mouvement();
                //
                mouvO.setIdMouv(rs.getLong("idMouv"));
                mouvO.setTypeMouv(rs.getString("typeMouv"));
                mouvO.setCodeMouv(rs.getString("codeMouv"));
                mouvO.setDateMouv(rs.getTimestamp("dateHeureMouv"));
                mouvO.setMotifMouv(rs.getString("etatMouv"));
                mouvO.setEtatMouv(rs.getString("etatMouv"));
                mouvO.setIntiateurMouv(rs.getString("initiateurMouv"));
                mouvO.setAutreInfoMouv(rs.getString("autreInfoMouv"));
                // Objet lié
                long idPers = rs.getLong("idPersonneMouv");
                mouvO.setIdPersonneMouv(new PersonneDAO().trouverUn(idPers));
                //
                listeMouv.add(mouvO);
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : MouvementDAO :: trouverMouvementsAujourdhui\n  " + e.getMessage());
        }
        return listeMouv;
    }
//

    public List<Mouvement> trouverMouvementsSemaine() {
        List<Mouvement> listeMouv = new ArrayList<>();
        try {
            String requete = "SELECT idMouv, typeMouv, codeMouv, dateHeureMouv, motifMouv, etatMouv,initiateurMouv, autreInfoMouv,idPersonneMouv "
                    + " FROM mouvement WHERE YEARWEEK(dateHeureMouv, 1) = YEARWEEK(CURDATE(), 1) ORDER BY dateHeureMouv DESC LIMIT 16";

            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);

            while (rs.next()) {
                Mouvement mouvO = new Mouvement();
                //
                mouvO.setIdMouv(rs.getLong("idMouv"));
                mouvO.setTypeMouv(rs.getString("typeMouv"));
                mouvO.setCodeMouv(rs.getString("codeMouv"));
                mouvO.setDateMouv(rs.getTimestamp("dateHeureMouv"));
                mouvO.setMotifMouv(rs.getString("motifMouv"));
                mouvO.setEtatMouv(rs.getString("etatMouv"));
                mouvO.setIntiateurMouv(rs.getString("initiateurMouv"));
                mouvO.setAutreInfoMouv(rs.getString("autreInfoMouv"));
                // Objet lié
                long idPers = rs.getLong("idPersonneMouv");
                mouvO.setIdPersonneMouv(new PersonneDAO().trouverUn(idPers));
                //
                listeMouv.add(mouvO);
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : MouvementDAO :: trouverMouvementsSemaine\n  " + e.getMessage());
        }
        return listeMouv;
    }
    //

    public List<Mouvement> trouverMouvementsMois() {
        List<Mouvement> listeMouv = new ArrayList<>();
        try {
            String requete = "SELECT idMouv, typeMouv, codeMouv, dateHeureMouv, motifMouv, etatMouv,initiateurMouv, autreInfoMouv,idPersonneMouv "
                    + "FROM mouvement WHERE MONTH(dateHeureMouv) = MONTH(CURDATE()) AND YEAR(dateHeureMouv) = YEAR(CURDATE()) ORDER BY dateHeureMouv DESC LIMIT 16";

            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);

            while (rs.next()) {
                Mouvement mouvO = new Mouvement();
                //
                mouvO.setIdMouv(rs.getLong("idMouv"));
                mouvO.setTypeMouv(rs.getString("typeMouv"));
                mouvO.setCodeMouv(rs.getString("codeMouv"));
                mouvO.setDateMouv(rs.getTimestamp("dateHeureMouv"));
                mouvO.setMotifMouv(rs.getString("etatMouv"));
                mouvO.setEtatMouv(rs.getString("etatMouv"));
                mouvO.setIntiateurMouv(rs.getString("initiateurMouv"));
                mouvO.setAutreInfoMouv(rs.getString("autreInfoMouv"));
                // Objet lié
                long idPers = rs.getLong("idPersonneMouv");
                mouvO.setIdPersonneMouv(new PersonneDAO().trouverUn(idPers));
                //
                listeMouv.add(mouvO);
            }
            con.fermetureConnexion();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : MouvementDAO :: trouverMouvementsMois\n  " + e.getMessage());
        }
        return listeMouv;
    }
//

    public List<Mouvement> trouverTousEntrees() {
        List<Mouvement> mouvList = new ArrayList<>();
        try {
            String req
                    = "SELECT m.idMouv, m.typeMouv, m.codeMouv, m.dateHeureMouv, "
                    + "m.motifMouv, m.etatMouv, m.initiateurMouv, m.autreInfoMouv, m.idPersonneMouv, "
                    + "(SELECT COUNT(le.idMouvementLe) FROM ligneentree le WHERE le.idMouvementLe = m.idMouv) AS nbLigneEntree "
                    + "FROM mouvement m WHERE  m.typeMouv = 'ENTREE'  ORDER BY m.dateHeureMouv DESC";

            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(req);

            while (rs.next()) {
                Mouvement mouvO = new Mouvement();

                mouvO.setIdMouv(rs.getLong("idMouv"));
                mouvO.setTypeMouv(rs.getString("typeMouv"));
                mouvO.setCodeMouv(rs.getString("codeMouv"));
                mouvO.setDateMouv(rs.getTimestamp("dateHeureMouv"));
                mouvO.setMotifMouv(rs.getString("motifMouv"));
                mouvO.setEtatMouv(rs.getString("etatMouv"));
                mouvO.setIntiateurMouv(rs.getString("initiateurMouv"));
                mouvO.setAutreInfoMouv(rs.getString("autreInfoMouv"));

                //  nombre de lignes d’entrée
                mouvO.setNbLigneEntree(rs.getInt("nbLigneEntree"));

                // personne initiatrice
                long idPers = rs.getLong("idPersonneMouv");
                mouvO.setIdPersonneMouv(new PersonneDAO().trouverUn(idPers));

                mouvList.add(mouvO);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Erreur dans : MouvementDAO :: trouverTous2 \n" + e.getMessage()
            );
        }
        return mouvList;
    }
//

    public List<Mouvement> trouverTousSorties() {
        List<Mouvement> mouvList = new ArrayList<>();
        try {
            String req
                    = "SELECT m.idMouv, m.typeMouv, m.codeMouv, m.dateHeureMouv, "
                    + "m.motifMouv, m.etatMouv, m.initiateurMouv, m.autreInfoMouv, m.idPersonneMouv, "
                    + "(SELECT COUNT(ls.idMouvementLs) FROM lignesortie ls WHERE ls.idMouvementLs = m.idMouv) AS nbLigneSortie "
                    + "FROM mouvement m WHERE  m.typeMouv = 'SORTIE' ORDER BY m.dateHeureMouv DESC";

            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(req);

            while (rs.next()) {
                Mouvement mouvO = new Mouvement();

                mouvO.setIdMouv(rs.getLong("idMouv"));
                mouvO.setTypeMouv(rs.getString("typeMouv"));
                mouvO.setCodeMouv(rs.getString("codeMouv"));
                mouvO.setDateMouv(rs.getTimestamp("dateHeureMouv"));
                mouvO.setMotifMouv(rs.getString("motifMouv"));
                mouvO.setEtatMouv(rs.getString("etatMouv"));
                mouvO.setIntiateurMouv(rs.getString("initiateurMouv"));
                mouvO.setAutreInfoMouv(rs.getString("autreInfoMouv"));

                //  nombre de lignes d’entrée
                mouvO.setNbLigneEntree(rs.getInt("nbLigneSortie"));

                // personne initiatrice
                long idPers = rs.getLong("idPersonneMouv");
                mouvO.setIdPersonneMouv(new PersonneDAO().trouverUn(idPers));

                mouvList.add(mouvO);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Erreur dans : MouvementDAO :: trouverTous2 \n" + e.getMessage()
            );
        }
        return mouvList;
    }
//

    /**
     * Compte le nombre total de mouvements correspondant au critère de
     * recherche
     */
    public int compterMouvementsParCode(String motCher) {
        int total = 0;
        String requete = "";
        String nomFiltre = motCher.replace("'", "''");
        try {
            if (nomFiltre == null || nomFiltre.trim().isEmpty()) {
                // Compte tous les mouvements de type ENTREE
                requete = "SELECT COUNT(*) FROM mouvement WHERE typeMouv = 'ENTREE'";
            } else {
                // Compte les mouvements correspondant à la recherche
                requete = "SELECT COUNT(*) FROM mouvement WHERE codeMouv LIKE '%" + nomFiltre + "%' OR idMouv LIKE '%" + nomFiltre + "%' AND typeMouv = 'ENTREE'";
            }

            System.out.println("Requête comptage : " + requete);

            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);

            if (rs.next()) {
                total = rs.getInt(1);
            }

            con.fermetureConnexion();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : MouvementDAO :: compterMouvementsParCode \n" + e.getMessage());
        }

        return total;
    }

    public List<Mouvement> rechercherParCodeAvecPagination(String motCher, int page, int taillePage) {
        List<Mouvement> mouvList = new ArrayList<>();
        int offset = (page - 1) * taillePage;
        //
        String nomFiltre = motCher.replace("'", "''");
        //
        try {
            String requete;

            if (nomFiltre == null || nomFiltre.trim().isEmpty()) {
                // Recherche sans filtre
                requete = "SELECT m.idMouv, m.typeMouv, m.codeMouv, m.dateHeureMouv, m.motifMouv, m.etatMouv, "
                        + "m.initiateurMouv, m.autreInfoMouv, m.idPersonneMouv, "
                        + "(SELECT COUNT(le.idMouvementLe) FROM ligneentree le WHERE le.idMouvementLe = m.idMouv) AS nbLigneEntree "
                        + "FROM mouvement m "
                        + "WHERE m.typeMouv = 'ENTREE' "
                        + "ORDER BY m.dateHeureMouv DESC LIMIT " + taillePage + " OFFSET " + offset;
            } else {
                // Recherche avec filtre sur codeMouv ou idMouv
                // Correction: Ajout des parenthèses pour bien gérer le OR avec le AND
                requete = "SELECT m.idMouv, m.typeMouv, m.codeMouv, m.dateHeureMouv, m.motifMouv, m.etatMouv, "
                        + "m.initiateurMouv, m.autreInfoMouv, m.idPersonneMouv, "
                        + "(SELECT COUNT(le.idMouvementLe) FROM ligneentree le WHERE le.idMouvementLe = m.idMouv) AS nbLigneEntree "
                        + "FROM mouvement m "
                        + "WHERE (m.codeMouv LIKE '%" + nomFiltre + "%' OR m.idMouv LIKE '%" + nomFiltre + "%') "
                        + "AND m.typeMouv = 'ENTREE' "
                        + "ORDER BY m.dateHeureMouv DESC "
                        + "LIMIT " + taillePage + " OFFSET " + offset;
            }

            System.out.println("Requête recherche : " + requete);

            MaConnexionBD con = new MaConnexionBD();
            con.ouvrirConnexion();
            ResultSet rs = con.executeurdeRequeteSelect(requete);

            while (rs.next()) {
                Mouvement mouv = new Mouvement();

                mouv.setIdMouv(rs.getLong("idMouv"));
                mouv.setTypeMouv(rs.getString("typeMouv"));
                mouv.setCodeMouv(rs.getString("codeMouv"));
                mouv.setDateMouv(rs.getTimestamp("dateHeureMouv"));
                mouv.setMotifMouv(rs.getString("motifMouv"));
                mouv.setEtatMouv(rs.getString("etatMouv"));
                mouv.setIntiateurMouv(rs.getString("initiateurMouv"));
                mouv.setAutreInfoMouv(rs.getString("autreInfoMouv"));

                // Correction: Utiliser le bon nom de colonne (nbLigneEntree)
                mouv.setNbLigneEntree(rs.getInt("nbLigneEntree"));

                long idPers = rs.getLong("idPersonneMouv");
                PersonneDAO personneDao = new PersonneDAO();
                mouv.setIdPersonneMouv(personneDao.trouverUn(idPers));

                mouvList.add(mouv);
            }

            con.fermetureConnexion();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur dans : MouvementDAO :: rechercherParCodeAvecPagination \n" + e.getMessage());
            e.printStackTrace();
        }

        return mouvList;
    }
}
