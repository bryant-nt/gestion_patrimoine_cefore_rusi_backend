// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.service.impl;

import bi.cefore.rusi.previsions.dto.request.SourceFinancementRequest;
import bi.cefore.rusi.previsions.dto.response.SourceFinancementResponse;
import bi.cefore.rusi.previsions.entity.SourceFinancement;
import bi.cefore.rusi.previsions.mapper.SourceFinancementMapper;
import bi.cefore.rusi.previsions.repository.SourceFinancementRepository;
import bi.cefore.rusi.previsions.service.SourceFinancementService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de sources financement (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class SourceFinancementServiceImpl extends AbstractCrudService<SourceFinancement, SourceFinancementRequest, SourceFinancementResponse> implements SourceFinancementService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("sources_financement", "previsions", "SOURCES_FINANCEMENT")
            .entite("entiteId")
            .search("code", "libelle", "typeSource")
            .field("entiteId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("typeSource", FieldType.STRING)
            .field("tiersId", FieldType.LONG)
            .field("description", FieldType.STRING)
            .field("deviseId", FieldType.LONG)
            .field("estRemboursable", FieldType.BOOLEAN)
            .field("conditionsFinancement", FieldType.STRING)
            .field("estActive", FieldType.BOOLEAN)
            .build();

    public SourceFinancementServiceImpl(SourceFinancementRepository repository, SourceFinancementMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
