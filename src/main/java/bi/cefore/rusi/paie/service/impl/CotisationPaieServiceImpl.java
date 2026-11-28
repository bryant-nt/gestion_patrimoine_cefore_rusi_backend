// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.service.impl;

import bi.cefore.rusi.paie.dto.request.CotisationPaieRequest;
import bi.cefore.rusi.paie.dto.response.CotisationPaieResponse;
import bi.cefore.rusi.paie.entity.CotisationPaie;
import bi.cefore.rusi.paie.mapper.CotisationPaieMapper;
import bi.cefore.rusi.paie.repository.CotisationPaieRepository;
import bi.cefore.rusi.paie.service.CotisationPaieService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de cotisations paie (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class CotisationPaieServiceImpl extends AbstractCrudService<CotisationPaie, CotisationPaieRequest, CotisationPaieResponse> implements CotisationPaieService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("cotisations_paie", "paie", "COTISATIONS_PAIE")
            .entite("entiteId")
            .field("entiteId", FieldType.LONG)
            .field("bulletinPaieId", FieldType.LONG)
            .field("tauxCotisationId", FieldType.LONG)
            .field("organismeId", FieldType.LONG)
            .field("baseCotisation", FieldType.DECIMAL)
            .field("tauxSalarial", FieldType.DECIMAL)
            .field("montantSalarial", FieldType.DECIMAL)
            .field("tauxPatronal", FieldType.DECIMAL)
            .field("montantPatronal", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .sensible()
            .build();

    public CotisationPaieServiceImpl(CotisationPaieRepository repository, CotisationPaieMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
