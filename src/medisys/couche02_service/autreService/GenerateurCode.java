/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package medisys.couche02_service.autreService;

import java.security.SecureRandom;

/**
 *
 * @author HP ELITEBOOK
 */
public class GenerateurCode {
    // Caractères autorisés : Lettres majuscules et chiffres
    private static final String CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
    private static final SecureRandom RANDOM = new SecureRandom();

    /**
     * Génère un code alphanumérique aléatoire de 10 caractères
     * @return String code
     */
    public static String genererCodeMouvement() {
        StringBuilder code = new StringBuilder(10);
        
        for (int i = 0; i < 10; i++) {
            // Sélectionne un index aléatoire dans la chaîne CHARS
            int index = RANDOM.nextInt(CHARS.length());
            // Ajoute le caractère correspondant au code
            code.append(CHARS.charAt(index));
        }
        
        return code.toString();
    }
}
