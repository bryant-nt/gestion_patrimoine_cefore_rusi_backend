// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.service.impl;

import bi.cefore.rusi.achats.dto.request.DemandeAchatLigneRequest;
import bi.cefore.rusi.achats.dto.response.DemandeAchatLigneResponse;
import bi.cefore.rusi.achats.entity.DemandeAchatLigne;
import bi.cefore.rusi.achats.mapper.DemandeAchatLigneMapper;
import bi.cefore.rusi.achats.repository.DemandeAchatLigneRepository;
import bi.cefore.rusi.achats.service.DemandeAchatLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de demandes achat lignes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class DemandeAchatLigneServiceImpl extends AbstractCrudService<DemandeAchatLigne, DemandeAchatLigneRequest, DemandeAchatLigneResponse> implements DemandeAchatLigneService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("demandes_achat_lignes", "achats", "DEMANDES_ACHAT_LIGNES")
            .search("designation")
            .field("demandeAchatId", FieldType.LONG)
            .field("articleId", FieldType.LONG)
            .field("designation", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("quantite", FieldType.DECIMAL)
            .field("uniteMesureId", FieldType.LONG)
            .field("prixUnitaireEstime", FieldType.DECIMAL)
            .field("montantEstime", FieldType.DECIMAL)
            .field("budgetId", FieldType.LONG)
            .field("ligneBudgetaireId", FieldType.LONG)
            .field("projetId", FieldType.LONG)
            .field("observation", FieldType.STRING)
            .field("ordreLigne", FieldType.INTEGER)
            .build();

    public DemandeAchatLigneServiceImpl(DemandeAchatLigneRepository repository, DemandeAchatLigneMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
