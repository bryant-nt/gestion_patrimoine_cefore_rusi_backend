// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.service.impl;

import bi.cefore.rusi.patrimoine.dto.request.MouvementImmobilisationRequest;
import bi.cefore.rusi.patrimoine.dto.response.MouvementImmobilisationResponse;
import bi.cefore.rusi.patrimoine.entity.MouvementImmobilisation;
import bi.cefore.rusi.patrimoine.mapper.MouvementImmobilisationMapper;
import bi.cefore.rusi.patrimoine.repository.MouvementImmobilisationRepository;
import bi.cefore.rusi.patrimoine.service.MouvementImmobilisationService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de mouvements immobilisations (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class MouvementImmobilisationServiceImpl extends AbstractCrudService<MouvementImmobilisation, MouvementImmobilisationRequest, MouvementImmobilisationResponse> implements MouvementImmobilisationService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("mouvements_immobilisations", "patrimoine", "MOUVEMENTS_IMMOBILISATIONS")
            .entite("entiteId")
            .search("numeroMouvement", "typeMouvement", "lieuSource", "lieuDestination", "statut", "documentReference")
            .field("entiteId", FieldType.LONG)
            .field("immobilisationId", FieldType.LONG)
            .field("numeroMouvement", FieldType.STRING)
            .field("typeMouvement", FieldType.STRING)
            .field("dateMouvement", FieldType.DATETIME)
            .field("serviceSourceId", FieldType.LONG)
            .field("serviceDestinationId", FieldType.LONG)
            .field("utilisateurSourceId", FieldType.LONG)
            .field("utilisateurDestinationId", FieldType.LONG)
            .field("lieuSource", FieldType.STRING)
            .field("lieuDestination", FieldType.STRING)
            .field("motif", FieldType.STRING)
            .field("effectuePar", FieldType.LONG)
            .field("validePar", FieldType.LONG)
            .field("dateValidation", FieldType.DATETIME)
            .field("statut", FieldType.STRING)
            .field("documentReference", FieldType.STRING)
            .field("observation", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public MouvementImmobilisationServiceImpl(MouvementImmobilisationRepository repository, MouvementImmobilisationMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
