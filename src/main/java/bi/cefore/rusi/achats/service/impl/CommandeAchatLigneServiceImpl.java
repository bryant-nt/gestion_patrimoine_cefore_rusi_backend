// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.service.impl;

import bi.cefore.rusi.achats.dto.request.CommandeAchatLigneRequest;
import bi.cefore.rusi.achats.dto.response.CommandeAchatLigneResponse;
import bi.cefore.rusi.achats.entity.CommandeAchatLigne;
import bi.cefore.rusi.achats.mapper.CommandeAchatLigneMapper;
import bi.cefore.rusi.achats.repository.CommandeAchatLigneRepository;
import bi.cefore.rusi.achats.service.CommandeAchatLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de commandes achat lignes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class CommandeAchatLigneServiceImpl extends AbstractCrudService<CommandeAchatLigne, CommandeAchatLigneRequest, CommandeAchatLigneResponse> implements CommandeAchatLigneService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("commandes_achat_lignes", "achats", "COMMANDES_ACHAT_LIGNES")
            .search("designation")
            .field("commandeAchatId", FieldType.LONG)
            .field("articleId", FieldType.LONG)
            .field("designation", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("quantiteCommandee", FieldType.DECIMAL)
            .field("uniteMesureId", FieldType.LONG)
            .field("prixUnitaire", FieldType.DECIMAL)
            .field("tauxTaxe", FieldType.DECIMAL)
            .field("montantHt", FieldType.DECIMAL)
            .field("montantTaxe", FieldType.DECIMAL)
            .field("montantTtc", FieldType.DECIMAL)
            .field("quantiteRecue", FieldType.DECIMAL)
            .field("quantiteFacturee", FieldType.DECIMAL)
            .field("ligneBudgetaireId", FieldType.LONG)
            .field("projetId", FieldType.LONG)
            .field("ordreLigne", FieldType.INTEGER)
            .build();

    public CommandeAchatLigneServiceImpl(CommandeAchatLigneRepository repository, CommandeAchatLigneMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
