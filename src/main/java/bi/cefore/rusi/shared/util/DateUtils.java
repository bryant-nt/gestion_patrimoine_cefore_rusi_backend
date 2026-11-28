package bi.cefore.rusi.shared.util;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Outils de dates (bornes, jours ouvrés, chevauchements).
 */
public final class DateUtils {

    private DateUtils() {
    }

    public static boolean entre(LocalDate d, LocalDate debut, LocalDate fin) {
        return d != null && !d.isBefore(debut) && (fin == null || !d.isAfter(fin));
    }

    public static boolean chevauche(LocalDate d1, LocalDate f1, LocalDate d2, LocalDate f2) {
        return !d1.isAfter(f2 == null ? LocalDate.MAX : f2) && !d2.isAfter(f1 == null ? LocalDate.MAX : f1);
    }

    public static long joursOuvres(LocalDate debut, LocalDate fin) {
        long n = 0;
        for (LocalDate d = debut; !d.isAfter(fin); d = d.plusDays(1)) {
            switch (d.getDayOfWeek()) {
                case SATURDAY:
                case SUNDAY:
                    break;
                default:
                    n++;
            }
        }
        return n;
    }

    public static long mois(LocalDate debut, LocalDate fin) {
        return ChronoUnit.MONTHS.between(debut.withDayOfMonth(1), fin.withDayOfMonth(1));
    }
}
