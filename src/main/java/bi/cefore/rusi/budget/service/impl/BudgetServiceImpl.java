// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.service.impl;

import bi.cefore.rusi.budget.dto.request.BudgetRequest;
import bi.cefore.rusi.budget.dto.response.BudgetResponse;
import bi.cefore.rusi.budget.entity.Budget;
import bi.cefore.rusi.budget.mapper.BudgetMapper;
import bi.cefore.rusi.budget.repository.BudgetRepository;
import bi.cefore.rusi.budget.service.BudgetService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de budgets (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class BudgetServiceImpl extends AbstractCrudService<Budget, BudgetRequest, BudgetResponse> implements BudgetService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("budgets", "budget", "BUDGETS")
            .entite("entiteId")
            .exercice("exerciceBudgetaireId", false)
            .search("code", "libelle", "typeBudget", "statut")
            .field("entiteId", FieldType.LONG)
            .field("exerciceBudgetaireId", FieldType.LONG)
            .field("projetId", FieldType.LONG)
            .field("bailleurId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("typeBudget", FieldType.STRING)
            .field("datePreparation", FieldType.DATE)
            .field("dateApprobation", FieldType.DATE)
            .field("montantTotal", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .field("preparePar", FieldType.LONG)
            .field("approuvePar", FieldType.LONG)
            .field("numeroVersion", FieldType.INTEGER)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public BudgetServiceImpl(BudgetRepository repository, BudgetMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
