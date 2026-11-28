package bi.cefore.rusi.shared.crud;

import bi.cefore.rusi.audit.service.AuditService;
import bi.cefore.rusi.audit.service.CorbeilleService;
import bi.cefore.rusi.referentiel.service.GenerateurNumeroService;
import bi.cefore.rusi.security.authorization.DataScopeService;
import bi.cefore.rusi.shared.context.RequestContext;
import bi.cefore.rusi.shared.util.SecurityUtils;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Component;

/**
 * Regroupe les services transverses utilisés par tous les services CRUD
 * (audit, corbeille, numérotation, périmètre, contexte de requête).
 */
@Component
public class CrudSupport {

    private final AuditService auditService;
    private final CorbeilleService corbeilleService;
    private final GenerateurNumeroService numerotationService;
    private final DataScopeService dataScopeService;
    private final RequestContext requestContext;
    private final ObjectMapper objectMapper;

    public CrudSupport(AuditService auditService, CorbeilleService corbeilleService, GenerateurNumeroService numerotationService,
                       DataScopeService dataScopeService, RequestContext requestContext, ObjectMapper objectMapper) {
        this.auditService = auditService;
        this.corbeilleService = corbeilleService;
        this.numerotationService = numerotationService;
        this.dataScopeService = dataScopeService;
        this.requestContext = requestContext;
        this.objectMapper = objectMapper;
    }

    public AutoFillContext autoFill() {
        final Long entite = requestContext.entiteId();
        final Long exC = requestContext.exerciceComptableId();
        final Long exB = requestContext.exerciceBudgetaireId();
        final Long user = SecurityUtils.utilisateurIdCourant();
        return new AutoFillContext() {
            @Override
            public Long entiteId() {
                return entite;
            }

            @Override
            public Long exerciceComptableId() {
                return exC;
            }

            @Override
            public Long exerciceBudgetaireId() {
                return exB;
            }

            @Override
            public Long utilisateurId() {
                return user;
            }

            @Override
            public String prochainNumero(String typeDocument) {
                return numerotationService.prochainNumero(entite == null ? 1L : entite, typeDocument);
            }
        };
    }

    public AuditService audit() {
        return auditService;
    }

    public CorbeilleService corbeille() {
        return corbeilleService;
    }

    public GenerateurNumeroService numerotation() {
        return numerotationService;
    }

    public DataScopeService scope() {
        return dataScopeService;
    }

    public RequestContext context() {
        return requestContext;
    }

    public ObjectMapper objectMapper() {
        return objectMapper;
    }
}
