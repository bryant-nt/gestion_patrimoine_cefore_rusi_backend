// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.service.impl;

import bi.cefore.rusi.paie.dto.request.BaremePaieLigneRequest;
import bi.cefore.rusi.paie.dto.response.BaremePaieLigneResponse;
import bi.cefore.rusi.paie.entity.BaremePaieLigne;
import bi.cefore.rusi.paie.mapper.BaremePaieLigneMapper;
import bi.cefore.rusi.paie.repository.BaremePaieLigneRepository;
import bi.cefore.rusi.paie.service.BaremePaieLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de barèmes paie lignes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class BaremePaieLigneServiceImpl extends AbstractCrudService<BaremePaieLigne, BaremePaieLigneRequest, BaremePaieLigneResponse> implements BaremePaieLigneService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("baremes_paie_lignes", "paie", "BAREMES_PAIE_LIGNES")
            .field("baremeId", FieldType.LONG)
            .field("numeroTranche", FieldType.INTEGER)
            .field("borneInferieure", FieldType.DECIMAL)
            .field("borneSuperieure", FieldType.DECIMAL)
            .field("taux", FieldType.DECIMAL)
            .field("montantFixe", FieldType.DECIMAL)
            .field("montantDeduction", FieldType.DECIMAL)
            .field("formule", FieldType.STRING)
            .sensible()
            .build();

    public BaremePaieLigneServiceImpl(BaremePaieLigneRepository repository, BaremePaieLigneMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
