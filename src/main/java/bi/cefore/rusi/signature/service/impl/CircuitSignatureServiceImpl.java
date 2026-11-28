// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.signature.service.impl;

import bi.cefore.rusi.signature.dto.request.CircuitSignatureRequest;
import bi.cefore.rusi.signature.dto.response.CircuitSignatureResponse;
import bi.cefore.rusi.signature.entity.CircuitSignature;
import bi.cefore.rusi.signature.mapper.CircuitSignatureMapper;
import bi.cefore.rusi.signature.repository.CircuitSignatureRepository;
import bi.cefore.rusi.signature.service.CircuitSignatureService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de circuits signature (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class CircuitSignatureServiceImpl extends AbstractCrudService<CircuitSignature, CircuitSignatureRequest, CircuitSignatureResponse> implements CircuitSignatureService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("circuits_signature", "signature", "CIRCUITS_SIGNATURE")
            .entite("entiteId")
            .search("code", "libelle", "typeDocument", "modeSignature", "ordreSignature")
            .field("entiteId", FieldType.LONG)
            .field("code", FieldType.STRING)
            .field("libelle", FieldType.STRING)
            .field("description", FieldType.STRING)
            .field("typeDocument", FieldType.STRING)
            .field("modeSignature", FieldType.STRING)
            .field("ordreSignature", FieldType.STRING)
            .field("nombreSignaturesRequises", FieldType.INTEGER)
            .field("estActif", FieldType.BOOLEAN)
            .field("creePar", FieldType.LONG)
            .build();

    public CircuitSignatureServiceImpl(CircuitSignatureRepository repository, CircuitSignatureMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
