// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.service.impl;

import bi.cefore.rusi.referentiel.dto.request.ParametreSystemeRequest;
import bi.cefore.rusi.referentiel.dto.response.ParametreSystemeResponse;
import bi.cefore.rusi.referentiel.entity.ParametreSysteme;
import bi.cefore.rusi.referentiel.mapper.ParametreSystemeMapper;
import bi.cefore.rusi.referentiel.repository.ParametreSystemeRepository;
import bi.cefore.rusi.referentiel.service.ParametreSystemeService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de paramètres système (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ParametreSystemeServiceImpl extends AbstractCrudService<ParametreSysteme, ParametreSystemeRequest, ParametreSystemeResponse> implements ParametreSystemeService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("parametres_systeme", "referentiel", "PARAMETRES_SYSTEME")
            .entite("entiteId")
            .search("code", "libelle", "typeValeur")
            .field("entiteId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("valeur", FieldType.STRING)
            .field("typeValeur", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("modifiable", FieldType.BOOLEAN)
            .build();

    public ParametreSystemeServiceImpl(ParametreSystemeRepository repository, ParametreSystemeMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
