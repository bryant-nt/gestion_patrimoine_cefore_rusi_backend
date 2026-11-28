package bi.cefore.rusi.shared.util;

import java.util.Locale;

/**
 * Outils de fichiers (extensions, noms sûrs).
 */
public final class FileUtils {

    private FileUtils() {
    }

    public static String extension(String nom) {
        if (nom == null) {
            return "";
        }
        int i = nom.lastIndexOf('.');
        return i < 0 ? "" : nom.substring(i + 1).toLowerCase(Locale.ROOT);
    }

    public static String nomSur(String nom) {
        if (nom == null) {
            return "fichier";
        }
        String n = nom.replace('\\', '/');
        n = n.substring(n.lastIndexOf('/') + 1);
        return n.replaceAll("[^A-Za-z0-9._ -]", "_");
    }
}
