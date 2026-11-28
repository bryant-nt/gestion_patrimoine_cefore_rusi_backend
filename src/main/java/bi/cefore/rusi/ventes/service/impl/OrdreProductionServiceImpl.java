// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.service.impl;

import bi.cefore.rusi.ventes.dto.request.OrdreProductionRequest;
import bi.cefore.rusi.ventes.dto.response.OrdreProductionResponse;
import bi.cefore.rusi.ventes.entity.OrdreProduction;
import bi.cefore.rusi.ventes.mapper.OrdreProductionMapper;
import bi.cefore.rusi.ventes.repository.OrdreProductionRepository;
import bi.cefore.rusi.ventes.service.OrdreProductionService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de ordres production (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class OrdreProductionServiceImpl extends AbstractCrudService<OrdreProduction, OrdreProductionRequest, OrdreProductionResponse> implements OrdreProductionService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("ordres_production", "ventes", "ORDRES_PRODUCTION")
            .entite("entiteId")
            .exercice("exerciceBudgetaireId", false)
            .search("numeroOrdre", "statut")
            .field("entiteId", FieldType.LONG)
            .field("exerciceBudgetaireId", FieldType.LONG)
            .field("activiteProductionId", FieldType.LONG)
            .field("articleVenduId", FieldType.LONG)
            .field("numeroOrdre", FieldType.STRING)
            .field("dateOrdre", FieldType.DATE)
            .field("dateDebutPrevue", FieldType.DATE)
            .field("dateFinPrevue", FieldType.DATE)
            .field("dateDebutReelle", FieldType.DATE)
            .field("dateFinReelle", FieldType.DATE)
            .field("quantitePrevue", FieldType.DECIMAL)
            .field("quantiteProduite", FieldType.DECIMAL)
            .field("uniteMesureId", FieldType.LONG)
            .field("coutPrevisionnel", FieldType.DECIMAL)
            .field("coutReel", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("responsableId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .field("observation", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public OrdreProductionServiceImpl(OrdreProductionRepository repository, OrdreProductionMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
