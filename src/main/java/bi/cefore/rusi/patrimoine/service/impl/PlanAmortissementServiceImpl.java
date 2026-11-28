// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.service.impl;

import bi.cefore.rusi.patrimoine.dto.request.PlanAmortissementRequest;
import bi.cefore.rusi.patrimoine.dto.response.PlanAmortissementResponse;
import bi.cefore.rusi.patrimoine.entity.PlanAmortissement;
import bi.cefore.rusi.patrimoine.mapper.PlanAmortissementMapper;
import bi.cefore.rusi.patrimoine.repository.PlanAmortissementRepository;
import bi.cefore.rusi.patrimoine.service.PlanAmortissementService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de plans amortissement (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class PlanAmortissementServiceImpl extends AbstractCrudService<PlanAmortissement, PlanAmortissementRequest, PlanAmortissementResponse> implements PlanAmortissementService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("plans_amortissement", "patrimoine", "PLANS_AMORTISSEMENT")
            .entite("entiteId")
            .exercice("exerciceComptableId", true)
            .search("codePlan", "libelle", "methodeAmortissement", "periodicite", "statut")
            .field("entiteId", FieldType.LONG)
            .field("immobilisationId", FieldType.LONG)
            .field("exerciceComptableId", FieldType.LONG)
            .field("codePlan", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("methodeAmortissement", FieldType.STRING)
            .field("baseAmortissable", FieldType.DECIMAL)
            .field("valeurResiduelle", FieldType.DECIMAL)
            .field("dureeMois", FieldType.INTEGER)
            .field("tauxAnnuel", FieldType.DECIMAL)
            .field("dateDebut", FieldType.DATE)
            .field("dateFinPrevue", FieldType.DATE)
            .field("periodicite", FieldType.STRING)
            .field("montantAmortissementPrevisionnel", FieldType.DECIMAL)
            .field("statut", FieldType.STRING)
            .field("creePar", FieldType.LONG)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public PlanAmortissementServiceImpl(PlanAmortissementRepository repository, PlanAmortissementMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
