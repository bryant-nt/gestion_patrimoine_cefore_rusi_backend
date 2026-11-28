// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.service.impl;

import bi.cefore.rusi.ventes.dto.request.FactureClientLigneRequest;
import bi.cefore.rusi.ventes.dto.response.FactureClientLigneResponse;
import bi.cefore.rusi.ventes.entity.FactureClientLigne;
import bi.cefore.rusi.ventes.mapper.FactureClientLigneMapper;
import bi.cefore.rusi.ventes.repository.FactureClientLigneRepository;
import bi.cefore.rusi.ventes.service.FactureClientLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de factures clients lignes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class FactureClientLigneServiceImpl extends AbstractCrudService<FactureClientLigne, FactureClientLigneRequest, FactureClientLigneResponse> implements FactureClientLigneService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("factures_clients_lignes", "ventes", "FACTURES_CLIENTS_LIGNES")
            .search("designation")
            .field("factureClientId", FieldType.LONG)
            .field("commandeClientLigneId", FieldType.LONG)
            .field("articleVenduId", FieldType.LONG)
            .field("catalogueServiceId", FieldType.LONG)
            .field("designation", FieldType.STRING)
            .field("quantite", FieldType.DECIMAL)
            .field("uniteMesureId", FieldType.LONG)
            .field("prixUnitaire", FieldType.DECIMAL)
            .field("remise", FieldType.DECIMAL)
            .field("tauxTaxe", FieldType.DECIMAL)
            .field("montantHt", FieldType.DECIMAL)
            .field("montantTaxe", FieldType.DECIMAL)
            .field("montantTtc", FieldType.DECIMAL)
            .field("compteComptableId", FieldType.LONG)
            .field("observation", FieldType.STRING)
            .build();

    public FactureClientLigneServiceImpl(FactureClientLigneRepository repository, FactureClientLigneMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
