package bi.cefore.rusi.previsions.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class EcheancierTest {

    private final PrevisionFinanciereService s = new PrevisionFinanciereService(null, null, null, null, null, null);

    @Test
    void annuitesConstantesSoldent() {
        List<Map<String, Object>> e = s.simuler(new PrevisionFinanciereService.EcheancierRequest(null, null, "EMP-1", new BigDecimal("12000000"),
                new BigDecimal("12"), 12, 1, LocalDate.of(2026, 1, 31), "ANNUITE_CONSTANTE", null, null));
        assertEquals(12, e.size());
        assertEquals(0, ((BigDecimal) e.get(11).get("soldeRestant")).signum());
    }
}
