/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche03_presentation.controlleur;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.JTable;
import medisys.couche01_dao.entite.Mouvement;
import medisys.couche01_dao.entite.Produit;
import medisys.couche01_dao.entiteSys.SysUtilisateur;
import medisys.couche02_service.autreService.DateTraitement;
import medisys.couche02_service.autreService.EtatLigneRenderer;
import medisys.couche02_service.entitesServices.MouvementService;
import medisys.couche02_service.entitesServices.ProduitService;

/**
 *
 * @author HP ELITEBOOK
 */
public class AccueilControleur {

    public static void detailAlertes(JTable alrteDetailTable) {

        ProduitService serProd = new ProduitService();

        List<Produit> listeProd = serProd.afficherTousProduitDetail();

        int row = listeProd.size();
        int col = 5;

        Object[][] data = new Object[row][col];
        int icpt = 0;

        for (Produit prodO : listeProd) {

            data[icpt][0] = icpt + 1;
            data[icpt][1] = prodO;
            data[icpt][2] = prodO.getQteStockProd();
            if (prodO.getQteStockProd() <= prodO.getSeuilMinProd() && (prodO.getQteStockProd() != 0)) {
                data[icpt][3] = "CRITIQUE";
            } else if (prodO.getQteStockProd() == 0) {
                data[icpt][3] = "RUPTURE ";
            }
            data[icpt][4] = DateTraitement.calculerNombreJours(prodO.getDateMajProd()) + " Jour(s)";

            icpt++;
        }
        //
        alrteDetailTable.setModel(new javax.swing.table.DefaultTableModel(
                data,
                new String[]{
                    "N°", "NOM PROD.", "Qte Prod", "ETAT", "DEPUIS"
                }
        ) {
            boolean[] canEdit = new boolean[]{
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        });
        EtatLigneRenderer renderer = new EtatLigneRenderer();

        for (int i = 0; i < alrteDetailTable.getColumnCount(); i++) {
            alrteDetailTable.getColumnModel().getColumn(i).setCellRenderer(renderer);
        }
    }

    //
    public static void afficheInfoUser(JLabel nomEtProfilSuLabel,  SysUtilisateur su) {
        if (su != null) {
            nomEtProfilSuLabel.setText(su.getNomsUt() +"| Profil : "+su.getProfilUt());

        } else {
            nomEtProfilSuLabel.setText("----");
        }
    }

    //
    public static void mouvementDuJour(JTable listeMouvJrTable) {
        //
        MouvementService mouvService = new MouvementService();
        //
        List<Mouvement> listMouv = mouvService.affichageMouvDuJour();
        //
        int row = listMouv.size();
        int col = 5;
        Object[][] data = new Object[row][col];
        int icpt = 0;
        //
        for (Mouvement mouvO : listMouv) {
            //
            data[icpt][0] = icpt + 1;
            data[icpt][1] = mouvO;
            data[icpt][2] = mouvO.getDateMouv();
            data[icpt][3] = mouvO.getTypeMouv();
            data[icpt][4] = mouvO.getEtatMouv();
            //      
            icpt++;
        }
        listeMouvJrTable.setModel(new javax.swing.table.DefaultTableModel(
                data,
                new String[]{
                    "N°", "CODE", "DATE", "TYPE", "ETAT"
                }
        ) {
            boolean[] canEdit = new boolean[]{
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        });
    }

    //
    public static void mouvementDeSemaine(JTable listeMouvSemaineTable) {
        //
        MouvementService mouvService = new MouvementService();
        //
        List<Mouvement> listMouv = mouvService.affichageMouvDeLaSemaine();
        //
        int row = listMouv.size();
        int col = 5;
        Object[][] data = new Object[row][col];
        int icpt = 0;
        //
        for (Mouvement mouvO : listMouv) {
            //
            data[icpt][0] = icpt + 1;
            data[icpt][1] = mouvO;
            data[icpt][2] = mouvO.getDateMouv();
            data[icpt][3] = mouvO.getTypeMouv();
            data[icpt][4] = mouvO.getEtatMouv();
            //      
            icpt++;
        }
        listeMouvSemaineTable.setModel(new javax.swing.table.DefaultTableModel(
                data,
                new String[]{
                    "N°", "CODE", "DATE", "TYPE", "ETAT"
                }
        ) {
            boolean[] canEdit = new boolean[]{
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        });
    }
//

    public static void mouvementDuMois(JTable listeMouvMoisTable) {
        //
        MouvementService mouvService = new MouvementService();
        //
        List<Mouvement> listMouv = mouvService.affichageMouvDuMois();
        //
        int row = listMouv.size();
        int col = 5;
        Object[][] data = new Object[row][col];
        int icpt = 0;
        //
        for (Mouvement mouvO : listMouv) {
            //
            data[icpt][0] = icpt + 1;
            data[icpt][1] = mouvO;
            data[icpt][2] = mouvO.getDateMouv();
            data[icpt][3] = mouvO.getTypeMouv();
            data[icpt][4] = mouvO.getEtatMouv();
            //      
            icpt++;
        }
        listeMouvMoisTable.setModel(new javax.swing.table.DefaultTableModel(
                data,
                new String[]{
                    "N°", "CODE", "DATE", "TYPE", "ETAT"
                }
        ) {
            boolean[] canEdit = new boolean[]{
                false, false, false, false, true
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit[columnIndex];
            }
        });
    }

    public static void nombreProduit(JLabel nbrProdLabel) {
        ProduitService prodSer = new ProduitService();
        nbrProdLabel.setText("" + prodSer.compterProduitsActifs());
    }

    //
    public static void nombreProduitRupture(JLabel nbrProdRupLabel) {
        ProduitService prodSer = new ProduitService();
        nbrProdRupLabel.setText("" + prodSer.compterProduitsRupture());
    }

    //
    public static void nombreProduitExpiration(JLabel nbrProdExpLabel) {
        ProduitService prodSer = new ProduitService();
        nbrProdExpLabel.setText("" + prodSer.compterProduitsExpirentDansUnMois());
    }

    //
    public static void nombreProduitFaibleStock(JLabel nbrProdFaibleStockLabel) {
        ProduitService prodSer = new ProduitService();
        nbrProdFaibleStockLabel.setText("" + prodSer.compterProduitsFaibleStock());
    }

    public static void nombreProduitExpires(JLabel compterProduitsExpires) {
        ProduitService prodSer = new ProduitService();
        compterProduitsExpires.setText("" + prodSer.compterProduitsExpire());
    }
}
