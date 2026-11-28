// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.workflow.service.impl;

import bi.cefore.rusi.workflow.dto.request.WorkflowEtapeRequest;
import bi.cefore.rusi.workflow.dto.response.WorkflowEtapeResponse;
import bi.cefore.rusi.workflow.entity.WorkflowEtape;
import bi.cefore.rusi.workflow.mapper.WorkflowEtapeMapper;
import bi.cefore.rusi.workflow.repository.WorkflowEtapeRepository;
import bi.cefore.rusi.workflow.service.WorkflowEtapeService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de workflow étapes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class WorkflowEtapeServiceImpl extends AbstractCrudService<WorkflowEtape, WorkflowEtapeRequest, WorkflowEtapeResponse> implements WorkflowEtapeService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("workflow_etapes", "workflow", "WORKFLOW_ETAPES")
            .search("code", "libelle", "typeEtape", "modeTraitement")
            .field("workflowId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("ordre", FieldType.INTEGER)
            .field("typeEtape", FieldType.STRING)
            .field("modeTraitement", FieldType.STRING)
            .field("delaiHeures", FieldType.INTEGER)
            .field("estObligatoire", FieldType.BOOLEAN)
            .field("autoriseRejet", FieldType.BOOLEAN)
            .field("autoriseRetour", FieldType.BOOLEAN)
            .field("estActive", FieldType.BOOLEAN)
            .build();

    public WorkflowEtapeServiceImpl(WorkflowEtapeRepository repository, WorkflowEtapeMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
