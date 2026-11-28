// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.service.impl;

import bi.cefore.rusi.exercice.dto.request.ExerciceBudgetaireRequest;
import bi.cefore.rusi.exercice.dto.response.ExerciceBudgetaireResponse;
import bi.cefore.rusi.exercice.entity.ExerciceBudgetaire;
import bi.cefore.rusi.exercice.mapper.ExerciceBudgetaireMapper;
import bi.cefore.rusi.exercice.repository.ExerciceBudgetaireRepository;
import bi.cefore.rusi.exercice.service.ExerciceBudgetaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de exercices budgétaires (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ExerciceBudgetaireServiceImpl extends AbstractCrudService<ExerciceBudgetaire, ExerciceBudgetaireRequest, ExerciceBudgetaireResponse> implements ExerciceBudgetaireService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("exercices_budgetaires", "exercice", "EXERCICES_BUDGETAIRES")
            .entite("entiteId")
            .search("code", "libelle", "statut")
            .field("entiteId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("statut", FieldType.STRING)
            .field("actif", FieldType.BOOLEAN)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public ExerciceBudgetaireServiceImpl(ExerciceBudgetaireRepository repository, ExerciceBudgetaireMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
