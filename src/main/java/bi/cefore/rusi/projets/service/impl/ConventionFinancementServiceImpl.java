// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.projets.service.impl;

import bi.cefore.rusi.projets.dto.request.ConventionFinancementRequest;
import bi.cefore.rusi.projets.dto.response.ConventionFinancementResponse;
import bi.cefore.rusi.projets.entity.ConventionFinancement;
import bi.cefore.rusi.projets.mapper.ConventionFinancementMapper;
import bi.cefore.rusi.projets.repository.ConventionFinancementRepository;
import bi.cefore.rusi.projets.service.ConventionFinancementService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de conventions financement (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ConventionFinancementServiceImpl extends AbstractCrudService<ConventionFinancement, ConventionFinancementRequest, ConventionFinancementResponse> implements ConventionFinancementService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("conventions_financement", "projets", "CONVENTIONS_FINANCEMENT")
            .entite("entiteId")
            .search("numeroConvention", "libelle", "typeFinancement", "periodiciteRapport", "statut")
            .field("entiteId", FieldType.LONG)
            .field("projetId", FieldType.LONG)
            .field("bailleurId", FieldType.LONG)
            .field("numeroConvention", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("typeFinancement", FieldType.STRING)
            .field("dateSignature", FieldType.DATE)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("montantConvention", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("contrepartieNationale", FieldType.DECIMAL)
            .field("conditionsFinancement", FieldType.STRING)
            .field("periodiciteRapport", FieldType.STRING)
            .field("documentId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .field("creePar", FieldType.LONG)
            .field("validePar", FieldType.LONG)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public ConventionFinancementServiceImpl(ConventionFinancementRepository repository, ConventionFinancementMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
