// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.service.impl;

import bi.cefore.rusi.previsions.dto.request.PlanFinancementLigneRequest;
import bi.cefore.rusi.previsions.dto.response.PlanFinancementLigneResponse;
import bi.cefore.rusi.previsions.entity.PlanFinancementLigne;
import bi.cefore.rusi.previsions.mapper.PlanFinancementLigneMapper;
import bi.cefore.rusi.previsions.repository.PlanFinancementLigneRepository;
import bi.cefore.rusi.previsions.service.PlanFinancementLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de plans financement lignes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class PlanFinancementLigneServiceImpl extends AbstractCrudService<PlanFinancementLigne, PlanFinancementLigneRequest, PlanFinancementLigneResponse> implements PlanFinancementLigneService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("plans_financement_lignes", "previsions", "PLANS_FINANCEMENT_LIGNES")
            .search("libelle", "statut")
            .field("planFinancementId", FieldType.LONG)
            .field("sourceFinancementId", FieldType.LONG)
            .field("besoinFinancementId", FieldType.LONG)
            .field("conventionFinancementId", FieldType.LONG)
            .field("libelle", FieldType.STRING)
            .field("montantPrevu", FieldType.DECIMAL)
            .field("montantConfirme", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("dateDebutPrevue", FieldType.DATE)
            .field("dateFinPrevue", FieldType.DATE)
            .field("statut", FieldType.STRING)
            .field("observation", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public PlanFinancementLigneServiceImpl(PlanFinancementLigneRepository repository, PlanFinancementLigneMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
