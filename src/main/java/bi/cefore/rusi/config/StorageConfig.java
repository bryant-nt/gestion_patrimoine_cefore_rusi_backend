package bi.cefore.rusi.config;

import bi.cefore.rusi.shared.security.ChiffrementConverter;
import jakarta.annotation.PostConstruct;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.util.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;

/**
 * Prépare le dossier de stockage documentaire et la clé de chiffrement des données sensibles.
 */
@Configuration
public class StorageConfig {

    private static final Logger LOG = LoggerFactory.getLogger(StorageConfig.class);
    private final ApplicationProperties props;

    public StorageConfig(ApplicationProperties props) {
        this.props = props;
    }

    @PostConstruct
    public void initialiser() throws Exception {
        Path p = Paths.get(props.getStockage().getChemin()).toAbsolutePath();
        Files.createDirectories(p);
        LOG.info("Stockage documentaire : {}", p);
        String cle = props.getSecurite().getCleChiffrement();
        byte[] k;
        if (cle != null && !cle.isBlank()) {
            try {
                k = Base64.getDecoder().decode(cle);
            } catch (IllegalArgumentException e) {
                k = cle.getBytes(StandardCharsets.UTF_8);
            }
        } else {
            LOG.warn("Aucune clé CEFORE_ENCRYPTION_KEY fournie : clé dérivée du secret JWT (à remplacer en production).");
            k = props.getJwt().getSecret().getBytes(StandardCharsets.UTF_8);
        }
        if (k.length != 32) {
            k = MessageDigest.getInstance("SHA-256").digest(k);
        }
        ChiffrementConverter.definirCle(k);
    }

    public Path racine() {
        return Paths.get(props.getStockage().getChemin()).toAbsolutePath();
    }
}
