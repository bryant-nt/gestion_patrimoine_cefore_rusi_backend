// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.analytique.service.impl;

import bi.cefore.rusi.analytique.dto.request.RepartitionCoutRequest;
import bi.cefore.rusi.analytique.dto.response.RepartitionCoutResponse;
import bi.cefore.rusi.analytique.entity.RepartitionCout;
import bi.cefore.rusi.analytique.mapper.RepartitionCoutMapper;
import bi.cefore.rusi.analytique.repository.RepartitionCoutRepository;
import bi.cefore.rusi.analytique.service.RepartitionCoutService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de répartitions coûts (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class RepartitionCoutServiceImpl extends AbstractCrudService<RepartitionCout, RepartitionCoutRequest, RepartitionCoutResponse> implements RepartitionCoutService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("repartitions_couts", "analytique", "REPARTITIONS_COUTS")
            .entite("entiteId")
            .exercice("exerciceComptableId", true)
            .search("numeroRepartition", "libelle", "typeCout", "methodeRepartition", "baseRepartition", "statut")
            .field("entiteId", FieldType.LONG)
            .field("exerciceComptableId", FieldType.LONG)
            .field("numeroRepartition", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("dateRepartition", FieldType.DATE)
            .field("typeCout", FieldType.STRING)
            .field("montantTotal", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("methodeRepartition", FieldType.STRING)
            .field("baseRepartition", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("pieceComptableId", FieldType.LONG)
            .field("creePar", FieldType.LONG)
            .field("validePar", FieldType.LONG)
            .field("dateValidation", FieldType.DATETIME)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public RepartitionCoutServiceImpl(RepartitionCoutRepository repository, RepartitionCoutMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
