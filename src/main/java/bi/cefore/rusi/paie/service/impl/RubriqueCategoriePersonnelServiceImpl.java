// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.service.impl;

import bi.cefore.rusi.paie.dto.request.RubriqueCategoriePersonnelRequest;
import bi.cefore.rusi.paie.dto.response.RubriqueCategoriePersonnelResponse;
import bi.cefore.rusi.paie.entity.RubriqueCategoriePersonnel;
import bi.cefore.rusi.paie.mapper.RubriqueCategoriePersonnelMapper;
import bi.cefore.rusi.paie.repository.RubriqueCategoriePersonnelRepository;
import bi.cefore.rusi.paie.service.RubriqueCategoriePersonnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de rubriques catégories personnel (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class RubriqueCategoriePersonnelServiceImpl extends AbstractCrudService<RubriqueCategoriePersonnel, RubriqueCategoriePersonnelRequest, RubriqueCategoriePersonnelResponse> implements RubriqueCategoriePersonnelService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("rubriques_categories_personnel", "paie", "RUBRIQUES_CATEGORIES_PERSONNEL")
            .field("rubriqueId", FieldType.LONG)
            .field("categoriePersonnelId", FieldType.LONG)
            .field("montantDefaut", FieldType.DECIMAL)
            .field("tauxDefaut", FieldType.DECIMAL)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("estObligatoire", FieldType.BOOLEAN)
            .sensible()
            .build();

    public RubriqueCategoriePersonnelServiceImpl(RubriqueCategoriePersonnelRepository repository, RubriqueCategoriePersonnelMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
