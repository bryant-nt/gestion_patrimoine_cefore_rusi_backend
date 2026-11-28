// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.service.impl;

import bi.cefore.rusi.ventes.dto.request.CommandeClientLigneRequest;
import bi.cefore.rusi.ventes.dto.response.CommandeClientLigneResponse;
import bi.cefore.rusi.ventes.entity.CommandeClientLigne;
import bi.cefore.rusi.ventes.mapper.CommandeClientLigneMapper;
import bi.cefore.rusi.ventes.repository.CommandeClientLigneRepository;
import bi.cefore.rusi.ventes.service.CommandeClientLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de commandes clients lignes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class CommandeClientLigneServiceImpl extends AbstractCrudService<CommandeClientLigne, CommandeClientLigneRequest, CommandeClientLigneResponse> implements CommandeClientLigneService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("commandes_clients_lignes", "ventes", "COMMANDES_CLIENTS_LIGNES")
            .search("designation")
            .field("commandeClientId", FieldType.LONG)
            .field("articleVenduId", FieldType.LONG)
            .field("catalogueServiceId", FieldType.LONG)
            .field("designation", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("quantite", FieldType.DECIMAL)
            .field("uniteMesureId", FieldType.LONG)
            .field("prixUnitaire", FieldType.DECIMAL)
            .field("remise", FieldType.DECIMAL)
            .field("tauxTaxe", FieldType.DECIMAL)
            .field("montantHt", FieldType.DECIMAL)
            .field("montantTaxe", FieldType.DECIMAL)
            .field("montantTtc", FieldType.DECIMAL)
            .field("quantiteLivree", FieldType.DECIMAL)
            .field("observation", FieldType.STRING)
            .build();

    public CommandeClientLigneServiceImpl(CommandeClientLigneRepository repository, CommandeClientLigneMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
