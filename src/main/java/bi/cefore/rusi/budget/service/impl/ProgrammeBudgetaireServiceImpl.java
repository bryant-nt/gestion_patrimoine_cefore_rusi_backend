// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.service.impl;

import bi.cefore.rusi.budget.dto.request.ProgrammeBudgetaireRequest;
import bi.cefore.rusi.budget.dto.response.ProgrammeBudgetaireResponse;
import bi.cefore.rusi.budget.entity.ProgrammeBudgetaire;
import bi.cefore.rusi.budget.mapper.ProgrammeBudgetaireMapper;
import bi.cefore.rusi.budget.repository.ProgrammeBudgetaireRepository;
import bi.cefore.rusi.budget.service.ProgrammeBudgetaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de programmes budgétaires (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ProgrammeBudgetaireServiceImpl extends AbstractCrudService<ProgrammeBudgetaire, ProgrammeBudgetaireRequest, ProgrammeBudgetaireResponse> implements ProgrammeBudgetaireService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("programmes_budgetaires", "budget", "PROGRAMMES_BUDGETAIRES")
            .entite("entiteId")
            .search("code", "libelle", "typeProgramme", "statut")
            .field("entiteId", FieldType.LONG)
            .field("programmeParentId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("typeProgramme", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("objectif", FieldType.STRING)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public ProgrammeBudgetaireServiceImpl(ProgrammeBudgetaireRepository repository, ProgrammeBudgetaireMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
