// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.service.impl;

import bi.cefore.rusi.previsions.dto.request.RubriqueBilanRequest;
import bi.cefore.rusi.previsions.dto.response.RubriqueBilanResponse;
import bi.cefore.rusi.previsions.entity.RubriqueBilan;
import bi.cefore.rusi.previsions.mapper.RubriqueBilanMapper;
import bi.cefore.rusi.previsions.repository.RubriqueBilanRepository;
import bi.cefore.rusi.previsions.service.RubriqueBilanService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de rubriques bilan (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class RubriqueBilanServiceImpl extends AbstractCrudService<RubriqueBilan, RubriqueBilanRequest, RubriqueBilanResponse> implements RubriqueBilanService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("rubriques_bilan", "previsions", "RUBRIQUES_BILAN")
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

    public RubriqueBilanServiceImpl(RubriqueBilanRepository repository, RubriqueBilanMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
