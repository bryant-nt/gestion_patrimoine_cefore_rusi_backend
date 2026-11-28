package bi.cefore.rusi.shared.util;

/**
 * Masquage des données sensibles pour l'affichage (numéros de compte, IBAN…).
 */
public final class MasqueUtils {

    private MasqueUtils() {
    }

    public static String masquer(String v) {
        if (v == null || v.isEmpty()) {
            return v;
        }
        if (v.length() <= 4) {
            return "****";
        }
        return "*".repeat(Math.min(8, v.length() - 4)) + v.substring(v.length() - 4);
    }

    public static boolean estMasque(String v) {
        return v != null && v.contains("*");
    }
}
