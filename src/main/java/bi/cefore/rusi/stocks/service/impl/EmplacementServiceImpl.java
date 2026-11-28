// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.service.impl;

import bi.cefore.rusi.stocks.dto.request.EmplacementRequest;
import bi.cefore.rusi.stocks.dto.response.EmplacementResponse;
import bi.cefore.rusi.stocks.entity.Emplacement;
import bi.cefore.rusi.stocks.mapper.EmplacementMapper;
import bi.cefore.rusi.stocks.repository.EmplacementRepository;
import bi.cefore.rusi.stocks.service.EmplacementService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de emplacements (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class EmplacementServiceImpl extends AbstractCrudService<Emplacement, EmplacementRequest, EmplacementResponse> implements EmplacementService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("emplacements", "stocks", "EMPLACEMENTS")
            .search("code", "libelle", "typeEmplacement")
            .field("entrepotId", FieldType.LONG)
            .field("emplacementParentId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("typeEmplacement", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("capaciteMaximale", FieldType.DECIMAL)
            .field("uniteCapaciteId", FieldType.LONG)
            .field("estActif", FieldType.BOOLEAN)
            .build();

    public EmplacementServiceImpl(EmplacementRepository repository, EmplacementMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
