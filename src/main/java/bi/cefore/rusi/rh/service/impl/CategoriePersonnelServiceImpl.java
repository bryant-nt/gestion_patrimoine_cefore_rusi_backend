// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.service.impl;

import bi.cefore.rusi.rh.dto.request.CategoriePersonnelRequest;
import bi.cefore.rusi.rh.dto.response.CategoriePersonnelResponse;
import bi.cefore.rusi.rh.entity.CategoriePersonnel;
import bi.cefore.rusi.rh.mapper.CategoriePersonnelMapper;
import bi.cefore.rusi.rh.repository.CategoriePersonnelRepository;
import bi.cefore.rusi.rh.service.CategoriePersonnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de catégories personnel (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class CategoriePersonnelServiceImpl extends AbstractCrudService<CategoriePersonnel, CategoriePersonnelRequest, CategoriePersonnelResponse> implements CategoriePersonnelService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("categories_personnel", "rh", "CATEGORIES_PERSONNEL")
            .entite("entiteId")
            .search("code", "libelle")
            .field("entiteId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("estActif", FieldType.BOOLEAN)
            .sensible()
            .build();

    public CategoriePersonnelServiceImpl(CategoriePersonnelRepository repository, CategoriePersonnelMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
