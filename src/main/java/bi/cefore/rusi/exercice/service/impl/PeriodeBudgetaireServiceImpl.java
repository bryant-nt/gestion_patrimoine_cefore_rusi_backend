// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.service.impl;

import bi.cefore.rusi.exercice.dto.request.PeriodeBudgetaireRequest;
import bi.cefore.rusi.exercice.dto.response.PeriodeBudgetaireResponse;
import bi.cefore.rusi.exercice.entity.PeriodeBudgetaire;
import bi.cefore.rusi.exercice.mapper.PeriodeBudgetaireMapper;
import bi.cefore.rusi.exercice.repository.PeriodeBudgetaireRepository;
import bi.cefore.rusi.exercice.service.PeriodeBudgetaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de périodes budgétaires (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class PeriodeBudgetaireServiceImpl extends AbstractCrudService<PeriodeBudgetaire, PeriodeBudgetaireRequest, PeriodeBudgetaireResponse> implements PeriodeBudgetaireService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("periodes_budgetaires", "exercice", "PERIODES_BUDGETAIRES")
            .search("libelle", "statut")
            .field("exerciceBudgetaireId", FieldType.LONG)
            .field("numero", FieldType.INTEGER)
            .field("libelle", FieldType.STRING)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("statut", FieldType.STRING)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public PeriodeBudgetaireServiceImpl(PeriodeBudgetaireRepository repository, PeriodeBudgetaireMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
