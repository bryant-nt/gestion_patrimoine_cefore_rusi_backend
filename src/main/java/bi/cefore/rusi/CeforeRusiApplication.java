package bi.cefore.rusi;

import bi.cefore.rusi.config.ApplicationProperties;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;

/**
 * Point d'entrée de l'ERP intégré CEFORE-RUSI.
 */
@SpringBootApplication
@EnableConfigurationProperties(ApplicationProperties.class)
public class CeforeRusiApplication {

    public static void main(String[] args) {
        SpringApplication.run(CeforeRusiApplication.class, args);
    }
}
