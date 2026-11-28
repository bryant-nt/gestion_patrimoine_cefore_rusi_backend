// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ged.service.impl;

import bi.cefore.rusi.ged.dto.request.DocumentLiaisonRequest;
import bi.cefore.rusi.ged.dto.response.DocumentLiaisonResponse;
import bi.cefore.rusi.ged.entity.DocumentLiaison;
import bi.cefore.rusi.ged.mapper.DocumentLiaisonMapper;
import bi.cefore.rusi.ged.repository.DocumentLiaisonRepository;
import bi.cefore.rusi.ged.service.DocumentLiaisonService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de documents liaisons (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class DocumentLiaisonServiceImpl extends AbstractCrudService<DocumentLiaison, DocumentLiaisonRequest, DocumentLiaisonResponse> implements DocumentLiaisonService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("documents_liaisons", "ged", "DOCUMENTS_LIAISONS")
            .search("moduleSource", "tableSource", "typeLiaison")
            .field("documentId", FieldType.LONG)
            .field("moduleSource", FieldType.STRING)
            .field("tableSource", FieldType.STRING)
            .field("enregistrementId", FieldType.LONG)
            .field("typeLiaison", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("liePar", FieldType.LONG)
            .build();

    public DocumentLiaisonServiceImpl(DocumentLiaisonRepository repository, DocumentLiaisonMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
