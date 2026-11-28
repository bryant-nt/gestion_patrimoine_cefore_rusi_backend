// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.service.impl;

import bi.cefore.rusi.ventes.dto.request.FactureClientRequest;
import bi.cefore.rusi.ventes.dto.response.FactureClientResponse;
import bi.cefore.rusi.ventes.entity.FactureClient;
import bi.cefore.rusi.ventes.mapper.FactureClientMapper;
import bi.cefore.rusi.ventes.repository.FactureClientRepository;
import bi.cefore.rusi.ventes.service.FactureClientService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de factures clients (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class FactureClientServiceImpl extends AbstractCrudService<FactureClient, FactureClientRequest, FactureClientResponse> implements FactureClientService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("factures_clients", "ventes", "FACTURES_CLIENTS")
            .entite("entiteId")
            .exercice("exerciceComptableId", true)
            .exercice("exerciceBudgetaireId", false)
            .search("numeroFacture", "referenceExterne", "fichierFacture", "statut")
            .field("entiteId", FieldType.LONG)
            .field("exerciceComptableId", FieldType.LONG)
            .field("exerciceBudgetaireId", FieldType.LONG)
            .field("clientId", FieldType.LONG)
            .field("commandeClientId", FieldType.LONG)
            .field("numeroFacture", FieldType.STRING)
            .field("dateFacture", FieldType.DATE)
            .field("dateEcheance", FieldType.DATE)
            .field("montantHt", FieldType.DECIMAL)
            .field("montantTaxes", FieldType.DECIMAL)
            .field("montantRemise", FieldType.DECIMAL)
            .field("montantTtc", FieldType.DECIMAL)
            .field("montantEncaisse", FieldType.DECIMAL)
            .field("montantRestant", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("referenceExterne", FieldType.STRING)
            .field("fichierFacture", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("emisPar", FieldType.LONG)
            .field("validePar", FieldType.LONG)
            .field("dateValidation", FieldType.DATETIME)
            .field("observation", FieldType.STRING)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public FactureClientServiceImpl(FactureClientRepository repository, FactureClientMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
