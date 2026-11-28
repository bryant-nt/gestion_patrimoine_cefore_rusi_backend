// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.service.impl;

import bi.cefore.rusi.exercice.dto.request.ReportANouveauRequest;
import bi.cefore.rusi.exercice.dto.response.ReportANouveauResponse;
import bi.cefore.rusi.exercice.entity.ReportANouveau;
import bi.cefore.rusi.exercice.mapper.ReportANouveauMapper;
import bi.cefore.rusi.exercice.repository.ReportANouveauRepository;
import bi.cefore.rusi.exercice.service.ReportANouveauService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de reports à nouveau (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ReportANouveauServiceImpl extends AbstractCrudService<ReportANouveau, ReportANouveauRequest, ReportANouveauResponse> implements ReportANouveauService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("reports_a_nouveau", "exercice", "REPORTS_A_NOUVEAU")
            .entite("entiteId")
            .search("statut")
            .field("entiteId", FieldType.LONG)
            .field("exerciceOrigineId", FieldType.LONG)
            .field("exerciceDestinationId", FieldType.LONG)
            .field("compteComptableId", FieldType.LONG)
            .field("tiersId", FieldType.LONG)
            .field("debit", FieldType.DECIMAL)
            .field("credit", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("dateReport", FieldType.DATETIME)
            .field("pieceComptableId", FieldType.LONG)
            .field("generePar", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public ReportANouveauServiceImpl(ReportANouveauRepository repository, ReportANouveauMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
