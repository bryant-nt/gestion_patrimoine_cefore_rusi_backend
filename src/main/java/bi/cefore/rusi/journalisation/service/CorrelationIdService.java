package bi.cefore.rusi.journalisation.service;

import java.util.UUID;
import org.slf4j.MDC;
import org.springframework.stereotype.Service;

/**
 * Identifiant de corrélation propagé de l'écran à l'API puis aux journaux.
 */
@Service
public class CorrelationIdService {

    public static final String CLE = "correlationId";

    public String courant() {
        String c = MDC.get(CLE);
        return c == null ? nouveau() : c;
    }

    public String nouveau() {
        return UUID.randomUUID().toString();
    }
}
