// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.audit.service.impl;

import bi.cefore.rusi.audit.dto.request.HistoriqueAuditRequest;
import bi.cefore.rusi.audit.dto.response.HistoriqueAuditResponse;
import bi.cefore.rusi.audit.entity.HistoriqueAudit;
import bi.cefore.rusi.audit.mapper.HistoriqueAuditMapper;
import bi.cefore.rusi.audit.repository.HistoriqueAuditRepository;
import bi.cefore.rusi.audit.service.HistoriqueAuditService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de historique audit (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class HistoriqueAuditServiceImpl extends AbstractCrudService<HistoriqueAudit, HistoriqueAuditRequest, HistoriqueAuditResponse> implements HistoriqueAuditService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("historique_audit", "audit", "HISTORIQUE_AUDIT")
            .entite("entiteId")
            .search("sessionId", "module", "tableConcernee", "action", "adresseIp", "userAgent", "identifiantCorrelation")
            .field("entiteId", FieldType.LONG)
            .field("utilisateurId", FieldType.LONG)
            .field("sessionId", FieldType.STRING)
            .field("module", FieldType.STRING)
            .field("tableConcernee", FieldType.STRING)
            .field("enregistrementId", FieldType.LONG)
            .field("action", FieldType.STRING)
            .field("ancienneValeur", FieldType.STRING)
            .field("nouvelleValeur", FieldType.STRING)
            .field("descriptionAction", FieldType.STRING)
            .field("adresseIp", FieldType.STRING)
            .field("userAgent", FieldType.STRING)
            .field("identifiantCorrelation", FieldType.STRING)
            .field("dateAction", FieldType.DATETIME)
            .lectureSeule()
            .build();

    public HistoriqueAuditServiceImpl(HistoriqueAuditRepository repository, HistoriqueAuditMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
