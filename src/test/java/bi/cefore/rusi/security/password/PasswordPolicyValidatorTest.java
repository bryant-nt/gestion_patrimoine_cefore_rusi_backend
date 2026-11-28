package bi.cefore.rusi.security.password;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

import bi.cefore.rusi.shared.exception.BusinessException;
import org.junit.jupiter.api.Test;

class PasswordPolicyValidatorTest {

    private final PasswordPolicyValidator v = new PasswordPolicyValidator();

    @Test
    void refuseMotDePasseFaible() {
        assertThrows(BusinessException.class, () -> v.valider("abc", 8));
        assertThrows(BusinessException.class, () -> v.valider("abcdefgh1", 8));
    }

    @Test
    void accepteMotDePasseRobuste() {
        assertDoesNotThrow(() -> v.valider("Admin@2026", 8));
    }
}
