// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.service.impl;

import bi.cefore.rusi.referentiel.dto.request.TiersBailleurRequest;
import bi.cefore.rusi.referentiel.dto.response.TiersBailleurResponse;
import bi.cefore.rusi.referentiel.entity.TiersBailleur;
import bi.cefore.rusi.referentiel.mapper.TiersBailleurMapper;
import bi.cefore.rusi.referentiel.repository.TiersBailleurRepository;
import bi.cefore.rusi.referentiel.service.TiersBailleurService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de tiers bailleurs (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class TiersBailleurServiceImpl extends AbstractCrudService<TiersBailleur, TiersBailleurRequest, TiersBailleurResponse> implements TiersBailleurService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("tiers_bailleurs", "referentiel", "TIERS_BAILLEURS")
            .search("codeBailleur", "typeBailleur", "paysOrigine", "personneContact")
            .field("tiersId", FieldType.LONG)
            .field("codeBailleur", FieldType.STRING)
            .field("typeBailleur", FieldType.STRING)
            .field("paysOrigine", FieldType.STRING)
            .field("personneContact", FieldType.STRING)
            .field("conditionsFinancement", FieldType.STRING)
            .build();

    public TiersBailleurServiceImpl(TiersBailleurRepository repository, TiersBailleurMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
