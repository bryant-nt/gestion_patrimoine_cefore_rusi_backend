// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.service.impl;

import bi.cefore.rusi.previsions.dto.request.PlanFinancementRequest;
import bi.cefore.rusi.previsions.dto.response.PlanFinancementResponse;
import bi.cefore.rusi.previsions.entity.PlanFinancement;
import bi.cefore.rusi.previsions.mapper.PlanFinancementMapper;
import bi.cefore.rusi.previsions.repository.PlanFinancementRepository;
import bi.cefore.rusi.previsions.service.PlanFinancementService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de plans financement (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class PlanFinancementServiceImpl extends AbstractCrudService<PlanFinancement, PlanFinancementRequest, PlanFinancementResponse> implements PlanFinancementService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("plans_financement", "previsions", "PLANS_FINANCEMENT")
            .entite("entiteId")
            .search("code", "libelle", "statut")
            .field("entiteId", FieldType.LONG)
            .field("projetPrevisionId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("montantTotalProjet", FieldType.DECIMAL)
            .field("montantTotalFinancement", FieldType.DECIMAL)
            .field("montantEcart", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("dateElaboration", FieldType.DATE)
            .field("statut", FieldType.STRING)
            .field("creePar", FieldType.LONG)
            .field("validePar", FieldType.LONG)
            .field("dateValidation", FieldType.DATETIME)
            .field("numeroVersion", FieldType.INTEGER)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public PlanFinancementServiceImpl(PlanFinancementRepository repository, PlanFinancementMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
