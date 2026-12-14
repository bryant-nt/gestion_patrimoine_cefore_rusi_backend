package bi.cefore.rusi.rapports;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Montant écrit en toutes lettres (règles françaises), pour les bons de caisse et fiches de retrait. */
public final class MontantEnLettres {

    private static final String[] UNITES = {"zéro", "un", "deux", "trois", "quatre", "cinq", "six", "sept", "huit", "neuf", "dix", "onze", "douze", "treize",
        "quatorze", "quinze", "seize", "dix-sept", "dix-huit", "dix-neuf"};
    private static final String[] DIZAINES = {"", "", "vingt", "trente", "quarante", "cinquante", "soixante", "soixante", "quatre-vingt", "quatre-vingt"};

    private MontantEnLettres() {
    }

    public static String francs(BigDecimal montant) {
        if (montant == null) {
            return null;
        }
        long n = montant.abs().setScale(0, RoundingMode.HALF_UP).longValue();
        String t = lettres(n);
        t = Character.toUpperCase(t.charAt(0)) + t.substring(1);
        return t + (n > 1 && (n % 1_000_000 == 0) ? " de francs burundais" : " francs burundais");
    }

    static String lettres(long n) {
        if (n < 0) {
            return "moins " + lettres(-n);
        }
        if (n < 1000) {
            return centaines((int) n, true);
        }
        StringBuilder sb = new StringBuilder();
        long[] div = {1_000_000_000_000L, 1_000_000_000L, 1_000_000L, 1000L};
        String[] nom = {"billion", "milliard", "million", "mille"};
        long reste = n;
        for (int i = 0; i < div.length; i++) {
            long q = reste / div[i];
            reste %= div[i];
            if (q == 0) {
                continue;
            }
            if (i == 3) {
                sb.append(q == 1 ? "mille" : centaines((int) q, false) + " mille");
            } else {
                sb.append(lettres(q)).append(' ').append(nom[i]).append(q > 1 ? "s" : "");
            }
            sb.append(' ');
        }
        if (reste > 0) {
            sb.append(centaines((int) reste, true));
        }
        return sb.toString().trim();
    }

    private static String centaines(int n, boolean finale) {
        if (n < 100) {
            return dizaines(n, finale);
        }
        int c = n / 100;
        int r = n % 100;
        String debut = c == 1 ? "cent" : UNITES[c] + " cent" + (r == 0 && finale ? "s" : "");
        return r == 0 ? debut : debut + " " + dizaines(r, finale);
    }

    private static String dizaines(int n, boolean finale) {
        if (n < 20) {
            return UNITES[n];
        }
        int d = n / 10;
        int u = n % 10;
        if (d == 7 || d == 9) {
            return DIZAINES[d] + (d == 7 && u == 1 ? " et " : "-") + UNITES[10 + u];
        }
        if (u == 0) {
            return DIZAINES[d] + (d == 8 && finale ? "s" : "");
        }
        return DIZAINES[d] + (u == 1 && d != 8 ? " et un" : "-" + UNITES[u]);
    }
}
