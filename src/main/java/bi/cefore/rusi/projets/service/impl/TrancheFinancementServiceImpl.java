// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.projets.service.impl;

import bi.cefore.rusi.projets.dto.request.TrancheFinancementRequest;
import bi.cefore.rusi.projets.dto.response.TrancheFinancementResponse;
import bi.cefore.rusi.projets.entity.TrancheFinancement;
import bi.cefore.rusi.projets.mapper.TrancheFinancementMapper;
import bi.cefore.rusi.projets.repository.TrancheFinancementRepository;
import bi.cefore.rusi.projets.service.TrancheFinancementService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de tranches financement (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class TrancheFinancementServiceImpl extends AbstractCrudService<TrancheFinancement, TrancheFinancementRequest, TrancheFinancementResponse> implements TrancheFinancementService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("tranches_financement", "projets", "TRANCHES_FINANCEMENT")
            .entite("entiteId")
            .search("referenceTranche", "libelle", "statut")
            .field("entiteId", FieldType.LONG)
            .field("conventionFinancementId", FieldType.LONG)
            .field("numeroTranche", FieldType.INTEGER)
            .field("referenceTranche", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("montantPrevu", FieldType.DECIMAL)
            .field("montantRecu", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("datePrevue", FieldType.DATE)
            .field("dateReception", FieldType.DATE)
            .field("compteBancaireId", FieldType.LONG)
            .field("operationBancaireId", FieldType.LONG)
            .field("pieceComptableId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .field("observation", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public TrancheFinancementServiceImpl(TrancheFinancementRepository repository, TrancheFinancementMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
