// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.service.impl;

import bi.cefore.rusi.achats.dto.request.OffreFournisseurRequest;
import bi.cefore.rusi.achats.dto.response.OffreFournisseurResponse;
import bi.cefore.rusi.achats.entity.OffreFournisseur;
import bi.cefore.rusi.achats.mapper.OffreFournisseurMapper;
import bi.cefore.rusi.achats.repository.OffreFournisseurRepository;
import bi.cefore.rusi.achats.service.OffreFournisseurService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de offres fournisseurs (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class OffreFournisseurServiceImpl extends AbstractCrudService<OffreFournisseur, OffreFournisseurRequest, OffreFournisseurResponse> implements OffreFournisseurService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("offres_fournisseurs", "achats", "OFFRES_FOURNISSEURS")
            .search("numeroOffre", "statut")
            .field("consultationId", FieldType.LONG)
            .field("fournisseurId", FieldType.LONG)
            .field("numeroOffre", FieldType.STRING)
            .field("dateOffre", FieldType.DATE)
            .field("dateReception", FieldType.DATETIME)
            .field("montantHt", FieldType.DECIMAL)
            .field("montantTaxes", FieldType.DECIMAL)
            .field("montantTtc", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("delaiLivraison", FieldType.INTEGER)
            .field("dureeValidite", FieldType.INTEGER)
            .field("conditionsPaiement", FieldType.STRING)
            .field("descriptionTechnique", FieldType.STRING)
            .field("noteTechnique", FieldType.DECIMAL)
            .field("noteFinanciere", FieldType.DECIMAL)
            .field("noteFinale", FieldType.DECIMAL)
            .field("rangClassement", FieldType.INTEGER)
            .field("statut", FieldType.STRING)
            .field("motifRejet", FieldType.STRING)
            .field("documentId", FieldType.LONG)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public OffreFournisseurServiceImpl(OffreFournisseurRepository repository, OffreFournisseurMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
