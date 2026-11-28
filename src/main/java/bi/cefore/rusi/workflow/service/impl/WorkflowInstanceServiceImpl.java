// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.workflow.service.impl;

import bi.cefore.rusi.workflow.dto.request.WorkflowInstanceRequest;
import bi.cefore.rusi.workflow.dto.response.WorkflowInstanceResponse;
import bi.cefore.rusi.workflow.entity.WorkflowInstance;
import bi.cefore.rusi.workflow.mapper.WorkflowInstanceMapper;
import bi.cefore.rusi.workflow.repository.WorkflowInstanceRepository;
import bi.cefore.rusi.workflow.service.WorkflowInstanceService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de workflow instances (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class WorkflowInstanceServiceImpl extends AbstractCrudService<WorkflowInstance, WorkflowInstanceRequest, WorkflowInstanceResponse> implements WorkflowInstanceService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("workflow_instances", "workflow", "WORKFLOW_INSTANCES")
            .entite("entiteId")
            .search("moduleSource", "tableSource", "referenceInstance", "statut")
            .field("entiteId", FieldType.LONG)
            .field("workflowId", FieldType.LONG)
            .field("documentId", FieldType.LONG)
            .field("moduleSource", FieldType.STRING)
            .field("tableSource", FieldType.STRING)
            .field("enregistrementId", FieldType.LONG)
            .field("referenceInstance", FieldType.STRING)
            .field("etapeCouranteId", FieldType.LONG)
            .field("dateDemarrage", FieldType.DATETIME)
            .field("dateFin", FieldType.DATETIME)
            .field("demarrePar", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .field("commentaire", FieldType.STRING)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public WorkflowInstanceServiceImpl(WorkflowInstanceRepository repository, WorkflowInstanceMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
