// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.projets.service.impl;

import bi.cefore.rusi.projets.dto.request.RapportBailleurRequest;
import bi.cefore.rusi.projets.dto.response.RapportBailleurResponse;
import bi.cefore.rusi.projets.entity.RapportBailleur;
import bi.cefore.rusi.projets.mapper.RapportBailleurMapper;
import bi.cefore.rusi.projets.repository.RapportBailleurRepository;
import bi.cefore.rusi.projets.service.RapportBailleurService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de rapports bailleurs (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class RapportBailleurServiceImpl extends AbstractCrudService<RapportBailleur, RapportBailleurRequest, RapportBailleurResponse> implements RapportBailleurService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("rapports_bailleurs", "projets", "RAPPORTS_BAILLEURS")
            .entite("entiteId")
            .search("numeroRapport", "libelle", "typeRapport", "statut")
            .field("entiteId", FieldType.LONG)
            .field("conventionFinancementId", FieldType.LONG)
            .field("projetId", FieldType.LONG)
            .field("numeroRapport", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("typeRapport", FieldType.STRING)
            .field("periodeDebut", FieldType.DATE)
            .field("periodeFin", FieldType.DATE)
            .field("datePrevueTransmission", FieldType.DATE)
            .field("dateTransmission", FieldType.DATETIME)
            .field("montantFinancementRecu", FieldType.DECIMAL)
            .field("montantDepenses", FieldType.DECIMAL)
            .field("montantDepensesEligibles", FieldType.DECIMAL)
            .field("tauxExecutionFinanciere", FieldType.DECIMAL)
            .field("syntheseActivites", FieldType.STRING)
            .field("resultatsObtenus", FieldType.STRING)
            .field("difficultesRencontrees", FieldType.STRING)
            .field("recommandations", FieldType.STRING)
            .field("documentId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .field("preparePar", FieldType.LONG)
            .field("validePar", FieldType.LONG)
            .field("dateValidation", FieldType.DATETIME)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public RapportBailleurServiceImpl(RapportBailleurRepository repository, RapportBailleurMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
