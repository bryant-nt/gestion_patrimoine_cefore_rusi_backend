// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.workflow.service.impl;

import bi.cefore.rusi.workflow.dto.request.WorkflowAffectationRequest;
import bi.cefore.rusi.workflow.dto.response.WorkflowAffectationResponse;
import bi.cefore.rusi.workflow.entity.WorkflowAffectation;
import bi.cefore.rusi.workflow.mapper.WorkflowAffectationMapper;
import bi.cefore.rusi.workflow.repository.WorkflowAffectationRepository;
import bi.cefore.rusi.workflow.service.WorkflowAffectationService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de workflow affectations (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class WorkflowAffectationServiceImpl extends AbstractCrudService<WorkflowAffectation, WorkflowAffectationRequest, WorkflowAffectationResponse> implements WorkflowAffectationService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("workflow_affectations", "workflow", "WORKFLOW_AFFECTATIONS")
            .search("typeAffectation")
            .field("workflowEtapeId", FieldType.LONG)
            .field("utilisateurId", FieldType.LONG)
            .field("serviceId", FieldType.LONG)
            .field("roleId", FieldType.LONG)
            .field("typeAffectation", FieldType.STRING)
            .field("estResponsable", FieldType.BOOLEAN)
            .field("estObligatoire", FieldType.BOOLEAN)
            .field("peutDeleguer", FieldType.BOOLEAN)
            .field("delaiHeures", FieldType.INTEGER)
            .build();

    public WorkflowAffectationServiceImpl(WorkflowAffectationRepository repository, WorkflowAffectationMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
