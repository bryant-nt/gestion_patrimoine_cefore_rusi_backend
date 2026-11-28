// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.service.impl;

import bi.cefore.rusi.ventes.dto.request.EncaissementClientRequest;
import bi.cefore.rusi.ventes.dto.response.EncaissementClientResponse;
import bi.cefore.rusi.ventes.entity.EncaissementClient;
import bi.cefore.rusi.ventes.mapper.EncaissementClientMapper;
import bi.cefore.rusi.ventes.repository.EncaissementClientRepository;
import bi.cefore.rusi.ventes.service.EncaissementClientService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de encaissements clients (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class EncaissementClientServiceImpl extends AbstractCrudService<EncaissementClient, EncaissementClientRequest, EncaissementClientResponse> implements EncaissementClientService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("encaissements_clients", "ventes", "ENCAISSEMENTS_CLIENTS")
            .entite("entiteId")
            .exercice("exerciceComptableId", true)
            .search("numeroEncaissement", "referencePaiement", "statut")
            .field("entiteId", FieldType.LONG)
            .field("exerciceComptableId", FieldType.LONG)
            .field("clientId", FieldType.LONG)
            .field("factureClientId", FieldType.LONG)
            .field("paiementId", FieldType.LONG)
            .field("numeroEncaissement", FieldType.STRING)
            .field("dateEncaissement", FieldType.DATETIME)
            .field("montant", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("modePaiementId", FieldType.LONG)
            .field("compteBancaireId", FieldType.LONG)
            .field("caisseId", FieldType.LONG)
            .field("referencePaiement", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("recuPar", FieldType.LONG)
            .field("confirmePar", FieldType.LONG)
            .field("dateConfirmation", FieldType.DATETIME)
            .field("pieceComptableId", FieldType.LONG)
            .field("observation", FieldType.STRING)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public EncaissementClientServiceImpl(EncaissementClientRepository repository, EncaissementClientMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
