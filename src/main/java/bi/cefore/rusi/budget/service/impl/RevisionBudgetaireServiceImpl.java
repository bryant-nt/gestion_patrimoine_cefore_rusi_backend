// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.service.impl;

import bi.cefore.rusi.budget.dto.request.RevisionBudgetaireRequest;
import bi.cefore.rusi.budget.dto.response.RevisionBudgetaireResponse;
import bi.cefore.rusi.budget.entity.RevisionBudgetaire;
import bi.cefore.rusi.budget.mapper.RevisionBudgetaireMapper;
import bi.cefore.rusi.budget.repository.RevisionBudgetaireRepository;
import bi.cefore.rusi.budget.service.RevisionBudgetaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de révisions budgétaires (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class RevisionBudgetaireServiceImpl extends AbstractCrudService<RevisionBudgetaire, RevisionBudgetaireRequest, RevisionBudgetaireResponse> implements RevisionBudgetaireService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("revisions_budgetaires", "budget", "REVISIONS_BUDGETAIRES")
            .search("statut")
            .field("budgetId", FieldType.LONG)
            .field("numeroRevision", FieldType.INTEGER)
            .field("dateRevision", FieldType.DATE)
            .field("ancienneVersion", FieldType.INTEGER)
            .field("nouvelleVersion", FieldType.INTEGER)
            .field("montantAvant", FieldType.DECIMAL)
            .field("montantApres", FieldType.DECIMAL)
            .field("motif", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("demandePar", FieldType.LONG)
            .field("approuvePar", FieldType.LONG)
            .field("dateApprobation", FieldType.DATETIME)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public RevisionBudgetaireServiceImpl(RevisionBudgetaireRepository repository, RevisionBudgetaireMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
