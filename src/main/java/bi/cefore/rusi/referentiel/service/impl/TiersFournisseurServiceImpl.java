// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.service.impl;

import bi.cefore.rusi.referentiel.dto.request.TiersFournisseurRequest;
import bi.cefore.rusi.referentiel.dto.response.TiersFournisseurResponse;
import bi.cefore.rusi.referentiel.entity.TiersFournisseur;
import bi.cefore.rusi.referentiel.mapper.TiersFournisseurMapper;
import bi.cefore.rusi.referentiel.repository.TiersFournisseurRepository;
import bi.cefore.rusi.referentiel.service.TiersFournisseurService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de tiers fournisseurs (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class TiersFournisseurServiceImpl extends AbstractCrudService<TiersFournisseur, TiersFournisseurRequest, TiersFournisseurResponse> implements TiersFournisseurService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("tiers_fournisseurs", "referentiel", "TIERS_FOURNISSEURS")
            .search("numeroAgrement", "domaineActivite", "statutFournisseur")
            .field("tiersId", FieldType.LONG)
            .field("numeroAgrement", FieldType.STRING)
            .field("domaineActivite", FieldType.STRING)
            .field("delaiPaiementJours", FieldType.INTEGER)
            .field("plafondCredit", FieldType.DECIMAL)
            .field("statutFournisseur", FieldType.STRING)
            .build();

    public TiersFournisseurServiceImpl(TiersFournisseurRepository repository, TiersFournisseurMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
