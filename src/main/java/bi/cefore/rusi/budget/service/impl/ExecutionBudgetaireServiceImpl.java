// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.service.impl;

import bi.cefore.rusi.budget.dto.request.ExecutionBudgetaireRequest;
import bi.cefore.rusi.budget.dto.response.ExecutionBudgetaireResponse;
import bi.cefore.rusi.budget.entity.ExecutionBudgetaire;
import bi.cefore.rusi.budget.mapper.ExecutionBudgetaireMapper;
import bi.cefore.rusi.budget.repository.ExecutionBudgetaireRepository;
import bi.cefore.rusi.budget.service.ExecutionBudgetaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de exécutions budgétaires (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ExecutionBudgetaireServiceImpl extends AbstractCrudService<ExecutionBudgetaire, ExecutionBudgetaireRequest, ExecutionBudgetaireResponse> implements ExecutionBudgetaireService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("executions_budgetaires", "budget", "EXECUTIONS_BUDGETAIRES")
            .entite("entiteId")
            .field("entiteId", FieldType.LONG)
            .field("exerciceBudgetaireId", FieldType.LONG)
            .field("ligneBudgetaireId", FieldType.LONG)
            .field("dateSituation", FieldType.DATE)
            .field("montantInitial", FieldType.DECIMAL)
            .field("montantRevise", FieldType.DECIMAL)
            .field("montantEngage", FieldType.DECIMAL)
            .field("montantLiquide", FieldType.DECIMAL)
            .field("montantOrdonnance", FieldType.DECIMAL)
            .field("montantPaye", FieldType.DECIMAL)
            .field("creditDisponible", FieldType.DECIMAL)
            .field("tauxExecution", FieldType.DECIMAL)
            .field("calculeLe", FieldType.DATETIME)
            .lectureSeule()
            .build();

    public ExecutionBudgetaireServiceImpl(ExecutionBudgetaireRepository repository, ExecutionBudgetaireMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
