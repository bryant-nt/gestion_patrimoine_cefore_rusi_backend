// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.service.impl;

import bi.cefore.rusi.budget.dto.request.OrdonnancementBudgetaireRequest;
import bi.cefore.rusi.budget.dto.response.OrdonnancementBudgetaireResponse;
import bi.cefore.rusi.budget.entity.OrdonnancementBudgetaire;
import bi.cefore.rusi.budget.mapper.OrdonnancementBudgetaireMapper;
import bi.cefore.rusi.budget.repository.OrdonnancementBudgetaireRepository;
import bi.cefore.rusi.budget.service.OrdonnancementBudgetaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de ordonnancements budgétaires (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class OrdonnancementBudgetaireServiceImpl extends AbstractCrudService<OrdonnancementBudgetaire, OrdonnancementBudgetaireRequest, OrdonnancementBudgetaireResponse> implements OrdonnancementBudgetaireService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("ordonnancements_budgetaires", "budget", "ORDONNANCEMENTS_BUDGETAIRES")
            .entite("entiteId")
            .exercice("exerciceBudgetaireId", false)
            .search("numeroOrdonnancement", "reference", "statut")
            .field("entiteId", FieldType.LONG)
            .field("exerciceBudgetaireId", FieldType.LONG)
            .field("liquidationId", FieldType.LONG)
            .field("numeroOrdonnancement", FieldType.STRING)
            .field("dateOrdonnancement", FieldType.DATE)
            .field("montantOrdonnance", FieldType.DECIMAL)
            .field("beneficiaireId", FieldType.LONG)
            .field("modePaiementId", FieldType.LONG)
            .field("reference", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("ordonnePar", FieldType.LONG)
            .field("approuvePar", FieldType.LONG)
            .field("dateApprobation", FieldType.DATETIME)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public OrdonnancementBudgetaireServiceImpl(OrdonnancementBudgetaireRepository repository, OrdonnancementBudgetaireMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
