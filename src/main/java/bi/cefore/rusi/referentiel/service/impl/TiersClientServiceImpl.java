// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.service.impl;

import bi.cefore.rusi.referentiel.dto.request.TiersClientRequest;
import bi.cefore.rusi.referentiel.dto.response.TiersClientResponse;
import bi.cefore.rusi.referentiel.entity.TiersClient;
import bi.cefore.rusi.referentiel.mapper.TiersClientMapper;
import bi.cefore.rusi.referentiel.repository.TiersClientRepository;
import bi.cefore.rusi.referentiel.service.TiersClientService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de tiers clients (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class TiersClientServiceImpl extends AbstractCrudService<TiersClient, TiersClientRequest, TiersClientResponse> implements TiersClientService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("tiers_clients", "referentiel", "TIERS_CLIENTS")
            .search("codeClient", "conditionsPaiement", "statutClient")
            .field("tiersId", FieldType.LONG)
            .field("codeClient", FieldType.STRING)
            .field("limiteCredit", FieldType.DECIMAL)
            .field("conditionsPaiement", FieldType.STRING)
            .field("soldeInitial", FieldType.DECIMAL)
            .field("statutClient", FieldType.STRING)
            .build();

    public TiersClientServiceImpl(TiersClientRepository repository, TiersClientMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
