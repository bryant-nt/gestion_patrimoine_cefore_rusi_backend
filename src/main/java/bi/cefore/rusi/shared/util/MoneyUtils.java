package bi.cefore.rusi.shared.util;

import java.math.BigDecimal;
import java.math.RoundingMode;

/**
 * Calculs monétaires exacts (BigDecimal) et arrondis selon la devise (BIF sans décimales).
 */
public final class MoneyUtils {

    public static final BigDecimal CENT = new BigDecimal("100");

    private MoneyUtils() {
    }

    public static BigDecimal nz(BigDecimal v) {
        return v == null ? BigDecimal.ZERO : v;
    }

    public static BigDecimal arrondir(BigDecimal v, Integer decimales, String mode) {
        if (v == null) {
            return BigDecimal.ZERO;
        }
        int d = decimales == null ? 2 : decimales;
        RoundingMode rm;
        try {
            rm = mode == null ? RoundingMode.HALF_UP : RoundingMode.valueOf(mode);
        } catch (IllegalArgumentException e) {
            rm = RoundingMode.HALF_UP;
        }
        return v.setScale(d, rm);
    }

    public static BigDecimal arrondir(BigDecimal v, int decimales) {
        return arrondir(v, decimales, "HALF_UP");
    }

    public static BigDecimal pourcentage(BigDecimal base, BigDecimal taux) {
        return nz(base).multiply(nz(taux)).divide(CENT, 6, RoundingMode.HALF_UP);
    }

    public static BigDecimal taux(BigDecimal partie, BigDecimal total) {
        if (total == null || total.signum() == 0) {
            return BigDecimal.ZERO;
        }
        return nz(partie).multiply(CENT).divide(total, 2, RoundingMode.HALF_UP);
    }

    public static boolean egaux(BigDecimal a, BigDecimal b) {
        return nz(a).compareTo(nz(b)) == 0;
    }

    public static BigDecimal min(BigDecimal a, BigDecimal b) {
        return nz(a).compareTo(nz(b)) <= 0 ? nz(a) : nz(b);
    }

    public static BigDecimal max(BigDecimal a, BigDecimal b) {
        return nz(a).compareTo(nz(b)) >= 0 ? nz(a) : nz(b);
    }
}
