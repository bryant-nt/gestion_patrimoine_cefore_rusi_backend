// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.signature.service.impl;

import bi.cefore.rusi.signature.dto.request.SignataireRequest;
import bi.cefore.rusi.signature.dto.response.SignataireResponse;
import bi.cefore.rusi.signature.entity.Signataire;
import bi.cefore.rusi.signature.mapper.SignataireMapper;
import bi.cefore.rusi.signature.repository.SignataireRepository;
import bi.cefore.rusi.signature.service.SignataireService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de signataires (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class SignataireServiceImpl extends AbstractCrudService<Signataire, SignataireRequest, SignataireResponse> implements SignataireService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("signataires", "signature", "SIGNATAIRES")
            .entite("entiteId")
            .search("fonctionSignataire", "niveauAutorisation", "identifiantCertificat", "prestataireCertificat")
            .field("entiteId", FieldType.LONG)
            .field("utilisateurId", FieldType.LONG)
            .field("circuitSignatureId", FieldType.LONG)
            .field("fonctionSignataire", FieldType.STRING)
            .field("niveauAutorisation", FieldType.STRING)
            .field("identifiantCertificat", FieldType.STRING)
            .field("prestataireCertificat", FieldType.STRING)
            .field("dateDebutValidite", FieldType.DATE)
            .field("dateFinValidite", FieldType.DATE)
            .field("estActif", FieldType.BOOLEAN)
            .field("autorisePar", FieldType.LONG)
            .build();

    public SignataireServiceImpl(SignataireRepository repository, SignataireMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
