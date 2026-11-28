// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.service.impl;

import bi.cefore.rusi.tresorerie.dto.request.RapprochementBancaireLigneRequest;
import bi.cefore.rusi.tresorerie.dto.response.RapprochementBancaireLigneResponse;
import bi.cefore.rusi.tresorerie.entity.RapprochementBancaireLigne;
import bi.cefore.rusi.tresorerie.mapper.RapprochementBancaireLigneMapper;
import bi.cefore.rusi.tresorerie.repository.RapprochementBancaireLigneRepository;
import bi.cefore.rusi.tresorerie.service.RapprochementBancaireLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de rapprochements bancaires lignes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class RapprochementBancaireLigneServiceImpl extends AbstractCrudService<RapprochementBancaireLigne, RapprochementBancaireLigneRequest, RapprochementBancaireLigneResponse> implements RapprochementBancaireLigneService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("rapprochements_bancaires_lignes", "tresorerie", "RAPPROCHEMENTS_BANCAIRES_LIGNES")
            .search("typeCorrespondance", "statut")
            .field("rapprochementBancaireId", FieldType.LONG)
            .field("operationBancaireId", FieldType.LONG)
            .field("releveBancaireLigneId", FieldType.LONG)
            .field("montantRapproche", FieldType.DECIMAL)
            .field("typeCorrespondance", FieldType.STRING)
            .field("ecart", FieldType.DECIMAL)
            .field("motifEcart", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public RapprochementBancaireLigneServiceImpl(RapprochementBancaireLigneRepository repository, RapprochementBancaireLigneMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
