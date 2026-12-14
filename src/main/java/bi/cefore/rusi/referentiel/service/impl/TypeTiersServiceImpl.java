package bi.cefore.rusi.referentiel.service.impl;

import bi.cefore.rusi.referentiel.dto.request.TypeTiersRequest;
import bi.cefore.rusi.referentiel.dto.response.TypeTiersResponse;
import bi.cefore.rusi.referentiel.entity.TypeTiers;
import bi.cefore.rusi.referentiel.mapper.TypeTiersMapper;
import bi.cefore.rusi.referentiel.repository.TypeTiersRepository;
import bi.cefore.rusi.referentiel.service.TypeTiersService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de types de tiers (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class TypeTiersServiceImpl extends AbstractCrudService<TypeTiers, TypeTiersRequest, TypeTiersResponse> implements TypeTiersService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("types_tiers", "referentiel", "TYPES_TIERS")
            .search("code", "libelle", "statut")
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public TypeTiersServiceImpl(TypeTiersRepository repository, TypeTiersMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}

