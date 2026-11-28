// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.service.impl;

import bi.cefore.rusi.exercice.dto.request.ClotureBudgetaireRequest;
import bi.cefore.rusi.exercice.dto.response.ClotureBudgetaireResponse;
import bi.cefore.rusi.exercice.entity.ClotureBudgetaire;
import bi.cefore.rusi.exercice.mapper.ClotureBudgetaireMapper;
import bi.cefore.rusi.exercice.repository.ClotureBudgetaireRepository;
import bi.cefore.rusi.exercice.service.ClotureBudgetaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de clôtures budgétaires (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ClotureBudgetaireServiceImpl extends AbstractCrudService<ClotureBudgetaire, ClotureBudgetaireRequest, ClotureBudgetaireResponse> implements ClotureBudgetaireService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("clotures_budgetaires", "exercice", "CLOTURES_BUDGETAIRES")
            .entite("entiteId")
            .search("statut")
            .field("exerciceBudgetaireId", FieldType.LONG)
            .field("entiteId", FieldType.LONG)
            .field("dateCloture", FieldType.DATETIME)
            .field("cloturePar", FieldType.LONG)
            .field("motif", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("approuvePar", FieldType.LONG)
            .field("dateApprobation", FieldType.DATETIME)
            .field("observations", FieldType.STRING)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public ClotureBudgetaireServiceImpl(ClotureBudgetaireRepository repository, ClotureBudgetaireMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
