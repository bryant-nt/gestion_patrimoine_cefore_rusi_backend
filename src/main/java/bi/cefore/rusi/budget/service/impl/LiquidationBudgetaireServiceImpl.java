// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.service.impl;

import bi.cefore.rusi.budget.dto.request.LiquidationBudgetaireRequest;
import bi.cefore.rusi.budget.dto.response.LiquidationBudgetaireResponse;
import bi.cefore.rusi.budget.entity.LiquidationBudgetaire;
import bi.cefore.rusi.budget.mapper.LiquidationBudgetaireMapper;
import bi.cefore.rusi.budget.repository.LiquidationBudgetaireRepository;
import bi.cefore.rusi.budget.service.LiquidationBudgetaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de liquidations budgétaires (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class LiquidationBudgetaireServiceImpl extends AbstractCrudService<LiquidationBudgetaire, LiquidationBudgetaireRequest, LiquidationBudgetaireResponse> implements LiquidationBudgetaireService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("liquidations_budgetaires", "budget", "LIQUIDATIONS_BUDGETAIRES")
            .entite("entiteId")
            .exercice("exerciceBudgetaireId", false)
            .search("numeroLiquidation", "objet", "referenceJustificative", "statut")
            .field("entiteId", FieldType.LONG)
            .field("exerciceBudgetaireId", FieldType.LONG)
            .field("engagementId", FieldType.LONG)
            .field("ligneBudgetaireId", FieldType.LONG)
            .field("tiersId", FieldType.LONG)
            .field("numeroLiquidation", FieldType.STRING)
            .field("dateLiquidation", FieldType.DATE)
            .field("objet", FieldType.STRING)
            .field("montantDemande", FieldType.DECIMAL)
            .field("montantLiquide", FieldType.DECIMAL)
            .field("referenceJustificative", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("liquidePar", FieldType.LONG)
            .field("validePar", FieldType.LONG)
            .field("dateValidation", FieldType.DATETIME)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public LiquidationBudgetaireServiceImpl(LiquidationBudgetaireRepository repository, LiquidationBudgetaireMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
