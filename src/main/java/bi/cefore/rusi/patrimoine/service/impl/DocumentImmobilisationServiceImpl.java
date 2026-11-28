// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.service.impl;

import bi.cefore.rusi.patrimoine.dto.request.DocumentImmobilisationRequest;
import bi.cefore.rusi.patrimoine.dto.response.DocumentImmobilisationResponse;
import bi.cefore.rusi.patrimoine.entity.DocumentImmobilisation;
import bi.cefore.rusi.patrimoine.mapper.DocumentImmobilisationMapper;
import bi.cefore.rusi.patrimoine.repository.DocumentImmobilisationRepository;
import bi.cefore.rusi.patrimoine.service.DocumentImmobilisationService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de documents immobilisations (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class DocumentImmobilisationServiceImpl extends AbstractCrudService<DocumentImmobilisation, DocumentImmobilisationRequest, DocumentImmobilisationResponse> implements DocumentImmobilisationService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("documents_immobilisations", "patrimoine", "DOCUMENTS_IMMOBILISATIONS")
            .search("typeDocument", "numeroDocument", "libelle", "cheminFichier", "nomFichier", "formatFichier")
            .field("immobilisationId", FieldType.LONG)
            .field("categorieDocumentId", FieldType.LONG)
            .field("documentId", FieldType.LONG)
            .field("typeDocument", FieldType.STRING)
            .field("numeroDocument", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("dateDocument", FieldType.DATE)
            .field("cheminFichier", FieldType.STRING)
            .field("nomFichier", FieldType.STRING)
            .field("formatFichier", FieldType.STRING)
            .field("tailleFichier", FieldType.LONG)
            .field("ajoutePar", FieldType.LONG)
            .field("dateAjout", FieldType.DATETIME)
            .field("observation", FieldType.STRING)
            .build();

    public DocumentImmobilisationServiceImpl(DocumentImmobilisationRepository repository, DocumentImmobilisationMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
