// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.service.impl;

import bi.cefore.rusi.previsions.dto.request.BesoinFinancementRequest;
import bi.cefore.rusi.previsions.dto.response.BesoinFinancementResponse;
import bi.cefore.rusi.previsions.entity.BesoinFinancement;
import bi.cefore.rusi.previsions.mapper.BesoinFinancementMapper;
import bi.cefore.rusi.previsions.repository.BesoinFinancementRepository;
import bi.cefore.rusi.previsions.service.BesoinFinancementService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de besoins financement (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class BesoinFinancementServiceImpl extends AbstractCrudService<BesoinFinancement, BesoinFinancementRequest, BesoinFinancementResponse> implements BesoinFinancementService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("besoins_financement", "previsions", "BESOINS_FINANCEMENT")
            .entite("entiteId")
            .search("reference", "libelle", "typeBesoin", "priorite", "statut")
            .field("entiteId", FieldType.LONG)
            .field("projetPrevisionId", FieldType.LONG)
            .field("reference", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("typeBesoin", FieldType.STRING)
            .field("montantTotal", FieldType.DECIMAL)
            .field("montantFinance", FieldType.DECIMAL)
            .field("montantRestant", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("dateBesoin", FieldType.DATE)
            .field("priorite", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public BesoinFinancementServiceImpl(BesoinFinancementRepository repository, BesoinFinancementMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
