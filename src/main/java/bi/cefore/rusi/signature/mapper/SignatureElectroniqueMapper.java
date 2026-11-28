// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.signature.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.signature.dto.request.SignatureElectroniqueRequest;
import bi.cefore.rusi.signature.dto.response.SignatureElectroniqueResponse;
import bi.cefore.rusi.signature.entity.SignatureElectronique;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour signatures électroniques.
 */
@Component
public class SignatureElectroniqueMapper implements EntityMapper<SignatureElectronique, SignatureElectroniqueRequest, SignatureElectroniqueResponse> {

    @Override
    public SignatureElectronique toEntity(SignatureElectroniqueRequest req) {
        SignatureElectronique e = new SignatureElectronique();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getDocumentId() != null) {
            e.setDocumentId(req.getDocumentId());
        }
        if (req.getDocumentVersionId() != null) {
            e.setDocumentVersionId(req.getDocumentVersionId());
        }
        if (req.getSignataireId() != null) {
            e.setSignataireId(req.getSignataireId());
        }
        if (req.getCircuitSignatureId() != null) {
            e.setCircuitSignatureId(req.getCircuitSignatureId());
        }
        if (req.getReferenceSignature() != null) {
            e.setReferenceSignature(req.getReferenceSignature());
        }
        if (req.getTypeSignature() != null) {
            e.setTypeSignature(req.getTypeSignature());
        }
        if (req.getAlgorithmeSignature() != null) {
            e.setAlgorithmeSignature(req.getAlgorithmeSignature());
        }
        if (req.getEmpreinteDocument() != null) {
            e.setEmpreinteDocument(req.getEmpreinteDocument());
        }
        if (req.getEmpreinteSignature() != null) {
            e.setEmpreinteSignature(req.getEmpreinteSignature());
        }
        if (req.getIdentifiantCertificat() != null) {
            e.setIdentifiantCertificat(req.getIdentifiantCertificat());
        }
        if (req.getPrestataireSignature() != null) {
            e.setPrestataireSignature(req.getPrestataireSignature());
        }
        if (req.getDateDemande() != null) {
            e.setDateDemande(req.getDateDemande());
        }
        if (req.getDateSignature() != null) {
            e.setDateSignature(req.getDateSignature());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getMotifEchec() != null) {
            e.setMotifEchec(req.getMotifEchec());
        }
        if (req.getReferenceExterne() != null) {
            e.setReferenceExterne(req.getReferenceExterne());
        }
        return e;
    }

    @Override
    public void updateEntity(SignatureElectronique e, SignatureElectroniqueRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getDocumentId() != null) {
            e.setDocumentId(req.getDocumentId());
        }
        if (req.getDocumentVersionId() != null) {
            e.setDocumentVersionId(req.getDocumentVersionId());
        }
        if (req.getSignataireId() != null) {
            e.setSignataireId(req.getSignataireId());
        }
        e.setCircuitSignatureId(req.getCircuitSignatureId());
        if (req.getReferenceSignature() != null) {
            e.setReferenceSignature(req.getReferenceSignature());
        }
        if (req.getTypeSignature() != null) {
            e.setTypeSignature(req.getTypeSignature());
        }
        e.setAlgorithmeSignature(req.getAlgorithmeSignature());
        if (req.getEmpreinteDocument() != null) {
            e.setEmpreinteDocument(req.getEmpreinteDocument());
        }
        e.setEmpreinteSignature(req.getEmpreinteSignature());
        e.setIdentifiantCertificat(req.getIdentifiantCertificat());
        e.setPrestataireSignature(req.getPrestataireSignature());
        if (req.getDateDemande() != null) {
            e.setDateDemande(req.getDateDemande());
        }
        e.setDateSignature(req.getDateSignature());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setMotifEchec(req.getMotifEchec());
        e.setReferenceExterne(req.getReferenceExterne());
    }

    @Override
    public SignatureElectroniqueResponse toResponse(SignatureElectronique e) {
        SignatureElectroniqueResponse r = new SignatureElectroniqueResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setDocumentId(e.getDocumentId());
        r.setDocumentVersionId(e.getDocumentVersionId());
        r.setSignataireId(e.getSignataireId());
        r.setCircuitSignatureId(e.getCircuitSignatureId());
        r.setReferenceSignature(e.getReferenceSignature());
        r.setTypeSignature(e.getTypeSignature());
        r.setAlgorithmeSignature(e.getAlgorithmeSignature());
        r.setEmpreinteDocument(e.getEmpreinteDocument());
        r.setEmpreinteSignature(e.getEmpreinteSignature());
        r.setIdentifiantCertificat(e.getIdentifiantCertificat());
        r.setPrestataireSignature(e.getPrestataireSignature());
        r.setDateDemande(e.getDateDemande());
        r.setDateSignature(e.getDateSignature());
        r.setStatut(e.getStatut());
        r.setMotifEchec(e.getMotifEchec());
        r.setReferenceExterne(e.getReferenceExterne());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(SignatureElectronique e) {
        return new OptionResponse(e.getId(), null, e.getReferenceSignature());
    }

    @Override
    public void applyDefaults(SignatureElectronique e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateDemande() == null) {
            e.setDateDemande(LocalDateTime.now());
        }
    }

    @Override
    public String statutOf(SignatureElectronique e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(SignatureElectronique e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "EN_ATTENTE";
    }

    @Override
    public Long entiteOf(SignatureElectronique e) {
        return e.getEntiteId();
    }
}
