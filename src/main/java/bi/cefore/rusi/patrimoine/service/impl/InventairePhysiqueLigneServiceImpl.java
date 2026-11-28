// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.service.impl;

import bi.cefore.rusi.patrimoine.dto.request.InventairePhysiqueLigneRequest;
import bi.cefore.rusi.patrimoine.dto.response.InventairePhysiqueLigneResponse;
import bi.cefore.rusi.patrimoine.entity.InventairePhysiqueLigne;
import bi.cefore.rusi.patrimoine.mapper.InventairePhysiqueLigneMapper;
import bi.cefore.rusi.patrimoine.repository.InventairePhysiqueLigneRepository;
import bi.cefore.rusi.patrimoine.service.InventairePhysiqueLigneService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de inventaires physiques lignes (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class InventairePhysiqueLigneServiceImpl extends AbstractCrudService<InventairePhysiqueLigne, InventairePhysiqueLigneRequest, InventairePhysiqueLigneResponse> implements InventairePhysiqueLigneService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("inventaires_physiques_lignes", "patrimoine", "INVENTAIRES_PHYSIQUES_LIGNES")
            .search("lieuTheorique", "lieuConstate", "etatTheorique", "etatConstate", "numeroSerieConstate")
            .field("inventairePhysiqueId", FieldType.LONG)
            .field("immobilisationId", FieldType.LONG)
            .field("serviceId", FieldType.LONG)
            .field("utilisateurId", FieldType.LONG)
            .field("lieuTheorique", FieldType.STRING)
            .field("lieuConstate", FieldType.STRING)
            .field("etatTheorique", FieldType.STRING)
            .field("etatConstate", FieldType.STRING)
            .field("bienPresent", FieldType.BOOLEAN)
            .field("numeroSerieConstate", FieldType.STRING)
            .field("ecartConstate", FieldType.STRING)
            .field("controlePar", FieldType.LONG)
            .field("dateControle", FieldType.DATETIME)
            .field("observation", FieldType.STRING)
            .build();

    public InventairePhysiqueLigneServiceImpl(InventairePhysiqueLigneRepository repository, InventairePhysiqueLigneMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
