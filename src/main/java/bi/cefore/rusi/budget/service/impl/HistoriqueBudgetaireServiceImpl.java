// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.service.impl;

import bi.cefore.rusi.budget.dto.request.HistoriqueBudgetaireRequest;
import bi.cefore.rusi.budget.dto.response.HistoriqueBudgetaireResponse;
import bi.cefore.rusi.budget.entity.HistoriqueBudgetaire;
import bi.cefore.rusi.budget.mapper.HistoriqueBudgetaireMapper;
import bi.cefore.rusi.budget.repository.HistoriqueBudgetaireRepository;
import bi.cefore.rusi.budget.service.HistoriqueBudgetaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de historique budgétaire (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class HistoriqueBudgetaireServiceImpl extends AbstractCrudService<HistoriqueBudgetaire, HistoriqueBudgetaireRequest, HistoriqueBudgetaireResponse> implements HistoriqueBudgetaireService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("historique_budgetaire", "budget", "HISTORIQUE_BUDGETAIRE")
            .entite("entiteId")
            .search("typeOperation")
            .field("entiteId", FieldType.LONG)
            .field("budgetId", FieldType.LONG)
            .field("ligneBudgetaireId", FieldType.LONG)
            .field("typeOperation", FieldType.STRING)
            .field("ancienneValeur", FieldType.STRING)
            .field("nouvelleValeur", FieldType.STRING)
            .field("motif", FieldType.STRING)
            .field("utilisateurId", FieldType.LONG)
            .field("dateOperation", FieldType.DATETIME)
            .lectureSeule()
            .build();

    public HistoriqueBudgetaireServiceImpl(HistoriqueBudgetaireRepository repository, HistoriqueBudgetaireMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
