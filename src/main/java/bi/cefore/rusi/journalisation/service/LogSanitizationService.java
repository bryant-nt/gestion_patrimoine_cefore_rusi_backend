package bi.cefore.rusi.journalisation.service;

import java.util.regex.Pattern;
import org.springframework.stereotype.Service;

/**
 * Masque les données sensibles avant écriture dans les journaux (mots de passe, jetons, numéros de compte).
 */
@Service
public class LogSanitizationService {

    private static final Pattern MDP = Pattern.compile("(?i)(\"?(mot_?de_?passe|password|motDePasse|token|jeton|refreshToken|accessToken|secret)\"?\\s*[:=]\\s*\"?)[^\",\\s}]+");
    private static final Pattern BEARER = Pattern.compile("(?i)bearer\\s+[A-Za-z0-9._\\-]+");
    private static final Pattern COMPTE = Pattern.compile("\\b\\d{10,30}\\b");

    public static String nettoyer(String s, int max) {
        if (s == null) {
            return null;
        }
        String r = MDP.matcher(s).replaceAll("$1***");
        r = BEARER.matcher(r).replaceAll("Bearer ***");
        r = COMPTE.matcher(r).replaceAll("****");
        return r.length() > max ? r.substring(0, max) : r;
    }

    public String masquer(String s) {
        return nettoyer(s, 4000);
    }
}
