// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.service.impl;

import bi.cefore.rusi.previsions.dto.request.EmpruntEcheanceRequest;
import bi.cefore.rusi.previsions.dto.response.EmpruntEcheanceResponse;
import bi.cefore.rusi.previsions.entity.EmpruntEcheance;
import bi.cefore.rusi.previsions.mapper.EmpruntEcheanceMapper;
import bi.cefore.rusi.previsions.repository.EmpruntEcheanceRepository;
import bi.cefore.rusi.previsions.service.EmpruntEcheanceService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de emprunts échéances (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class EmpruntEcheanceServiceImpl extends AbstractCrudService<EmpruntEcheance, EmpruntEcheanceRequest, EmpruntEcheanceResponse> implements EmpruntEcheanceService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("emprunts_echeances", "previsions", "EMPRUNTS_ECHEANCES")
            .entite("entiteId")
            .search("referenceEmprunt", "statut")
            .field("entiteId", FieldType.LONG)
            .field("sourceFinancementId", FieldType.LONG)
            .field("projetPrevisionId", FieldType.LONG)
            .field("referenceEmprunt", FieldType.STRING)
            .field("numeroEcheance", FieldType.INTEGER)
            .field("dateEcheance", FieldType.DATE)
            .field("capitalInitial", FieldType.DECIMAL)
            .field("capitalARembourser", FieldType.DECIMAL)
            .field("interetsAPayer", FieldType.DECIMAL)
            .field("frais", FieldType.DECIMAL)
            .field("montantTotal", FieldType.DECIMAL)
            .field("montantPaye", FieldType.DECIMAL)
            .field("soldeRestant", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("datePaiement", FieldType.DATE)
            .field("statut", FieldType.STRING)
            .field("observation", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public EmpruntEcheanceServiceImpl(EmpruntEcheanceRepository repository, EmpruntEcheanceMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
