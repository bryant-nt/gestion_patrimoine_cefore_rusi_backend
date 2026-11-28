// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.service.impl;

import bi.cefore.rusi.achats.dto.request.CommandeAchatRequest;
import bi.cefore.rusi.achats.dto.response.CommandeAchatResponse;
import bi.cefore.rusi.achats.entity.CommandeAchat;
import bi.cefore.rusi.achats.mapper.CommandeAchatMapper;
import bi.cefore.rusi.achats.repository.CommandeAchatRepository;
import bi.cefore.rusi.achats.service.CommandeAchatService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de commandes achat (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class CommandeAchatServiceImpl extends AbstractCrudService<CommandeAchat, CommandeAchatRequest, CommandeAchatResponse> implements CommandeAchatService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("commandes_achat", "achats", "COMMANDES_ACHAT")
            .entite("entiteId")
            .exercice("exerciceBudgetaireId", false)
            .search("numeroCommande", "objet", "statut")
            .field("entiteId", FieldType.LONG)
            .field("exerciceBudgetaireId", FieldType.LONG)
            .field("demandeAchatId", FieldType.LONG)
            .field("consultationId", FieldType.LONG)
            .field("offreFournisseurId", FieldType.LONG)
            .field("fournisseurId", FieldType.LONG)
            .field("numeroCommande", FieldType.STRING)
            .field("dateCommande", FieldType.DATE)
            .field("objet", FieldType.STRING)
            .field("montantHt", FieldType.DECIMAL)
            .field("montantTaxes", FieldType.DECIMAL)
            .field("montantTtc", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("dateLivraisonPrevue", FieldType.DATE)
            .field("adresseLivraison", FieldType.STRING)
            .field("conditionsPaiement", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("preparePar", FieldType.LONG)
            .field("approuvePar", FieldType.LONG)
            .field("dateApprobation", FieldType.DATETIME)
            .field("dateEnvoiFournisseur", FieldType.DATETIME)
            .field("motifAnnulation", FieldType.STRING)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public CommandeAchatServiceImpl(CommandeAchatRepository repository, CommandeAchatMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
