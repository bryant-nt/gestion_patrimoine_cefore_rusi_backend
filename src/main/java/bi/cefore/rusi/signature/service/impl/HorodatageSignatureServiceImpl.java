// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.signature.service.impl;

import bi.cefore.rusi.signature.dto.request.HorodatageSignatureRequest;
import bi.cefore.rusi.signature.dto.response.HorodatageSignatureResponse;
import bi.cefore.rusi.signature.entity.HorodatageSignature;
import bi.cefore.rusi.signature.mapper.HorodatageSignatureMapper;
import bi.cefore.rusi.signature.repository.HorodatageSignatureRepository;
import bi.cefore.rusi.signature.service.HorodatageSignatureService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de horodatages signature (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class HorodatageSignatureServiceImpl extends AbstractCrudService<HorodatageSignature, HorodatageSignatureRequest, HorodatageSignatureResponse> implements HorodatageSignatureService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("horodatages_signature", "signature", "HORODATAGES_SIGNATURE")
            .search("referenceHorodatage", "fuseauHoraire", "autoriteHorodatage", "empreinteDocument", "algorithme", "statutValidation")
            .field("signatureElectroniqueId", FieldType.LONG)
            .field("referenceHorodatage", FieldType.STRING)
            .field("dateHeureUtc", FieldType.DATETIME)
            .field("fuseauHoraire", FieldType.STRING)
            .field("autoriteHorodatage", FieldType.STRING)
            .field("empreinteDocument", FieldType.STRING)
            .field("jetonHorodatage", FieldType.STRING)
            .field("algorithme", FieldType.STRING)
            .field("statutValidation", FieldType.STRING)
            .field("dateVerification", FieldType.DATETIME)
            .build();

    public HorodatageSignatureServiceImpl(HorodatageSignatureRepository repository, HorodatageSignatureMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
