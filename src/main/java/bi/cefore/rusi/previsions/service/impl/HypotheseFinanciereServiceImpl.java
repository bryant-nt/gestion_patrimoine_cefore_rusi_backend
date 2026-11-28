// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.service.impl;

import bi.cefore.rusi.previsions.dto.request.HypotheseFinanciereRequest;
import bi.cefore.rusi.previsions.dto.response.HypotheseFinanciereResponse;
import bi.cefore.rusi.previsions.entity.HypotheseFinanciere;
import bi.cefore.rusi.previsions.mapper.HypotheseFinanciereMapper;
import bi.cefore.rusi.previsions.repository.HypotheseFinanciereRepository;
import bi.cefore.rusi.previsions.service.HypotheseFinanciereService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de hypothèses financières (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class HypotheseFinanciereServiceImpl extends AbstractCrudService<HypotheseFinanciere, HypotheseFinanciereRequest, HypotheseFinanciereResponse> implements HypotheseFinanciereService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("hypotheses_financieres", "previsions", "HYPOTHESES_FINANCIERES")
            .entite("entiteId")
            .search("code", "libelle", "typeHypothese", "unite", "sourceInformation")
            .field("entiteId", FieldType.LONG)
            .field("projetPrevisionId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("typeHypothese", FieldType.STRING)
            .field("valeur", FieldType.DECIMAL)
            .field("unite", FieldType.STRING)
            .field("deviseId", FieldType.LONG)
            .field("dateDebutApplication", FieldType.DATE)
            .field("dateFinApplication", FieldType.DATE)
            .field("sourceInformation", FieldType.STRING)
            .field("estValidee", FieldType.BOOLEAN)
            .field("valideePar", FieldType.LONG)
            .field("numeroVersion", FieldType.INTEGER)
            .build();

    public HypotheseFinanciereServiceImpl(HypotheseFinanciereRepository repository, HypotheseFinanciereMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
