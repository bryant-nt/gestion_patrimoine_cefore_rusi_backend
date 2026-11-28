// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.service.impl;

import bi.cefore.rusi.comptabilite.dto.request.PlanComptableRequest;
import bi.cefore.rusi.comptabilite.dto.response.PlanComptableResponse;
import bi.cefore.rusi.comptabilite.entity.PlanComptable;
import bi.cefore.rusi.comptabilite.mapper.PlanComptableMapper;
import bi.cefore.rusi.comptabilite.repository.PlanComptableRepository;
import bi.cefore.rusi.comptabilite.service.PlanComptableService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de plans comptables (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class PlanComptableServiceImpl extends AbstractCrudService<PlanComptable, PlanComptableRequest, PlanComptableResponse> implements PlanComptableService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("plans_comptables", "comptabilite", "PLANS_COMPTABLES")
            .search("code", "libelle", "pays", "numeroVersion")
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("pays", FieldType.STRING)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("estActif", FieldType.BOOLEAN)
            .field("numeroVersion", FieldType.STRING)
            .build();

    public PlanComptableServiceImpl(PlanComptableRepository repository, PlanComptableMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
