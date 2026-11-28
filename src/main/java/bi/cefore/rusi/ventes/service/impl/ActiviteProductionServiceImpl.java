// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.service.impl;

import bi.cefore.rusi.ventes.dto.request.ActiviteProductionRequest;
import bi.cefore.rusi.ventes.dto.response.ActiviteProductionResponse;
import bi.cefore.rusi.ventes.entity.ActiviteProduction;
import bi.cefore.rusi.ventes.mapper.ActiviteProductionMapper;
import bi.cefore.rusi.ventes.repository.ActiviteProductionRepository;
import bi.cefore.rusi.ventes.service.ActiviteProductionService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de activités production (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ActiviteProductionServiceImpl extends AbstractCrudService<ActiviteProduction, ActiviteProductionRequest, ActiviteProductionResponse> implements ActiviteProductionService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("activites_production", "ventes", "ACTIVITES_PRODUCTION")
            .entite("entiteId")
            .search("code", "libelle", "categorie")
            .field("entiteId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("categorie", FieldType.STRING)
            .field("uniteMesureId", FieldType.LONG)
            .field("coutStandard", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("responsableId", FieldType.LONG)
            .field("estActive", FieldType.BOOLEAN)
            .build();

    public ActiviteProductionServiceImpl(ActiviteProductionRepository repository, ActiviteProductionMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
