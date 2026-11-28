// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.service.impl;

import bi.cefore.rusi.previsions.dto.request.CategorieCoutRequest;
import bi.cefore.rusi.previsions.dto.response.CategorieCoutResponse;
import bi.cefore.rusi.previsions.entity.CategorieCout;
import bi.cefore.rusi.previsions.mapper.CategorieCoutMapper;
import bi.cefore.rusi.previsions.repository.CategorieCoutRepository;
import bi.cefore.rusi.previsions.service.CategorieCoutService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de catégories coûts (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class CategorieCoutServiceImpl extends AbstractCrudService<CategorieCout, CategorieCoutRequest, CategorieCoutResponse> implements CategorieCoutService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("categories_couts", "previsions", "CATEGORIES_COUTS")
            .entite("entiteId")
            .search("code", "libelle", "typeCout")
            .field("entiteId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("typeCout", FieldType.STRING)
            .field("categorieParentId", FieldType.LONG)
            .field("estActif", FieldType.BOOLEAN)
            .build();

    public CategorieCoutServiceImpl(CategorieCoutRepository repository, CategorieCoutMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
