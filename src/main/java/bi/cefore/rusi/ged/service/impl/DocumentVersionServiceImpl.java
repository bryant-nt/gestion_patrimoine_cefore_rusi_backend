// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ged.service.impl;

import bi.cefore.rusi.ged.dto.request.DocumentVersionRequest;
import bi.cefore.rusi.ged.dto.response.DocumentVersionResponse;
import bi.cefore.rusi.ged.entity.DocumentVersion;
import bi.cefore.rusi.ged.mapper.DocumentVersionMapper;
import bi.cefore.rusi.ged.repository.DocumentVersionRepository;
import bi.cefore.rusi.ged.service.DocumentVersionService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de documents versions (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class DocumentVersionServiceImpl extends AbstractCrudService<DocumentVersion, DocumentVersionRequest, DocumentVersionResponse> implements DocumentVersionService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("documents_versions", "ged", "DOCUMENTS_VERSIONS")
            .search("nomFichier", "nomFichierStocke", "cheminStockage", "extension", "typeMime", "empreinteSha256")
            .field("documentId", FieldType.LONG)
            .field("numeroVersion", FieldType.INTEGER)
            .field("nomFichier", FieldType.STRING)
            .field("nomFichierStocke", FieldType.STRING)
            .field("cheminStockage", FieldType.STRING)
            .field("extension", FieldType.STRING)
            .field("typeMime", FieldType.STRING)
            .field("tailleOctets", FieldType.LONG)
            .field("empreinteSha256", FieldType.STRING)
            .field("motifModification", FieldType.STRING)
            .field("estVersionCourante", FieldType.BOOLEAN)
            .field("ajoutePar", FieldType.LONG)
            .build();

    public DocumentVersionServiceImpl(DocumentVersionRepository repository, DocumentVersionMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
