// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.service.impl;

import bi.cefore.rusi.tresorerie.dto.request.PaiementRequest;
import bi.cefore.rusi.tresorerie.dto.response.PaiementResponse;
import bi.cefore.rusi.tresorerie.entity.Paiement;
import bi.cefore.rusi.tresorerie.mapper.PaiementMapper;
import bi.cefore.rusi.tresorerie.repository.PaiementRepository;
import bi.cefore.rusi.tresorerie.service.PaiementService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de paiements (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class PaiementServiceImpl extends AbstractCrudService<Paiement, PaiementRequest, PaiementResponse> implements PaiementService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("paiements", "tresorerie", "PAIEMENTS")
            .entite("entiteId")
            .exercice("exerciceBudgetaireId", false)
            .search("numeroPaiement", "referenceTransaction", "referenceBancaire", "statut")
            .field("entiteId", FieldType.LONG)
            .field("exerciceBudgetaireId", FieldType.LONG)
            .field("ordrePaiementId", FieldType.LONG)
            .field("tiersId", FieldType.LONG)
            .field("compteBancaireId", FieldType.LONG)
            .field("caisseId", FieldType.LONG)
            .field("modePaiementId", FieldType.LONG)
            .field("deviseId", FieldType.LONG)
            .field("numeroPaiement", FieldType.STRING)
            .field("datePaiement", FieldType.DATE)
            .field("montant", FieldType.DECIMAL)
            .field("referenceTransaction", FieldType.STRING)
            .field("referenceBancaire", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("executePar", FieldType.LONG)
            .field("confirmePar", FieldType.LONG)
            .field("dateExecution", FieldType.DATETIME)
            .field("dateConfirmation", FieldType.DATETIME)
            .field("pieceComptableId", FieldType.LONG)
            .field("observations", FieldType.STRING)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public PaiementServiceImpl(PaiementRepository repository, PaiementMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
