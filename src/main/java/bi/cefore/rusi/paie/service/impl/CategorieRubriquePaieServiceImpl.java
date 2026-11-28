// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.service.impl;

import bi.cefore.rusi.paie.dto.request.CategorieRubriquePaieRequest;
import bi.cefore.rusi.paie.dto.response.CategorieRubriquePaieResponse;
import bi.cefore.rusi.paie.entity.CategorieRubriquePaie;
import bi.cefore.rusi.paie.mapper.CategorieRubriquePaieMapper;
import bi.cefore.rusi.paie.repository.CategorieRubriquePaieRepository;
import bi.cefore.rusi.paie.service.CategorieRubriquePaieService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de catégories rubriques paie (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class CategorieRubriquePaieServiceImpl extends AbstractCrudService<CategorieRubriquePaie, CategorieRubriquePaieRequest, CategorieRubriquePaieResponse> implements CategorieRubriquePaieService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("categories_rubriques_paie", "paie", "CATEGORIES_RUBRIQUES_PAIE")
            .entite("entiteId")
            .search("code", "libelle", "nature")
            .field("entiteId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("nature", FieldType.STRING)
            .field("estActif", FieldType.BOOLEAN)
            .sensible()
            .build();

    public CategorieRubriquePaieServiceImpl(CategorieRubriquePaieRepository repository, CategorieRubriquePaieMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
