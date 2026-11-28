package bi.cefore.rusi.shared.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import org.junit.jupiter.api.Test;

class MoneyUtilsTest {

    @Test
    void nullVautZero() {
        assertEquals(0, MoneyUtils.nz(null).signum());
    }

    @Test
    void egalitesIndependantesDeLEchelle() {
        assertTrue(MoneyUtils.egaux(new BigDecimal("10.0"), new BigDecimal("10.00")));
    }

    @Test
    void masquageCompte() {
        assertEquals("********6789", MasqueUtils.masquer("0012345678906789"));
    }
}
