// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.service.impl;

import bi.cefore.rusi.budget.dto.request.PrevisionBudgetaireRequest;
import bi.cefore.rusi.budget.dto.response.PrevisionBudgetaireResponse;
import bi.cefore.rusi.budget.entity.PrevisionBudgetaire;
import bi.cefore.rusi.budget.mapper.PrevisionBudgetaireMapper;
import bi.cefore.rusi.budget.repository.PrevisionBudgetaireRepository;
import bi.cefore.rusi.budget.service.PrevisionBudgetaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de prévisions budgétaires (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class PrevisionBudgetaireServiceImpl extends AbstractCrudService<PrevisionBudgetaire, PrevisionBudgetaireRequest, PrevisionBudgetaireResponse> implements PrevisionBudgetaireService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("previsions_budgetaires", "budget", "PREVISIONS_BUDGETAIRES")
            .entite("entiteId")
            .search("periode", "statut")
            .field("entiteId", FieldType.LONG)
            .field("exerciceBudgetaireId", FieldType.LONG)
            .field("ligneBudgetaireId", FieldType.LONG)
            .field("projetId", FieldType.LONG)
            .field("datePrevision", FieldType.DATE)
            .field("periode", FieldType.STRING)
            .field("montantPrevu", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("versionPrevision", FieldType.INTEGER)
            .field("hypothese", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("creePar", FieldType.LONG)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public PrevisionBudgetaireServiceImpl(PrevisionBudgetaireRepository repository, PrevisionBudgetaireMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
