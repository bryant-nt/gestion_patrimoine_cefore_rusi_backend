// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.service.impl;

import bi.cefore.rusi.ventes.dto.request.CommandeClientRequest;
import bi.cefore.rusi.ventes.dto.response.CommandeClientResponse;
import bi.cefore.rusi.ventes.entity.CommandeClient;
import bi.cefore.rusi.ventes.mapper.CommandeClientMapper;
import bi.cefore.rusi.ventes.repository.CommandeClientRepository;
import bi.cefore.rusi.ventes.service.CommandeClientService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de commandes clients (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class CommandeClientServiceImpl extends AbstractCrudService<CommandeClient, CommandeClientRequest, CommandeClientResponse> implements CommandeClientService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("commandes_clients", "ventes", "COMMANDES_CLIENTS")
            .entite("entiteId")
            .exercice("exerciceBudgetaireId", false)
            .search("numeroCommande", "objet", "adresseLivraison", "statut")
            .field("entiteId", FieldType.LONG)
            .field("exerciceBudgetaireId", FieldType.LONG)
            .field("clientId", FieldType.LONG)
            .field("numeroCommande", FieldType.STRING)
            .field("dateCommande", FieldType.DATE)
            .field("dateLivraisonPrevue", FieldType.DATE)
            .field("objet", FieldType.STRING)
            .field("montantHt", FieldType.DECIMAL)
            .field("montantTaxes", FieldType.DECIMAL)
            .field("montantRemise", FieldType.DECIMAL)
            .field("montantTtc", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("adresseLivraison", FieldType.STRING)
            .field("conditionsPaiement", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("saisiPar", FieldType.LONG)
            .field("validePar", FieldType.LONG)
            .field("dateValidation", FieldType.DATETIME)
            .field("observation", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public CommandeClientServiceImpl(CommandeClientRepository repository, CommandeClientMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
