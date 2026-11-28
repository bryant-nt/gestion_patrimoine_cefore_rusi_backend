// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.service.impl;

import bi.cefore.rusi.budget.dto.request.ReallocationBudgetaireRequest;
import bi.cefore.rusi.budget.dto.response.ReallocationBudgetaireResponse;
import bi.cefore.rusi.budget.entity.ReallocationBudgetaire;
import bi.cefore.rusi.budget.mapper.ReallocationBudgetaireMapper;
import bi.cefore.rusi.budget.repository.ReallocationBudgetaireRepository;
import bi.cefore.rusi.budget.service.ReallocationBudgetaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de réallocations budgétaires (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ReallocationBudgetaireServiceImpl extends AbstractCrudService<ReallocationBudgetaire, ReallocationBudgetaireRequest, ReallocationBudgetaireResponse> implements ReallocationBudgetaireService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("reallocations_budgetaires", "budget", "REALLOCATIONS_BUDGETAIRES")
            .search("numeroReallocation", "statut")
            .field("budgetId", FieldType.LONG)
            .field("ligneSourceId", FieldType.LONG)
            .field("ligneDestinationId", FieldType.LONG)
            .field("numeroReallocation", FieldType.STRING)
            .field("dateReallocation", FieldType.DATE)
            .field("montant", FieldType.DECIMAL)
            .field("motif", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("demandePar", FieldType.LONG)
            .field("approuvePar", FieldType.LONG)
            .field("dateApprobation", FieldType.DATETIME)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public ReallocationBudgetaireServiceImpl(ReallocationBudgetaireRepository repository, ReallocationBudgetaireMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
