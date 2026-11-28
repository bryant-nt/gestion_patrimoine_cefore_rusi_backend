// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.service.impl;

import bi.cefore.rusi.previsions.dto.request.ProjetPrevisionCoutRequest;
import bi.cefore.rusi.previsions.dto.response.ProjetPrevisionCoutResponse;
import bi.cefore.rusi.previsions.entity.ProjetPrevisionCout;
import bi.cefore.rusi.previsions.mapper.ProjetPrevisionCoutMapper;
import bi.cefore.rusi.previsions.repository.ProjetPrevisionCoutRepository;
import bi.cefore.rusi.previsions.service.ProjetPrevisionCoutService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de projets prévisions coûts (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ProjetPrevisionCoutServiceImpl extends AbstractCrudService<ProjetPrevisionCout, ProjetPrevisionCoutRequest, ProjetPrevisionCoutResponse> implements ProjetPrevisionCoutService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("projets_previsions_couts", "previsions", "PROJETS_PREVISIONS_COUTS")
            .search("libelle")
            .field("projetPrevisionId", FieldType.LONG)
            .field("categorieCoutId", FieldType.LONG)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("quantite", FieldType.DECIMAL)
            .field("uniteMesureId", FieldType.LONG)
            .field("coutUnitaire", FieldType.DECIMAL)
            .field("montantTotal", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("datePrevue", FieldType.DATE)
            .field("observation", FieldType.STRING)
            .build();

    public ProjetPrevisionCoutServiceImpl(ProjetPrevisionCoutRepository repository, ProjetPrevisionCoutMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
