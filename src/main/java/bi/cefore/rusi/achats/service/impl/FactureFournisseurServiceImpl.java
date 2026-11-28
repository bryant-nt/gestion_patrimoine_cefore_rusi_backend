// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.service.impl;

import bi.cefore.rusi.achats.dto.request.FactureFournisseurRequest;
import bi.cefore.rusi.achats.dto.response.FactureFournisseurResponse;
import bi.cefore.rusi.achats.entity.FactureFournisseur;
import bi.cefore.rusi.achats.mapper.FactureFournisseurMapper;
import bi.cefore.rusi.achats.repository.FactureFournisseurRepository;
import bi.cefore.rusi.achats.service.FactureFournisseurService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de factures fournisseurs (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class FactureFournisseurServiceImpl extends AbstractCrudService<FactureFournisseur, FactureFournisseurRequest, FactureFournisseurResponse> implements FactureFournisseurService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("factures_fournisseurs", "achats", "FACTURES_FOURNISSEURS")
            .entite("entiteId")
            .exercice("exerciceBudgetaireId", false)
            .search("numeroFacture", "referenceInterne", "statut")
            .field("entiteId", FieldType.LONG)
            .field("exerciceBudgetaireId", FieldType.LONG)
            .field("fournisseurId", FieldType.LONG)
            .field("commandeAchatId", FieldType.LONG)
            .field("receptionId", FieldType.LONG)
            .field("numeroFacture", FieldType.STRING)
            .field("referenceInterne", FieldType.STRING)
            .field("dateFacture", FieldType.DATE)
            .field("dateReceptionFacture", FieldType.DATE)
            .field("dateEcheance", FieldType.DATE)
            .field("montantHt", FieldType.DECIMAL)
            .field("montantTaxes", FieldType.DECIMAL)
            .field("montantTtc", FieldType.DECIMAL)
            .field("montantPaye", FieldType.DECIMAL)
            .field("montantRestant", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("conditionsPaiement", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("controlePar", FieldType.LONG)
            .field("dateControle", FieldType.DATETIME)
            .field("approuvePar", FieldType.LONG)
            .field("dateApprobation", FieldType.DATETIME)
            .field("pieceComptableId", FieldType.LONG)
            .field("documentId", FieldType.LONG)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public FactureFournisseurServiceImpl(FactureFournisseurRepository repository, FactureFournisseurMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
