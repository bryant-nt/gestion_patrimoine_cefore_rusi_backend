// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.service.impl;

import bi.cefore.rusi.paie.dto.request.RubriqueTypeContratRequest;
import bi.cefore.rusi.paie.dto.response.RubriqueTypeContratResponse;
import bi.cefore.rusi.paie.entity.RubriqueTypeContrat;
import bi.cefore.rusi.paie.mapper.RubriqueTypeContratMapper;
import bi.cefore.rusi.paie.repository.RubriqueTypeContratRepository;
import bi.cefore.rusi.paie.service.RubriqueTypeContratService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de rubriques types contrats (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class RubriqueTypeContratServiceImpl extends AbstractCrudService<RubriqueTypeContrat, RubriqueTypeContratRequest, RubriqueTypeContratResponse> implements RubriqueTypeContratService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("rubriques_types_contrats", "paie", "RUBRIQUES_TYPES_CONTRATS")
            .field("rubriqueId", FieldType.LONG)
            .field("typeContratId", FieldType.LONG)
            .field("montantDefaut", FieldType.DECIMAL)
            .field("tauxDefaut", FieldType.DECIMAL)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("estObligatoire", FieldType.BOOLEAN)
            .sensible()
            .build();

    public RubriqueTypeContratServiceImpl(RubriqueTypeContratRepository repository, RubriqueTypeContratMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
