// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.service.impl;

import bi.cefore.rusi.rh.dto.request.DocumentPersonnelRequest;
import bi.cefore.rusi.rh.dto.response.DocumentPersonnelResponse;
import bi.cefore.rusi.rh.entity.DocumentPersonnel;
import bi.cefore.rusi.rh.mapper.DocumentPersonnelMapper;
import bi.cefore.rusi.rh.repository.DocumentPersonnelRepository;
import bi.cefore.rusi.rh.service.DocumentPersonnelService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de documents personnel (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class DocumentPersonnelServiceImpl extends AbstractCrudService<DocumentPersonnel, DocumentPersonnelRequest, DocumentPersonnelResponse> implements DocumentPersonnelService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("documents_personnel", "rh", "DOCUMENTS_PERSONNEL")
            .entite("entiteId")
            .search("categorieDocument", "typeDocument", "numeroDocument", "libelle", "cheminFichier", "nomFichier", "typeMime", "empreinteFichier")
            .field("entiteId", FieldType.LONG)
            .field("employeId", FieldType.LONG)
            .field("categorieDocument", FieldType.STRING)
            .field("typeDocument", FieldType.STRING)
            .field("numeroDocument", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("dateDocument", FieldType.DATE)
            .field("dateExpiration", FieldType.DATE)
            .field("cheminFichier", FieldType.STRING)
            .field("nomFichier", FieldType.STRING)
            .field("typeMime", FieldType.STRING)
            .field("tailleFichier", FieldType.LONG)
            .field("empreinteFichier", FieldType.STRING)
            .field("confidentialite", FieldType.STRING)
            .field("ajoutePar", FieldType.LONG)
            .field("dateAjout", FieldType.DATETIME)
            .field("observations", FieldType.STRING)
            .sensible()
            .build();

    public DocumentPersonnelServiceImpl(DocumentPersonnelRepository repository, DocumentPersonnelMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
