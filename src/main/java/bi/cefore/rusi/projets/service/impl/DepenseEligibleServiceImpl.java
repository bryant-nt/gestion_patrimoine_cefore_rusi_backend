// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.projets.service.impl;

import bi.cefore.rusi.projets.dto.request.DepenseEligibleRequest;
import bi.cefore.rusi.projets.dto.response.DepenseEligibleResponse;
import bi.cefore.rusi.projets.entity.DepenseEligible;
import bi.cefore.rusi.projets.mapper.DepenseEligibleMapper;
import bi.cefore.rusi.projets.repository.DepenseEligibleRepository;
import bi.cefore.rusi.projets.service.DepenseEligibleService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de dépenses éligibles (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class DepenseEligibleServiceImpl extends AbstractCrudService<DepenseEligible, DepenseEligibleRequest, DepenseEligibleResponse> implements DepenseEligibleService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("depenses_eligibles", "projets", "DEPENSES_ELIGIBLES")
            .entite("entiteId")
            .search("referenceDepense", "categorieDepense", "statut")
            .field("entiteId", FieldType.LONG)
            .field("conventionFinancementId", FieldType.LONG)
            .field("projetId", FieldType.LONG)
            .field("activiteProjetId", FieldType.LONG)
            .field("pieceComptableLigneId", FieldType.LONG)
            .field("ligneBudgetaireId", FieldType.LONG)
            .field("factureFournisseurId", FieldType.LONG)
            .field("referenceDepense", FieldType.STRING)
            .field("dateDepense", FieldType.DATE)
            .field("description", FieldType.STRING)
            .field("categorieDepense", FieldType.STRING)
            .field("montantTotal", FieldType.DECIMAL)
            .field("montantEligible", FieldType.DECIMAL)
            .field("montantNonEligible", FieldType.DECIMAL)
            .field("montantDeclare", FieldType.DECIMAL)
            .field("montantRembourse", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("motifEligibilite", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("verifiePar", FieldType.LONG)
            .field("dateVerification", FieldType.DATETIME)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public DepenseEligibleServiceImpl(DepenseEligibleRepository repository, DepenseEligibleMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
