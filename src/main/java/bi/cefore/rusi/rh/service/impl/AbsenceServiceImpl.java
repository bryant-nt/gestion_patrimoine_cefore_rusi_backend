// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.service.impl;

import bi.cefore.rusi.rh.dto.request.AbsenceRequest;
import bi.cefore.rusi.rh.dto.response.AbsenceResponse;
import bi.cefore.rusi.rh.entity.Absence;
import bi.cefore.rusi.rh.mapper.AbsenceMapper;
import bi.cefore.rusi.rh.repository.AbsenceRepository;
import bi.cefore.rusi.rh.service.AbsenceService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de absences (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class AbsenceServiceImpl extends AbstractCrudService<Absence, AbsenceRequest, AbsenceResponse> implements AbsenceService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("absences", "rh", "ABSENCES")
            .entite("entiteId")
            .search("justificatif", "statut")
            .field("entiteId", FieldType.LONG)
            .field("employeId", FieldType.LONG)
            .field("typeAbsenceId", FieldType.LONG)
            .field("dateDebut", FieldType.DATETIME)
            .field("dateFin", FieldType.DATETIME)
            .field("dureeJours", FieldType.DECIMAL)
            .field("dureeHeures", FieldType.DECIMAL)
            .field("motif", FieldType.STRING)
            .field("justificatif", FieldType.STRING)
            .field("statut", FieldType.STRING)
            .field("declarePar", FieldType.LONG)
            .field("validePar", FieldType.LONG)
            .field("dateValidation", FieldType.DATETIME)
            .statutsVerrouilles("APPROUVEE")
            .sensible()
            .build();

    public AbsenceServiceImpl(AbsenceRepository repository, AbsenceMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
