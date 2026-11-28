// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.service.impl;

import bi.cefore.rusi.previsions.dto.request.RubriqueResultatRequest;
import bi.cefore.rusi.previsions.dto.response.RubriqueResultatResponse;
import bi.cefore.rusi.previsions.entity.RubriqueResultat;
import bi.cefore.rusi.previsions.mapper.RubriqueResultatMapper;
import bi.cefore.rusi.previsions.repository.RubriqueResultatRepository;
import bi.cefore.rusi.previsions.service.RubriqueResultatService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de rubriques résultat (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class RubriqueResultatServiceImpl extends AbstractCrudService<RubriqueResultat, RubriqueResultatRequest, RubriqueResultatResponse> implements RubriqueResultatService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("rubriques_resultat", "previsions", "RUBRIQUES_RESULTAT")
            .entite("entiteId")
            .search("code", "libelle", "typeRubrique")
            .field("entiteId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("typeRubrique", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("rubriqueParentId", FieldType.LONG)
            .field("ordreAffichage", FieldType.INTEGER)
            .field("estCalculable", FieldType.BOOLEAN)
            .field("estActive", FieldType.BOOLEAN)
            .build();

    public RubriqueResultatServiceImpl(RubriqueResultatRepository repository, RubriqueResultatMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
