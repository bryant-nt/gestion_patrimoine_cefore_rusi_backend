// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.signature.service.impl;

import bi.cefore.rusi.signature.dto.request.SignatureElectroniqueRequest;
import bi.cefore.rusi.signature.dto.response.SignatureElectroniqueResponse;
import bi.cefore.rusi.signature.entity.SignatureElectronique;
import bi.cefore.rusi.signature.mapper.SignatureElectroniqueMapper;
import bi.cefore.rusi.signature.repository.SignatureElectroniqueRepository;
import bi.cefore.rusi.signature.service.SignatureElectroniqueService;
import bi.cefore.rusi.shared.crud.AbstractCrudService;
import bi.cefore.rusi.shared.crud.CrudSupport;
import bi.cefore.rusi.shared.crud.FieldType;
import bi.cefore.rusi.shared.crud.ResourceDescriptor;
import org.springframework.stereotype.Service;

/**
 * Implémentation du service de signatures électroniques (CRUD sécurisé, audit, corbeille, périmètre).
 */
@Service
public class SignatureElectroniqueServiceImpl extends AbstractCrudService<SignatureElectronique, SignatureElectroniqueRequest, SignatureElectroniqueResponse> implements SignatureElectroniqueService {

    public static final ResourceDescriptor DESCRIPTOR = ResourceDescriptor.builder("signatures_electroniques", "signature", "SIGNATURES_ELECTRONIQUES")
            .entite("entiteId")
            .search("referenceSignature", "typeSignature", "algorithmeSignature", "empreinteDocument", "identifiantCertificat", "prestataireSignature", "statut", "referenceExterne")
            .field("entiteId", FieldType.LONG)
            .field("documentId", FieldType.LONG)
            .field("documentVersionId", FieldType.LONG)
            .field("signataireId", FieldType.LONG)
            .field("circuitSignatureId", FieldType.LONG)
            .field("referenceSignature", FieldType.STRING)
            .field("typeSignature", FieldType.STRING)
            .field("algorithmeSignature", FieldType.STRING)
            .field("empreinteDocument", FieldType.STRING)
            .field("empreinteSignature", FieldType.STRING)
            .field("identifiantCertificat", FieldType.STRING)
            .field("prestataireSignature", FieldType.STRING)
            .field("dateDemande", FieldType.DATETIME)
            .field("dateSignature", FieldType.DATETIME)
            .field("statut", FieldType.STRING)
            .field("motifEchec", FieldType.STRING)
            .field("referenceExterne", FieldType.STRING)
            .statutGereParLeMetier()
            .statutsVerrouilles("COMPTABILISEE", "EXTOURNEE", "ARCHIVEE", "VALIDE", "VALIDEE", "APPROUVE", "APPROUVEE", "PAYE", "PAYEE", "EXECUTE", "EXECUTEE", "CONFIRME", "CONFIRMEE", "CLOTURE", "CLOTUREE", "SIGNE", "SIGNEE", "COMPTABILISE", "RAPPROCHE", "TERMINE", "TERMINEE", "SOLDE", "SOLDEE", "DECLARE", "DECLAREE", "DEPOSEE", "RECEPTIONNEE", "FERMEE")
            .build();

    public SignatureElectroniqueServiceImpl(SignatureElectroniqueRepository repository, SignatureElectroniqueMapper mapper, CrudSupport support) {
        super(repository, mapper, support, DESCRIPTOR);
    }
}
