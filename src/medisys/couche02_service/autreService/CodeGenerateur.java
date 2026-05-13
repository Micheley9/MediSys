/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche02_service.autreService;

/**
 *
 * @author imanikalumuna
 */
import java.security.SecureRandom;
import java.util.Locale;

public class CodeGenerateur {
    
    // On utilise SecureRandom pour une meilleure unicité par rapport au Random classique
    private static final SecureRandom random = new SecureRandom();

    /**
     * Génère un code de type PREFIX-XXXXXXXXXX (14 caractères au total)
     * @param prefix "SOR" ou "ENT"
     * @return String de 14 caractères
     */
    public static String genererCodeUnique(String prefix) {
        int longueurCible = 14;
        int longueurSuffixe = longueurCible - (prefix.length() + 1); // +1 pour le tiret
        
        // On génère des octets aléatoires
        byte[] values = new byte[longueurSuffixe / 2 + 1];
        random.nextBytes(values);
        
        // On convertit en Hexadécimal (comme les UUID)
        StringBuilder sb = new StringBuilder();
        for (byte b : values) {
            sb.append(String.format("%02X", b));
        }
        
        // On tronque pour obtenir exactement le nombre de caractères voulu
        String suffixe = sb.toString().substring(0, longueurSuffixe);
        
        return prefix.toUpperCase() + "-" + suffixe;
    }

}