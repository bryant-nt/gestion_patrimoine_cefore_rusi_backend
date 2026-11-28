// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.service.impl;

import bi.cefore.rusi.budget.dto.request.LigneBudgetaireRequest;
import bi.cefore.rusi.budget.dto.response.LigneBudgetaireResponse;
import bi.cefore.rusi.budget.entity.LigneBudgetaire;
import bi.cefore.rusi.budget.mapper.LigneBudgetaireMapper;
import bi.cefore.rusi.budget.repository.LigneBudgetaireRepository;
import bi.cefore.rusi.budget.service.LigneBudgetaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de lignes budgétaires (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class LigneBudgetaireServiceImpl extends AbstractCrudService<LigneBudgetaire, LigneBudgetaireRequest, LigneBudgetaireResponse> implements LigneBudgetaireService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("lignes_budgetaires", "budget", "LIGNES_BUDGETAIRES")
            .search("code", "libelle", "statut")
            .field("budgetId", FieldType.LONG)
            .field("activitePtbaId", FieldType.LONG)
            .field("programmeBudgetaireId", FieldType.LONG)
            .field("classificationEconomiqueId", FieldType.LONG)
            .field("compteComptableId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("quantitePrevue", FieldType.DECIMAL)
            .field("coutUnitaire", FieldType.DECIMAL)
            .field("montantInitial", FieldType.DECIMAL)
            .field("montantRevise", FieldType.DECIMAL)
            .field("montantEngage", FieldType.DECIMAL)
            .field("montantLiquide", FieldType.DECIMAL)
            .field("montantOrdonnance", FieldType.DECIMAL)
            .field("montantPaye", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public LigneBudgetaireServiceImpl(LigneBudgetaireRepository repository, LigneBudgetaireMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
