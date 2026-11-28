package bi.cefore.rusi.shared.validation;

import bi.cefore.rusi.shared.exception.BusinessException;
import java.math.BigDecimal;

/**
 * Contrôles de montants.
 */
public final class AmountValidator {

    private AmountValidator() {
    }

    public static void positif(BigDecimal montant, String libelle) {
        if (montant == null || montant.signum() <= 0) {
            throw new BusinessException(libelle + " doit être strictement positif.");
        }
    }

    public static void plafond(BigDecimal montant, BigDecimal plafond, String message) {
        if (montant != null && plafond != null && montant.compareTo(plafond) > 0) {
            throw new BusinessException(message);
        }
    }
}
