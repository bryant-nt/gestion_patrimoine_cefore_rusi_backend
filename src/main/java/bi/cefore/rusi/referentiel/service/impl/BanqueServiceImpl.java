// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.service.impl;

import bi.cefore.rusi.referentiel.dto.request.BanqueRequest;
import bi.cefore.rusi.referentiel.dto.response.BanqueResponse;
import bi.cefore.rusi.referentiel.entity.Banque;
import bi.cefore.rusi.referentiel.mapper.BanqueMapper;
import bi.cefore.rusi.referentiel.repository.BanqueRepository;
import bi.cefore.rusi.referentiel.service.BanqueService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de banques (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class BanqueServiceImpl extends AbstractCrudService<Banque, BanqueRequest, BanqueResponse> implements BanqueService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("banques", "referentiel", "BANQUES")
            .search("code", "nom", "pays", "telephone", "email", "swiftBic", "statut")
            .field("code", FieldType.STRING)
            .field("nom", FieldType.STRING)
            .field("pays", FieldType.STRING)
            .field("adresse", FieldType.STRING)
            .field("telephone", FieldType.STRING)
            .field("email", FieldType.STRING)
            .field("swiftBic", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public BanqueServiceImpl(BanqueRepository repository, BanqueMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
