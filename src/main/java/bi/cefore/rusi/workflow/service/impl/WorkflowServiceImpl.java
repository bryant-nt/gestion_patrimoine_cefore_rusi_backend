// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.workflow.service.impl;

import bi.cefore.rusi.workflow.dto.request.WorkflowRequest;
import bi.cefore.rusi.workflow.dto.response.WorkflowResponse;
import bi.cefore.rusi.workflow.entity.Workflow;
import bi.cefore.rusi.workflow.mapper.WorkflowMapper;
import bi.cefore.rusi.workflow.repository.WorkflowRepository;
import bi.cefore.rusi.workflow.service.WorkflowService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de workflows (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class WorkflowServiceImpl extends AbstractCrudService<Workflow, WorkflowRequest, WorkflowResponse> implements WorkflowService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("workflows", "workflow", "WORKFLOWS")
            .entite("entiteId")
            .search("code", "libelle", "moduleConcerne", "typeObjet")
            .field("entiteId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("moduleConcerne", FieldType.STRING)
            .field("typeObjet", FieldType.STRING)
            .field("estAutomatique", FieldType.BOOLEAN)
            .field("estActif", FieldType.BOOLEAN)
            .field("creePar", FieldType.LONG)
            .field("numeroVersion", FieldType.INTEGER)
            .build();

    public WorkflowServiceImpl(WorkflowRepository repository, WorkflowMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
