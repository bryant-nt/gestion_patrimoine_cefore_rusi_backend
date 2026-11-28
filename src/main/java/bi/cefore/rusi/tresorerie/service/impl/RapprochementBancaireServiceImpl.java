// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.service.impl;

import bi.cefore.rusi.tresorerie.dto.request.RapprochementBancaireRequest;
import bi.cefore.rusi.tresorerie.dto.response.RapprochementBancaireResponse;
import bi.cefore.rusi.tresorerie.entity.RapprochementBancaire;
import bi.cefore.rusi.tresorerie.mapper.RapprochementBancaireMapper;
import bi.cefore.rusi.tresorerie.repository.RapprochementBancaireRepository;
import bi.cefore.rusi.tresorerie.service.RapprochementBancaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de rapprochements bancaires (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class RapprochementBancaireServiceImpl extends AbstractCrudService<RapprochementBancaire, RapprochementBancaireRequest, RapprochementBancaireResponse> implements RapprochementBancaireService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("rapprochements_bancaires", "tresorerie", "RAPPROCHEMENTS_BANCAIRES")
            .entite("entiteId")
            .search("numeroRapprochement", "typeRapprochement", "statut")
            .field("entiteId", FieldType.LONG)
            .field("compteBancaireId", FieldType.LONG)
            .field("releveBancaireId", FieldType.LONG)
            .field("numeroRapprochement", FieldType.STRING)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("dateRapprochement", FieldType.DATETIME)
            .field("soldeComptable", FieldType.DECIMAL)
            .field("soldeBancaire", FieldType.DECIMAL)
            .field("ecart", FieldType.DECIMAL)
            .field("typeRapprochement", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("rapprochePar", FieldType.LONG)
            .field("validePar", FieldType.LONG)
            .field("observations", FieldType.STRING)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public RapprochementBancaireServiceImpl(RapprochementBancaireRepository repository, RapprochementBancaireMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
