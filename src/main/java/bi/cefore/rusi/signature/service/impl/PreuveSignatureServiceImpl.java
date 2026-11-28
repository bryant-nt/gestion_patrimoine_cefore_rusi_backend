// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.signature.service.impl;

import bi.cefore.rusi.signature.dto.request.PreuveSignatureRequest;
import bi.cefore.rusi.signature.dto.response.PreuveSignatureResponse;
import bi.cefore.rusi.signature.entity.PreuveSignature;
import bi.cefore.rusi.signature.mapper.PreuveSignatureMapper;
import bi.cefore.rusi.signature.repository.PreuveSignatureRepository;
import bi.cefore.rusi.signature.service.PreuveSignatureService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de preuves signature (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class PreuveSignatureServiceImpl extends AbstractCrudService<PreuveSignature, PreuveSignatureRequest, PreuveSignatureResponse> implements PreuveSignatureService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("preuves_signature", "signature", "PREUVES_SIGNATURE")
            .search("typePreuve", "referencePreuve", "cheminStockage", "empreinteSha256", "prestataire")
            .field("signatureElectroniqueId", FieldType.LONG)
            .field("typePreuve", FieldType.STRING)
            .field("referencePreuve", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("cheminStockage", FieldType.STRING)
            .field("empreinteSha256", FieldType.STRING)
            .field("donneesValidation", FieldType.STRING)
            .field("dateGeneration", FieldType.DATETIME)
            .field("prestataire", FieldType.STRING)
            .build();

    public PreuveSignatureServiceImpl(PreuveSignatureRepository repository, PreuveSignatureMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
