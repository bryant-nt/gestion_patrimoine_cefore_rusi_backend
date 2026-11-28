package bi.cefore.rusi.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * Persistance JPA / Hibernate (le schéma est géré exclusivement par Flyway).
 */
@Configuration
@EnableTransactionManagement
@EnableJpaRepositories(basePackages = "bi.cefore.rusi")
public class JpaConfig {
}
