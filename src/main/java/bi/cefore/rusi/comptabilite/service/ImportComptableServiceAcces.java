package bi.cefore.rusi.comptabilite.service;

import java.io.InputStream;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Accès public aux utilitaires de lecture CSV partagés (relevés bancaires, imports de masse).
 */
public final class ImportComptableServiceAcces {

    private ImportComptableServiceAcces() {
    }

    public static List<String[]> lire(InputStream in) {
        return ImportComptableService.lire(in);
    }

    public static LocalDate date(String s) {
        return ImportComptableService.date(s);
    }

    public static BigDecimal montant(String s) {
        return ImportComptableService.montant(s);
    }
}
