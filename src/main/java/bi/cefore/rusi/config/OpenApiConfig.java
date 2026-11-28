package bi.cefore.rusi.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Documentation Swagger / OpenAPI (http://localhost:8080/swagger-ui.html).
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI ceforeOpenApi(ApplicationProperties props) {
        return new OpenAPI()
                .info(new Info().title("ERP CEFORE-RUSI — API")
                        .description("API REST de l'ERP intégré : comptabilité, budget/PTBA, trésorerie, RH, paie, achats, stocks, patrimoine, projets, prévisions, GED et workflows.")
                        .version(props.getApplication().getVersion())
                        .contact(new Contact().name("CEFORE-RUSI")))
                .components(new Components().addSecuritySchemes("bearerAuth",
                        new SecurityScheme().type(SecurityScheme.Type.HTTP).scheme("bearer").bearerFormat("JWT")))
                .addSecurityItem(new SecurityRequirement().addList("bearerAuth"));
    }
}
