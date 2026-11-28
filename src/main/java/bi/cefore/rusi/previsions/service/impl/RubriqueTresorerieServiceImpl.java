// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.service.impl;

import bi.cefore.rusi.previsions.dto.request.RubriqueTresorerieRequest;
import bi.cefore.rusi.previsions.dto.response.RubriqueTresorerieResponse;
import bi.cefore.rusi.previsions.entity.RubriqueTresorerie;
import bi.cefore.rusi.previsions.mapper.RubriqueTresorerieMapper;
import bi.cefore.rusi.previsions.repository.RubriqueTresorerieRepository;
import bi.cefore.rusi.previsions.service.RubriqueTresorerieService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de rubriques trésorerie (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class RubriqueTresorerieServiceImpl extends AbstractCrudService<RubriqueTresorerie, RubriqueTresorerieRequest, RubriqueTresorerieResponse> implements RubriqueTresorerieService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("rubriques_tresorerie", "previsions", "RUBRIQUES_TRESORERIE")
            .entite("entiteId")
            .search("code", "libelle", "typeRubrique")
            .field("entiteId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("typeRubrique", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("rubriqueParentId", FieldType.LONG)
            .field("ordreAffichage", FieldType.INTEGER)
            .field("estActive", FieldType.BOOLEAN)
            .build();

    public RubriqueTresorerieServiceImpl(RubriqueTresorerieRepository repository, RubriqueTresorerieMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
