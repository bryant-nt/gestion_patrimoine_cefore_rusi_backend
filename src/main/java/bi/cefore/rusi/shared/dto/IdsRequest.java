package bi.cefore.rusi.shared.dto;

import java.util.List;

/**
 * Liste d'identifiants (traitements par lot).
 */
public record IdsRequest(List<Long> ids) {
}
