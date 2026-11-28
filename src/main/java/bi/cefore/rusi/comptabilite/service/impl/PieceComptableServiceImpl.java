// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.service.impl;

import bi.cefore.rusi.comptabilite.dto.request.PieceComptableRequest;
import bi.cefore.rusi.comptabilite.dto.response.PieceComptableResponse;
import bi.cefore.rusi.comptabilite.entity.PieceComptable;
import bi.cefore.rusi.comptabilite.mapper.PieceComptableMapper;
import bi.cefore.rusi.comptabilite.repository.PieceComptableRepository;
import bi.cefore.rusi.comptabilite.service.PieceComptableService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de pièces comptables (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class PieceComptableServiceImpl extends AbstractCrudService<PieceComptable, PieceComptableRequest, PieceComptableResponse> implements PieceComptableService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("pieces_comptables", "comptabilite", "PIECES_COMPTABLES")
            .entite("entiteId")
            .exercice("exerciceComptableId", true)
            .search("numeroPiece", "libelle", "referenceExterne", "typePiece", "sourceModule", "sourceId", "statut")
            .field("entiteId", FieldType.LONG)
            .field("exerciceComptableId", FieldType.LONG)
            .field("periodeComptableId", FieldType.LONG)
            .field("journalId", FieldType.LONG)
            .field("numeroPiece", FieldType.STRING)
            .field("datePiece", FieldType.DATE)
            .field("dateComptabilisation", FieldType.DATETIME)
            .field("libelle", FieldType.STRING)
            .field("referenceExterne", FieldType.STRING)
            .field("typePiece", FieldType.STRING)
            .field("sourceModule", FieldType.STRING)
            .field("sourceId", FieldType.STRING)
            .field("deviseId", FieldType.LONG)
            .field("totalDebit", FieldType.DECIMAL)
            .field("totalCredit", FieldType.DECIMAL)
            .field("statut", FieldType.STRING)
            .field("creePar", FieldType.LONG)
            .field("controlePar", FieldType.LONG)
            .field("approuvePar", FieldType.LONG)
            .field("comptabilisePar", FieldType.LONG)
            .field("dateValidation", FieldType.DATETIME)
            .field("pieceExtourneeId", FieldType.LONG)
            .field("dateEcheance", FieldType.DATE)
            .field("motifRejet", FieldType.STRING)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public PieceComptableServiceImpl(PieceComptableRepository repository, PieceComptableMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
