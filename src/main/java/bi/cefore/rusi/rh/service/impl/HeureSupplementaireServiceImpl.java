// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.service.impl;

import bi.cefore.rusi.rh.dto.request.HeureSupplementaireRequest;
import bi.cefore.rusi.rh.dto.response.HeureSupplementaireResponse;
import bi.cefore.rusi.rh.entity.HeureSupplementaire;
import bi.cefore.rusi.rh.mapper.HeureSupplementaireMapper;
import bi.cefore.rusi.rh.repository.HeureSupplementaireRepository;
import bi.cefore.rusi.rh.service.HeureSupplementaireService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de heures supplémentaires (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class HeureSupplementaireServiceImpl extends AbstractCrudService<HeureSupplementaire, HeureSupplementaireRequest, HeureSupplementaireResponse> implements HeureSupplementaireService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("heures_supplementaires", "rh", "HEURES_SUPPLEMENTAIRES")
            .entite("entiteId")
            .search("referenceAutorisation", "statut")
            .field("entiteId", FieldType.LONG)
            .field("employeId", FieldType.LONG)
            .field("dateTravail", FieldType.DATE)
            .field("heureDebut", FieldType.TIME)
            .field("heureFin", FieldType.TIME)
            .field("nombreHeures", FieldType.DECIMAL)
            .field("tauxMajoration", FieldType.DECIMAL)
            .field("motif", FieldType.STRING)
            .field("referenceAutorisation", FieldType.STRING)
            .field("montantEstime", FieldType.DECIMAL)
            .field("deviseId", FieldType.LONG)
            .field("statut", FieldType.STRING)
            .field("autorisePar", FieldType.LONG)
            .field("validePar", FieldType.LONG)
            .statutsVerrouilles("APPROUVEE", "PAYEE")
            .sensible()
            .build();

    public HeureSupplementaireServiceImpl(HeureSupplementaireRepository repository, HeureSupplementaireMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
