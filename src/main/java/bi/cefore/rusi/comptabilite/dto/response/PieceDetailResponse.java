package bi.cefore.rusi.comptabilite.dto.response;

import java.util.List;
import java.util.Map;

/**
 * Pièce comptable avec ses lignes, totaux et contrôles.
 */
public record PieceDetailResponse(Map<String, Object> piece, List<Map<String, Object>> lignes, boolean equilibree,
                                  java.math.BigDecimal totalDebit, java.math.BigDecimal totalCredit) {
}
