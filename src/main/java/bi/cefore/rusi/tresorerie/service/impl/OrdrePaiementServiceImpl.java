// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.service.impl;

import bi.cefore.rusi.tresorerie.dto.request.OrdrePaiementRequest;
import bi.cefore.rusi.tresorerie.dto.response.OrdrePaiementResponse;
import bi.cefore.rusi.tresorerie.entity.OrdrePaiement;
import bi.cefore.rusi.tresorerie.mapper.OrdrePaiementMapper;
import bi.cefore.rusi.tresorerie.repository.OrdrePaiementRepository;
import bi.cefore.rusi.tresorerie.service.OrdrePaiementService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de ordres paiement (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class OrdrePaiementServiceImpl extends AbstractCrudService<OrdrePaiement, OrdrePaiementRequest, OrdrePaiementResponse> implements OrdrePaiementService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("ordres_paiement", "tresorerie", "ORDRES_PAIEMENT")
            .entite("entiteId")
            .exercice("exerciceBudgetaireId", false)
            .search("numeroOrdre", "objet", "referencePaiement", "statut")
            .field("entiteId", FieldType.LONG)
            .field("exerciceBudgetaireId", FieldType.LONG)
            .field("liquidationId", FieldType.LONG)
            .field("ordonnancementId", FieldType.LONG)
            .field("tiersBeneficiaireId", FieldType.LONG)
            .field("compteBancaireId", FieldType.LONG)
            .field("caisseId", FieldType.LONG)
            .field("modePaiementId", FieldType.LONG)
            .field("numeroOrdre", FieldType.STRING)
            .field("dateOrdre", FieldType.DATE)
            .field("objet", FieldType.STRING)
            .field("montant", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("referencePaiement", FieldType.STRING)
            .field("dateEcheance", FieldType.DATE)
            .field("statut", FieldType.STRING)
            .field("preparePar", FieldType.LONG)
            .field("autorisePar", FieldType.LONG)
            .field("dateAutorisation", FieldType.DATETIME)
            .field("rejetePar", FieldType.LONG)
            .field("motifRejet", FieldType.STRING)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public OrdrePaiementServiceImpl(OrdrePaiementRepository repository, OrdrePaiementMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
