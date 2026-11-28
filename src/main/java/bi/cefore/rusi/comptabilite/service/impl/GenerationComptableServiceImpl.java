// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.service.impl;

import bi.cefore.rusi.comptabilite.dto.request.GenerationComptableRequest;
import bi.cefore.rusi.comptabilite.dto.response.GenerationComptableResponse;
import bi.cefore.rusi.comptabilite.entity.GenerationComptable;
import bi.cefore.rusi.comptabilite.mapper.GenerationComptableMapper;
import bi.cefore.rusi.comptabilite.repository.GenerationComptableRepository;
import bi.cefore.rusi.comptabilite.service.GenerationComptableService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de générations comptables (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class GenerationComptableServiceImpl extends AbstractCrudService<GenerationComptable, GenerationComptableRequest, GenerationComptableResponse> implements GenerationComptableService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("generations_comptables", "comptabilite", "GENERATIONS_COMPTABLES")
            .entite("entiteId")
            .search("sourceModule", "sourceTable", "statut")
            .field("entiteId", FieldType.LONG)
            .field("regleComptabilisationId", FieldType.LONG)
            .field("sourceModule", FieldType.STRING)
            .field("sourceTable", FieldType.STRING)
            .field("sourceId", FieldType.LONG)
            .field("pieceComptableId", FieldType.LONG)
            .field("dateGeneration", FieldType.DATETIME)
            .field("statut", FieldType.STRING)
            .field("message", FieldType.STRING)
            .field("generePar", FieldType.LONG)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .lectureSeule()
            .build();

    public GenerationComptableServiceImpl(GenerationComptableRepository repository, GenerationComptableMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
