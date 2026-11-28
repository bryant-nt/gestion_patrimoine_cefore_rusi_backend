// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.service.impl;

import bi.cefore.rusi.achats.dto.request.ContratFournisseurRequest;
import bi.cefore.rusi.achats.dto.response.ContratFournisseurResponse;
import bi.cefore.rusi.achats.entity.ContratFournisseur;
import bi.cefore.rusi.achats.mapper.ContratFournisseurMapper;
import bi.cefore.rusi.achats.repository.ContratFournisseurRepository;
import bi.cefore.rusi.achats.service.ContratFournisseurService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de contrats fournisseurs (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ContratFournisseurServiceImpl extends AbstractCrudService<ContratFournisseur, ContratFournisseurRequest, ContratFournisseurResponse> implements ContratFournisseurService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("contrats_fournisseurs", "achats", "CONTRATS_FOURNISSEURS")
            .entite("entiteId")
            .search("numeroContrat", "objet", "statut")
            .field("entiteId", FieldType.LONG)
            .field("fournisseurId", FieldType.LONG)
            .field("commandeAchatId", FieldType.LONG)
            .field("numeroContrat", FieldType.STRING)
            .field("objet", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("dateSignature", FieldType.DATE)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("montantContrat", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("modalitesPaiement", FieldType.STRING)
            .field("conditionsExecution", FieldType.STRING)
            .field("renouvelable", FieldType.BOOLEAN)
            .field("delaiPreavisJours", FieldType.INTEGER)
            .field("statut", FieldType.STRING)
            .field("responsableSuiviId", FieldType.LONG)
            .field("documentId", FieldType.LONG)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public ContratFournisseurServiceImpl(ContratFournisseurRepository repository, ContratFournisseurMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
