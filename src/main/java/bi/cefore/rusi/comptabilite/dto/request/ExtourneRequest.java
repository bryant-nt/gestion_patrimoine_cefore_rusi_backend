package bi.cefore.rusi.comptabilite.dto.request;

import java.time.LocalDate;

/**
 * Extourne (contrepassation) d'une pièce comptabilisée.
 */
public record ExtourneRequest(LocalDate dateExtourne, String motif) {
}
