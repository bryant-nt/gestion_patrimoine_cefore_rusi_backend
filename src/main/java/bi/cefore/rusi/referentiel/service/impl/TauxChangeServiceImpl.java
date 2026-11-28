// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.service.impl;

import bi.cefore.rusi.referentiel.dto.request.TauxChangeRequest;
import bi.cefore.rusi.referentiel.dto.response.TauxChangeResponse;
import bi.cefore.rusi.referentiel.entity.TauxChange;
import bi.cefore.rusi.referentiel.mapper.TauxChangeMapper;
import bi.cefore.rusi.referentiel.repository.TauxChangeRepository;
import bi.cefore.rusi.referentiel.service.TauxChangeService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de taux change (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class TauxChangeServiceImpl extends AbstractCrudService<TauxChange, TauxChangeRequest, TauxChangeResponse> implements TauxChangeService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("taux_change", "referentiel", "TAUX_CHANGE")
            .search("sourceTaux")
            .field("deviseSourceId", FieldType.LONG)
            .field("deviseCibleId", FieldType.LONG)
            .field("taux", FieldType.DECIMAL)
            .field("dateApplication", FieldType.DATE)
            .field("sourceTaux", FieldType.STRING)
            .build();

    public TauxChangeServiceImpl(TauxChangeRepository repository, TauxChangeMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
