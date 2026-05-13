/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package medisys.couche02_service.autreService;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.nio.file.Path;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

/**
 *
 * @author Lasourceplus
 */
public class ImageTraitementService {

    public static byte[] imageToBinaire(String urlImage) {
        //
        byte[] byteImg = null;
        //
        try {
            File fic = new File(urlImage);
            //
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            //
            BufferedImage img = ImageIO.read(fic);
            //
            ImageIO.write(img, "jpg", baos);
            //
            byteImg = baos.toByteArray();
            //
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur_imageTraitementService.imageToBinaire(...) ::: " + e.getMessage(), "Erreur_BD", JOptionPane.ERROR_MESSAGE);
        }
        return byteImg;
    }

    public static byte[] imageToBinaire(Path pathImage) {
        //
        byte[] byteImg = null;
        //
        try {
            //
            if (pathImage == null) {
                //
                return byteImg;
            }
            //
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            //
            BufferedImage img = ImageIO.read(pathImage.toFile());
            //
            ImageIO.write(img, "jpg", baos);
            //
            byteImg = baos.toByteArray();
            //
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur_imageTraitementService.imageToBinaire(...) ::: " + e.getMessage(), "Erreur_BD", JOptionPane.ERROR_MESSAGE);
        }
        return byteImg;
    }

    public static Image binaireToImage(byte[] imageBinaire) {
        //
        Image img = null;
        //
        try {
            //
            BufferedImage img01 = ImageIO.read(new ByteArrayInputStream(imageBinaire));
            //
            img = img01;
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur_imageTraitementService.imageToBinaire(...) ::: " + e.getMessage(), "Erreur_BD", JOptionPane.ERROR_MESSAGE);
        }
        return img;
    }

    public static void imageIntoLabelFromBinaire(byte[] imageBinaire, JLabel lblImage) {
        try {
            //
            lblImage.setText("");
            //
            BufferedImage img01 = ImageIO.read(new ByteArrayInputStream(imageBinaire));
            //
//            Image imageTraitEe = img01.getScaledInstance(lblImage.getWidth(), lblImage.getHeight(), Image.SCALE_SMOOTH);
            Image imageTraitEe = img01.getScaledInstance(533, 600, Image.SCALE_SMOOTH);
            lblImage.setIcon(new ImageIcon(imageTraitEe));
            //            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Erreur_imageTraitementService.imageDansLabelFromBinaire(...) ::: " + e.getMessage(), "Erreur_BD", JOptionPane.ERROR_MESSAGE);
        }
    }

    //
    public static ImageIcon imageIntoLabel(Image img, JLabel lblImage) {
        if (img == null) {
            return null;
        }

        try {
            lblImage.setText("");
            // On utilise des dimensions fixes comme demandé (533x600) 
            // ou celles du label si elles sont déjà définies
            int w = (lblImage.getWidth() > 0) ? lblImage.getWidth() :  544;
            int h = (lblImage.getHeight() > 0) ? lblImage.getHeight() : 465;

            Image scaledImg = img.getScaledInstance(w, h, Image.SCALE_SMOOTH);
            return new ImageIcon(scaledImg);
        } catch (Exception e) {
            System.err.println("Erreur de redimensionnement : " + e.getMessage());
            return null;
        }
    }
    //
    public static ImageIcon imageIntoLabel2(Image img, JLabel lblImage) {
        if (img == null) {
            return null;
        }

        try {
            lblImage.setText("");
            // On utilise des dimensions fixes comme demandé (533x600) 
            // ou celles du label si elles sont déjà définies
            int w = (lblImage.getWidth() > 0) ? lblImage.getWidth() :  725;
            int h = (lblImage.getHeight() > 0) ? lblImage.getHeight() : 835;

            Image scaledImg = img.getScaledInstance(w, h, Image.SCALE_SMOOTH);
            return new ImageIcon(scaledImg);
        } catch (Exception e) {
            System.err.println("Erreur de redimensionnement : " + e.getMessage());
            return null;
        }
    }
}
