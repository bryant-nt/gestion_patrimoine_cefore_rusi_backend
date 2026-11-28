// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.service.impl;

import bi.cefore.rusi.patrimoine.dto.request.InventairePhysiqueRequest;
import bi.cefore.rusi.patrimoine.dto.response.InventairePhysiqueResponse;
import bi.cefore.rusi.patrimoine.entity.InventairePhysique;
import bi.cefore.rusi.patrimoine.mapper.InventairePhysiqueMapper;
import bi.cefore.rusi.patrimoine.repository.InventairePhysiqueRepository;
import bi.cefore.rusi.patrimoine.service.InventairePhysiqueService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de inventaires physiques (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class InventairePhysiqueServiceImpl extends AbstractCrudService<InventairePhysique, InventairePhysiqueRequest, InventairePhysiqueResponse> implements InventairePhysiqueService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("inventaires_physiques", "patrimoine", "INVENTAIRES_PHYSIQUES")
            .entite("entiteId")
            .exercice("exerciceComptableId", true)
            .search("numeroInventaire", "libelle", "typeInventaire", "statut")
            .field("entiteId", FieldType.LONG)
            .field("exerciceComptableId", FieldType.LONG)
            .field("numeroInventaire", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("typeInventaire", FieldType.STRING)
            .field("dateDebut", FieldType.DATE)
            .field("dateFin", FieldType.DATE)
            .field("dateReference", FieldType.DATE)
            .field("responsableId", FieldType.LONG)
            .field("controleurId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .field("totalBiensTheoriques", FieldType.INTEGER)
            .field("totalBiensConstates", FieldType.INTEGER)
            .field("totalBiensAbsents", FieldType.INTEGER)
            .field("observation", FieldType.STRING)
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public InventairePhysiqueServiceImpl(InventairePhysiqueRepository repository, InventairePhysiqueMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
