// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.service.impl;

import bi.cefore.rusi.referentiel.dto.request.TiersBeneficiaireRequest;
import bi.cefore.rusi.referentiel.dto.response.TiersBeneficiaireResponse;
import bi.cefore.rusi.referentiel.entity.TiersBeneficiaire;
import bi.cefore.rusi.referentiel.mapper.TiersBeneficiaireMapper;
import bi.cefore.rusi.referentiel.repository.TiersBeneficiaireRepository;
import bi.cefore.rusi.referentiel.service.TiersBeneficiaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de tiers bénéficiaires (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class TiersBeneficiaireServiceImpl extends AbstractCrudService<TiersBeneficiaire, TiersBeneficiaireRequest, TiersBeneficiaireResponse> implements TiersBeneficiaireService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("tiers_beneficiaires", "referentiel", "TIERS_BENEFICIAIRES")
            .search("categorieBeneficiaire", "numeroDossier", "statutBeneficiaire")
            .field("tiersId", FieldType.LONG)
            .field("categorieBeneficiaire", FieldType.STRING)
            .field("numeroDossier", FieldType.STRING)
            .field("dateInscription", FieldType.DATE)
            .field("statutBeneficiaire", FieldType.STRING)
            .build();

    public TiersBeneficiaireServiceImpl(TiersBeneficiaireRepository repository, TiersBeneficiaireMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
