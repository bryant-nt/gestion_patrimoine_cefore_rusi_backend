package bi.cefore.rusi.comptabilite.dto.request;

import java.util.List;

/**
 * Lignes à lettrer ensemble.
 */
public record LettrerRequest(List<Long> ligneIds) {
}
