// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.service.impl;

import bi.cefore.rusi.budget.dto.request.RealisationPhysiqueRequest;
import bi.cefore.rusi.budget.dto.response.RealisationPhysiqueResponse;
import bi.cefore.rusi.budget.entity.RealisationPhysique;
import bi.cefore.rusi.budget.mapper.RealisationPhysiqueMapper;
import bi.cefore.rusi.budget.repository.RealisationPhysiqueRepository;
import bi.cefore.rusi.budget.service.RealisationPhysiqueService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de réalisations physiques (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class RealisationPhysiqueServiceImpl extends AbstractCrudService<RealisationPhysique, RealisationPhysiqueRequest, RealisationPhysiqueResponse> implements RealisationPhysiqueService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("realisations_physiques", "budget", "REALISATIONS_PHYSIQUES")
            .entite("entiteId")
            .search("statut")
            .field("entiteId", FieldType.LONG)
            .field("activitePtbaId", FieldType.LONG)
            .field("exerciceBudgetaireId", FieldType.LONG)
            .field("dateRealisation", FieldType.DATE)
            .field("valeurPrevue", FieldType.DECIMAL)
            .field("valeurRealisee", FieldType.DECIMAL)
            .field("uniteMesureId", FieldType.LONG)
            .field("tauxRealisation", FieldType.DECIMAL)
            .field("observations", FieldType.STRING)
            .field("justificatifDocumentId", FieldType.LONG)
            .field("declarePar", FieldType.LONG)
            .field("validePar", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public RealisationPhysiqueServiceImpl(RealisationPhysiqueRepository repository, RealisationPhysiqueMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
