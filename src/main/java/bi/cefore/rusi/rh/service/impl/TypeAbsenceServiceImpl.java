// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.service.impl;

import bi.cefore.rusi.rh.dto.request.TypeAbsenceRequest;
import bi.cefore.rusi.rh.dto.response.TypeAbsenceResponse;
import bi.cefore.rusi.rh.entity.TypeAbsence;
import bi.cefore.rusi.rh.mapper.TypeAbsenceMapper;
import bi.cefore.rusi.rh.repository.TypeAbsenceRepository;
import bi.cefore.rusi.rh.service.TypeAbsenceService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de types absences (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class TypeAbsenceServiceImpl extends AbstractCrudService<TypeAbsence, TypeAbsenceRequest, TypeAbsenceResponse> implements TypeAbsenceService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("types_absences", "rh", "TYPES_ABSENCES")
            .entite("entiteId")
            .search("code", "libelle")
            .field("entiteId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("justificatifObligatoire", FieldType.BOOLEAN)
            .field("impactePaie", FieldType.BOOLEAN)
            .field("estRemuneree", FieldType.BOOLEAN)
            .field("estActif", FieldType.BOOLEAN)
            .sensible()
            .build();

    public TypeAbsenceServiceImpl(TypeAbsenceRepository repository, TypeAbsenceMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
