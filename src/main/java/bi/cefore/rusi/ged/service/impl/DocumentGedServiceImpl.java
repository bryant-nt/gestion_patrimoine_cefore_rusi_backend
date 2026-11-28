// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ged.service.impl;

import bi.cefore.rusi.ged.dto.request.DocumentGedRequest;
import bi.cefore.rusi.ged.dto.response.DocumentGedResponse;
import bi.cefore.rusi.ged.entity.DocumentGed;
import bi.cefore.rusi.ged.mapper.DocumentGedMapper;
import bi.cefore.rusi.ged.repository.DocumentGedRepository;
import bi.cefore.rusi.ged.service.DocumentGedService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de documents (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class DocumentGedServiceImpl extends AbstractCrudService<DocumentGed, DocumentGedRequest, DocumentGedResponse> implements DocumentGedService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("documents", "ged", "DOCUMENTS")
            .entite("entiteId")
            .search("codeDocument", "titre", "nomFichier", "nomFichierStocke", "extension", "typeMime", "cheminStockage", "empreinteSha256")
            .field("entiteId", FieldType.LONG)
            .field("categorieDocumentId", FieldType.LONG)
            .field("codeDocument", FieldType.STRING)
            .field("titre", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("nomFichier", FieldType.STRING)
            .field("nomFichierStocke", FieldType.STRING)
            .field("extension", FieldType.STRING)
            .field("typeMime", FieldType.STRING)
            .field("tailleOctets", FieldType.LONG)
            .field("cheminStockage", FieldType.STRING)
            .field("empreinteSha256", FieldType.STRING)
            .field("numeroDocument", FieldType.STRING)
            .field("dateDocument", FieldType.DATE)
            .field("dateReception", FieldType.DATETIME)
            .field("dateExpiration", FieldType.DATE)
            .field("confidentialite", FieldType.STRING)
            .field("versionCourante", FieldType.INTEGER)
            .field("statut", FieldType.STRING)
            .field("creePar", FieldType.LONG)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public DocumentGedServiceImpl(DocumentGedRepository repository, DocumentGedMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
