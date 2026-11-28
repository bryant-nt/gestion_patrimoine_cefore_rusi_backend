// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.service.impl;

import bi.cefore.rusi.patrimoine.dto.request.AffectationImmobilisationRequest;
import bi.cefore.rusi.patrimoine.dto.response.AffectationImmobilisationResponse;
import bi.cefore.rusi.patrimoine.entity.AffectationImmobilisation;
import bi.cefore.rusi.patrimoine.mapper.AffectationImmobilisationMapper;
import bi.cefore.rusi.patrimoine.repository.AffectationImmobilisationRepository;
import bi.cefore.rusi.patrimoine.service.AffectationImmobilisationService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de affectations immobilisations (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class AffectationImmobilisationServiceImpl extends AbstractCrudService<AffectationImmobilisation, AffectationImmobilisationRequest, AffectationImmobilisationResponse> implements AffectationImmobilisationService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("affectations_immobilisations", "patrimoine", "AFFECTATIONS_IMMOBILISATIONS")
            .entite("entiteId")
            .search("lieuAffectation", "etatInitial", "etatFinal", "referenceDocument", "statut")
            .field("entiteId", FieldType.LONG)
            .field("immobilisationId", FieldType.LONG)
            .field("serviceId", FieldType.LONG)
            .field("utilisateurId", FieldType.LONG)
            .field("posteId", FieldType.LONG)
            .field("lieuAffectation", FieldType.STRING)
            .field("dateAffectation", FieldType.DATE)
            .field("dateFinAffectation", FieldType.DATE)
            .field("affectePar", FieldType.LONG)
            .field("receptionnePar", FieldType.LONG)
            .field("etatInitial", FieldType.STRING)
            .field("etatFinal", FieldType.STRING)
            .field("referenceDocument", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("observation", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public AffectationImmobilisationServiceImpl(AffectationImmobilisationRepository repository, AffectationImmobilisationMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
