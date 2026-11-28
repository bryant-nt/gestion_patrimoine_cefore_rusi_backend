// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.service.impl;

import bi.cefore.rusi.rh.dto.request.PointageRequest;
import bi.cefore.rusi.rh.dto.response.PointageResponse;
import bi.cefore.rusi.rh.entity.Pointage;
import bi.cefore.rusi.rh.mapper.PointageMapper;
import bi.cefore.rusi.rh.repository.PointageRepository;
import bi.cefore.rusi.rh.service.PointageService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de pointages (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class PointageServiceImpl extends AbstractCrudService<Pointage, PointageRequest, PointageResponse> implements PointageService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("pointages", "rh", "POINTAGES")
            .entite("entiteId")
            .search("sourcePointage", "appareilReference", "statut")
            .field("entiteId", FieldType.LONG)
            .field("employeId", FieldType.LONG)
            .field("datePointage", FieldType.DATE)
            .field("heureEntree", FieldType.DATETIME)
            .field("heureSortie", FieldType.DATETIME)
            .field("sourcePointage", FieldType.STRING)
            .field("appareilReference", FieldType.STRING)
            .field("retardMinutes", FieldType.INTEGER)
            .field("heuresEffectuees", FieldType.DECIMAL)
            .field("statut", FieldType.STRING)
            .field("commentaire", FieldType.STRING)
            .field("validePar", FieldType.LONG)
            .field("dateValidation", FieldType.DATETIME)
            .statutsVerrouilles()
            .sensible()
            .build();

    public PointageServiceImpl(PointageRepository repository, PointageMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
