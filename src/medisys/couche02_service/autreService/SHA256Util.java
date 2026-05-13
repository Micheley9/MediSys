/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche02_service.autreService;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/**
 *
 * @author HP ELITEBOOK
 */
public class SHA256Util {

    public static String getSHA256Hash(String input) {
        try {
// 1. Obtenir une instance du MessageDigest pour SHA-256
            MessageDigest md = MessageDigest.getInstance("SHA-256");
// 2. Calculer le hash (retourne un tableau d'octets)
            byte[] hashBytes = md.digest(input.getBytes(StandardCharsets.UTF_8));
// 3. Convertir les octets en format hexadécimal
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Erreur: Algorithme SHA-256 non trouvé", e);
        }
    }

}
