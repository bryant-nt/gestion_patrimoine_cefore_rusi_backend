// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.service.impl;

import bi.cefore.rusi.previsions.dto.request.VersionPrevisionFinanciereRequest;
import bi.cefore.rusi.previsions.dto.response.VersionPrevisionFinanciereResponse;
import bi.cefore.rusi.previsions.entity.VersionPrevisionFinanciere;
import bi.cefore.rusi.previsions.mapper.VersionPrevisionFinanciereMapper;
import bi.cefore.rusi.previsions.repository.VersionPrevisionFinanciereRepository;
import bi.cefore.rusi.previsions.service.VersionPrevisionFinanciereService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de versions prévisions financières (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class VersionPrevisionFinanciereServiceImpl extends AbstractCrudService<VersionPrevisionFinanciere, VersionPrevisionFinanciereRequest, VersionPrevisionFinanciereResponse> implements VersionPrevisionFinanciereService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("versions_previsions_financieres", "previsions", "VERSIONS_PREVISIONS_FINANCIERES")
            .entite("entiteId")
            .search("codeVersion", "libelle", "typeScenario", "statut")
            .field("entiteId", FieldType.LONG)
            .field("projetPrevisionId", FieldType.LONG)
            .field("numeroVersion", FieldType.INTEGER)
            .field("codeVersion", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("typeScenario", FieldType.STRING)
            .field("dateElaboration", FieldType.DATETIME)
            .field("dateValidation", FieldType.DATETIME)
            .field("hypothesesJson", FieldType.STRING)
            .field("estVersionReference", FieldType.BOOLEAN)
            .field("statut", FieldType.STRING)
            .field("creePar", FieldType.LONG)
            .field("validePar", FieldType.LONG)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public VersionPrevisionFinanciereServiceImpl(VersionPrevisionFinanciereRepository repository, VersionPrevisionFinanciereMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
