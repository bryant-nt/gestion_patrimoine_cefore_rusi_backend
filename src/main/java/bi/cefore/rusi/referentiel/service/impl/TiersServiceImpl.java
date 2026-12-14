// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.service.impl;

import bi.cefore.rusi.referentiel.dto.request.TiersRequest;
import bi.cefore.rusi.referentiel.dto.response.TiersResponse;
import bi.cefore.rusi.referentiel.entity.Tiers;
import bi.cefore.rusi.referentiel.mapper.TiersMapper;
import bi.cefore.rusi.referentiel.repository.TiersRepository;
import bi.cefore.rusi.referentiel.service.TiersService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de tiers (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class TiersServiceImpl extends AbstractCrudService<Tiers, TiersRequest, TiersResponse> implements TiersService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("tiers", "referentiel", "TIERS")
            .search("comptesAuxiliaires", "code", "typeTiers", "nature", "nom", "prenom", "denomination", "numeroIdentification", "pays")
            .field("comptesAuxiliaires", FieldType.STRING)
            .field("code", FieldType.STRING)
            .field("typeTiers", FieldType.STRING)
            .field("nature", FieldType.STRING)
            .field("nom", FieldType.STRING)
            .field("prenom", FieldType.STRING)
            .field("denomination", FieldType.STRING)
            .field("numeroIdentification", FieldType.STRING)
            .field("adresse", FieldType.STRING)
            .field("pays", FieldType.STRING)
            .field("telephone", FieldType.STRING)
            .field("email", FieldType.STRING)
            .field("siteWeb", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public TiersServiceImpl(TiersRepository repository, TiersMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
