// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.service.impl;

import bi.cefore.rusi.tresorerie.dto.request.JustificationAvanceRequest;
import bi.cefore.rusi.tresorerie.dto.response.JustificationAvanceResponse;
import bi.cefore.rusi.tresorerie.entity.JustificationAvance;
import bi.cefore.rusi.tresorerie.mapper.JustificationAvanceMapper;
import bi.cefore.rusi.tresorerie.repository.JustificationAvanceRepository;
import bi.cefore.rusi.tresorerie.service.JustificationAvanceService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de justifications avances (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class JustificationAvanceServiceImpl extends AbstractCrudService<JustificationAvance, JustificationAvanceRequest, JustificationAvanceResponse> implements JustificationAvanceService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("justifications_avances", "tresorerie", "JUSTIFICATIONS_AVANCES")
            .search("numeroJustification", "typeJustificatif", "referenceDocument", "statut")
            .field("avanceId", FieldType.LONG)
            .field("numeroJustification", FieldType.STRING)
            .field("dateJustification", FieldType.DATE)
            .field("typeJustificatif", FieldType.STRING)
            .field("referenceDocument", FieldType.STRING)
            .field("montantJustifie", FieldType.DECIMAL)
            .field("tiersId", FieldType.LONG)
            .field("documentId", FieldType.LONG)
            .field("observation", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("soumisPar", FieldType.LONG)
            .field("validePar", FieldType.LONG)
            .field("dateValidation", FieldType.DATETIME)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public JustificationAvanceServiceImpl(JustificationAvanceRepository repository, JustificationAvanceMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
