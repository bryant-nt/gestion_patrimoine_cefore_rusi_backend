// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.service.impl;

import bi.cefore.rusi.achats.dto.request.FactureFournisseurLigneRequest;
import bi.cefore.rusi.achats.dto.response.FactureFournisseurLigneResponse;
import bi.cefore.rusi.achats.entity.FactureFournisseurLigne;
import bi.cefore.rusi.achats.mapper.FactureFournisseurLigneMapper;
import bi.cefore.rusi.achats.repository.FactureFournisseurLigneRepository;
import bi.cefore.rusi.achats.service.FactureFournisseurLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de factures fournisseurs lignes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class FactureFournisseurLigneServiceImpl extends AbstractCrudService<FactureFournisseurLigne, FactureFournisseurLigneRequest, FactureFournisseurLigneResponse> implements FactureFournisseurLigneService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("factures_fournisseurs_lignes", "achats", "FACTURES_FOURNISSEURS_LIGNES")
            .search("designation")
            .field("factureFournisseurId", FieldType.LONG)
            .field("commandeAchatLigneId", FieldType.LONG)
            .field("receptionLigneId", FieldType.LONG)
            .field("articleId", FieldType.LONG)
            .field("designation", FieldType.STRING)
            .field("quantite", FieldType.DECIMAL)
            .field("uniteMesureId", FieldType.LONG)
            .field("prixUnitaire", FieldType.DECIMAL)
            .field("tauxTaxe", FieldType.DECIMAL)
            .field("montantHt", FieldType.DECIMAL)
            .field("montantTaxe", FieldType.DECIMAL)
            .field("montantTtc", FieldType.DECIMAL)
            .field("ligneBudgetaireId", FieldType.LONG)
            .field("projetId", FieldType.LONG)
            .field("compteComptableId", FieldType.LONG)
            .field("observation", FieldType.STRING)
            .field("ordreLigne", FieldType.INTEGER)
            .build();

    public FactureFournisseurLigneServiceImpl(FactureFournisseurLigneRepository repository, FactureFournisseurLigneMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
