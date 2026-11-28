// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.service.impl;

import bi.cefore.rusi.comptabilite.dto.request.OperationExtourneRequest;
import bi.cefore.rusi.comptabilite.dto.response.OperationExtourneResponse;
import bi.cefore.rusi.comptabilite.entity.OperationExtourne;
import bi.cefore.rusi.comptabilite.mapper.OperationExtourneMapper;
import bi.cefore.rusi.comptabilite.repository.OperationExtourneRepository;
import bi.cefore.rusi.comptabilite.service.OperationExtourneService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de opérations extourne (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class OperationExtourneServiceImpl extends AbstractCrudService<OperationExtourne, OperationExtourneRequest, OperationExtourneResponse> implements OperationExtourneService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("operations_extourne", "comptabilite", "OPERATIONS_EXTOURNE")
            .search("statut")
            .field("pieceOrigineId", FieldType.LONG)
            .field("pieceExtourneId", FieldType.LONG)
            .field("dateExtourne", FieldType.DATE)
            .field("motif", FieldType.STRING)
            .field("utilisateurId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .lectureSeule()
            .build();

    public OperationExtourneServiceImpl(OperationExtourneRepository repository, OperationExtourneMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
