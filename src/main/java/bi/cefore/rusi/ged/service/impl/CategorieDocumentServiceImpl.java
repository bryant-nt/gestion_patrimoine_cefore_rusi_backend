// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ged.service.impl;

import bi.cefore.rusi.ged.dto.request.CategorieDocumentRequest;
import bi.cefore.rusi.ged.dto.response.CategorieDocumentResponse;
import bi.cefore.rusi.ged.entity.CategorieDocument;
import bi.cefore.rusi.ged.mapper.CategorieDocumentMapper;
import bi.cefore.rusi.ged.repository.CategorieDocumentRepository;
import bi.cefore.rusi.ged.service.CategorieDocumentService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de catégories documents (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class CategorieDocumentServiceImpl extends AbstractCrudService<CategorieDocument, CategorieDocumentRequest, CategorieDocumentResponse> implements CategorieDocumentService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("categories_documents", "ged", "CATEGORIES_DOCUMENTS")
            .entite("entiteId")
            .search("code", "libelle", "confidentialiteDefaut", "extensionAutorisees")
            .field("entiteId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("categorieParentId", FieldType.LONG)
            .field("dureeConservation", FieldType.INTEGER)
            .field("confidentialiteDefaut", FieldType.STRING)
            .field("extensionAutorisees", FieldType.STRING)
            .field("tailleMaximaleOctets", FieldType.LONG)
            .field("estActive", FieldType.BOOLEAN)
            .build();

    public CategorieDocumentServiceImpl(CategorieDocumentRepository repository, CategorieDocumentMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
