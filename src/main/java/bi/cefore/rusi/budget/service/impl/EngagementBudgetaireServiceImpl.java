// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.service.impl;

import bi.cefore.rusi.budget.dto.request.EngagementBudgetaireRequest;
import bi.cefore.rusi.budget.dto.response.EngagementBudgetaireResponse;
import bi.cefore.rusi.budget.entity.EngagementBudgetaire;
import bi.cefore.rusi.budget.mapper.EngagementBudgetaireMapper;
import bi.cefore.rusi.budget.repository.EngagementBudgetaireRepository;
import bi.cefore.rusi.budget.service.EngagementBudgetaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de engagements budgétaires (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class EngagementBudgetaireServiceImpl extends AbstractCrudService<EngagementBudgetaire, EngagementBudgetaireRequest, EngagementBudgetaireResponse> implements EngagementBudgetaireService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("engagements_budgetaires", "budget", "ENGAGEMENTS_BUDGETAIRES")
            .entite("entiteId")
            .exercice("exerciceBudgetaireId", false)
            .search("numeroEngagement", "objet", "referenceExterne", "statut")
            .field("entiteId", FieldType.LONG)
            .field("exerciceBudgetaireId", FieldType.LONG)
            .field("ligneBudgetaireId", FieldType.LONG)
            .field("tiersId", FieldType.LONG)
            .field("projetId", FieldType.LONG)
            .field("numeroEngagement", FieldType.STRING)
            .field("dateEngagement", FieldType.DATE)
            .field("objet", FieldType.STRING)
            .field("montantEngage", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("referenceExterne", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("demandeurId", FieldType.LONG)
            .field("validePar", FieldType.LONG)
            .field("dateValidation", FieldType.DATETIME)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public EngagementBudgetaireServiceImpl(EngagementBudgetaireRepository repository, EngagementBudgetaireMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
