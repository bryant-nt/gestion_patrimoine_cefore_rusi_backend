// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.service.impl;

import bi.cefore.rusi.achats.dto.request.DetteFournisseurRequest;
import bi.cefore.rusi.achats.dto.response.DetteFournisseurResponse;
import bi.cefore.rusi.achats.entity.DetteFournisseur;
import bi.cefore.rusi.achats.mapper.DetteFournisseurMapper;
import bi.cefore.rusi.achats.repository.DetteFournisseurRepository;
import bi.cefore.rusi.achats.service.DetteFournisseurService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de dettes fournisseurs (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class DetteFournisseurServiceImpl extends AbstractCrudService<DetteFournisseur, DetteFournisseurRequest, DetteFournisseurResponse> implements DetteFournisseurService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("dettes_fournisseurs", "achats", "DETTES_FOURNISSEURS")
            .entite("entiteId")
            .exercice("exerciceBudgetaireId", false)
            .search("numeroDette", "statut")
            .field("entiteId", FieldType.LONG)
            .field("exerciceBudgetaireId", FieldType.LONG)
            .field("fournisseurId", FieldType.LONG)
            .field("factureFournisseurId", FieldType.LONG)
            .field("numeroDette", FieldType.STRING)
            .field("dateConstatation", FieldType.DATE)
            .field("dateEcheance", FieldType.DATE)
            .field("montantInitial", FieldType.DECIMAL)
            .field("montantRegle", FieldType.DECIMAL)
            .field("montantRestant", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .field("derniereDateReglement", FieldType.DATE)
            .field("observation", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public DetteFournisseurServiceImpl(DetteFournisseurRepository repository, DetteFournisseurMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
