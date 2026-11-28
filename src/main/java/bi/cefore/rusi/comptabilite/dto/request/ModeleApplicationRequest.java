package bi.cefore.rusi.comptabilite.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Application d'un modèle d'écriture pour un montant donné.
 */
public record ModeleApplicationRequest(BigDecimal montant, LocalDate datePiece, String libelle, Long tiersId) {
}
