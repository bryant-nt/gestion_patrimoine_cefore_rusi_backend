// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.audit.service.impl;

import bi.cefore.rusi.audit.dto.request.ElementCorbeilleRequest;
import bi.cefore.rusi.audit.dto.response.ElementCorbeilleResponse;
import bi.cefore.rusi.audit.entity.ElementCorbeille;
import bi.cefore.rusi.audit.mapper.ElementCorbeilleMapper;
import bi.cefore.rusi.audit.repository.ElementCorbeilleRepository;
import bi.cefore.rusi.audit.service.ElementCorbeilleService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de éléments corbeille (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class ElementCorbeilleServiceImpl extends AbstractCrudService<ElementCorbeille, ElementCorbeilleRequest, ElementCorbeilleResponse> implements ElementCorbeilleService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("elements_corbeille", "audit", "ELEMENTS_CORBEILLE")
            .entite("entiteId")
            .search("module", "tableOrigine", "statut")
            .field("entiteId", FieldType.LONG)
            .field("module", FieldType.STRING)
            .field("tableOrigine", FieldType.STRING)
            .field("enregistrementId", FieldType.LONG)
            .field("donneesArchivees", FieldType.STRING)
            .field("motifSuppression", FieldType.STRING)
            .field("supprimePar", FieldType.LONG)
            .field("dateSuppression", FieldType.DATETIME)
            .field("restaurePar", FieldType.LONG)
            .field("dateRestauration", FieldType.DATETIME)
            .field("statut", FieldType.STRING)
            .field("datePurgePrevue", FieldType.DATETIME)
            .statutGereParLeMetier()
            .statutsVerrouilles()
            .lectureSeule()
            .build();

    public ElementCorbeilleServiceImpl(ElementCorbeilleRepository repository, ElementCorbeilleMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
