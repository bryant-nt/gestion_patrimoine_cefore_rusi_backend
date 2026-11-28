// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.workflow.service.impl;

import bi.cefore.rusi.workflow.dto.request.WorkflowActionRequest;
import bi.cefore.rusi.workflow.dto.response.WorkflowActionResponse;
import bi.cefore.rusi.workflow.entity.WorkflowAction;
import bi.cefore.rusi.workflow.mapper.WorkflowActionMapper;
import bi.cefore.rusi.workflow.repository.WorkflowActionRepository;
import bi.cefore.rusi.workflow.service.WorkflowActionService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de workflow actions (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class WorkflowActionServiceImpl extends AbstractCrudService<WorkflowAction, WorkflowActionRequest, WorkflowActionResponse> implements WorkflowActionService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("workflow_actions", "workflow", "WORKFLOW_ACTIONS")
            .search("typeAction", "decision", "adresseIp")
            .field("workflowInstanceId", FieldType.LONG)
            .field("workflowEtapeId", FieldType.LONG)
            .field("utilisateurId", FieldType.LONG)
            .field("typeAction", FieldType.STRING)
            .field("decision", FieldType.STRING)
            .field("commentaire", FieldType.STRING)
            .field("dateAction", FieldType.DATETIME)
            .field("dateDebutTraitement", FieldType.DATETIME)
            .field("dateFinTraitement", FieldType.DATETIME)
            .field("adresseIp", FieldType.STRING)
            .build();

    public WorkflowActionServiceImpl(WorkflowActionRepository repository, WorkflowActionMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
