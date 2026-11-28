// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.service.impl;

import bi.cefore.rusi.referentiel.dto.request.TiersContactRequest;
import bi.cefore.rusi.referentiel.dto.response.TiersContactResponse;
import bi.cefore.rusi.referentiel.entity.TiersContact;
import bi.cefore.rusi.referentiel.mapper.TiersContactMapper;
import bi.cefore.rusi.referentiel.repository.TiersContactRepository;
import bi.cefore.rusi.referentiel.service.TiersContactService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de tiers contacts (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class TiersContactServiceImpl extends AbstractCrudService<TiersContact, TiersContactRequest, TiersContactResponse> implements TiersContactService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("tiers_contacts", "referentiel", "TIERS_CONTACTS")
            .search("nom", "fonction", "telephone", "email")
            .field("tiersId", FieldType.LONG)
            .field("nom", FieldType.STRING)
            .field("fonction", FieldType.STRING)
            .field("telephone", FieldType.STRING)
            .field("email", FieldType.STRING)
            .field("estPrincipal", FieldType.BOOLEAN)
            .build();

    public TiersContactServiceImpl(TiersContactRepository repository, TiersContactMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
