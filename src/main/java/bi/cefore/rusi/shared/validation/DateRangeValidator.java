package bi.cefore.rusi.shared.validation;

import bi.cefore.rusi.shared.exception.BusinessException;
import java.time.LocalDate;

/**
 * Contrôle de cohérence d'un intervalle de dates.
 */
public final class DateRangeValidator {

    private DateRangeValidator() {
    }

    public static void verifier(LocalDate debut, LocalDate fin, String libelle) {
        if (debut != null && fin != null && fin.isBefore(debut)) {
            throw new BusinessException(libelle + " : la date de fin doit être postérieure à la date de début.");
        }
    }
}
