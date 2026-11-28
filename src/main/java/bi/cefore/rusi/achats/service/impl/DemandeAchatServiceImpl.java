// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.service.impl;

import bi.cefore.rusi.achats.dto.request.DemandeAchatRequest;
import bi.cefore.rusi.achats.dto.response.DemandeAchatResponse;
import bi.cefore.rusi.achats.entity.DemandeAchat;
import bi.cefore.rusi.achats.mapper.DemandeAchatMapper;
import bi.cefore.rusi.achats.repository.DemandeAchatRepository;
import bi.cefore.rusi.achats.service.DemandeAchatService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de demandes achat (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class DemandeAchatServiceImpl extends AbstractCrudService<DemandeAchat, DemandeAchatRequest, DemandeAchatResponse> implements DemandeAchatService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("demandes_achat", "achats", "DEMANDES_ACHAT")
            .entite("entiteId")
            .exercice("exerciceBudgetaireId", false)
            .search("numeroDemande", "objet", "priorite", "statut")
            .field("entiteId", FieldType.LONG)
            .field("exerciceBudgetaireId", FieldType.LONG)
            .field("serviceId", FieldType.LONG)
            .field("demandeurId", FieldType.LONG)
            .field("numeroDemande", FieldType.STRING)
            .field("dateDemande", FieldType.DATE)
            .field("objet", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("motifAchat", FieldType.STRING)
            .field("priorite", FieldType.STRING)
            .field("montantEstime", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("dateBesoin", FieldType.DATE)
            .field("statut", FieldType.STRING)
            .field("soumisPar", FieldType.LONG)
            .field("dateSoumission", FieldType.DATETIME)
            .field("approuvePar", FieldType.LONG)
            .field("dateApprobation", FieldType.DATETIME)
            .field("motifRejet", FieldType.STRING)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public DemandeAchatServiceImpl(DemandeAchatRepository repository, DemandeAchatMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
