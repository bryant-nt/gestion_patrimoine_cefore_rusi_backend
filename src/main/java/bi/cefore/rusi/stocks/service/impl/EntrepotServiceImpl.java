// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.service.impl;

import bi.cefore.rusi.stocks.dto.request.EntrepotRequest;
import bi.cefore.rusi.stocks.dto.response.EntrepotResponse;
import bi.cefore.rusi.stocks.entity.Entrepot;
import bi.cefore.rusi.stocks.mapper.EntrepotMapper;
import bi.cefore.rusi.stocks.repository.EntrepotRepository;
import bi.cefore.rusi.stocks.service.EntrepotService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de entrepôts (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class EntrepotServiceImpl extends AbstractCrudService<Entrepot, EntrepotRequest, EntrepotResponse> implements EntrepotService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("entrepots", "stocks", "ENTREPOTS")
            .entite("entiteId")
            .search("code", "libelle", "typeEntrepot", "adresse", "telephone")
            .field("entiteId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("typeEntrepot", FieldType.STRING)
            .field("adresse", FieldType.STRING)
            .field("responsableId", FieldType.LONG)
            .field("telephone", FieldType.STRING)
            .field("capaciteMaximale", FieldType.DECIMAL)
            .field("uniteCapaciteId", FieldType.LONG)
            .field("estActif", FieldType.BOOLEAN)
            .build();

    public EntrepotServiceImpl(EntrepotRepository repository, EntrepotMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
