// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.signature.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.shared.util.JsonUtils;
import bi.cefore.rusi.signature.dto.request.PreuveSignatureRequest;
import bi.cefore.rusi.signature.dto.response.PreuveSignatureResponse;
import bi.cefore.rusi.signature.entity.PreuveSignature;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour preuves signature.
 */
@Component
public class PreuveSignatureMapper implements EntityMapper<PreuveSignature, PreuveSignatureRequest, PreuveSignatureResponse> {

    @Override
    public PreuveSignature toEntity(PreuveSignatureRequest req) {
        PreuveSignature e = new PreuveSignature();
        if (req.getSignatureElectroniqueId() != null) {
            e.setSignatureElectroniqueId(req.getSignatureElectroniqueId());
        }
        if (req.getTypePreuve() != null) {
            e.setTypePreuve(req.getTypePreuve());
        }
        if (req.getReferencePreuve() != null) {
            e.setReferencePreuve(req.getReferencePreuve());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getCheminStockage() != null) {
            e.setCheminStockage(req.getCheminStockage());
        }
        if (req.getEmpreinteSha256() != null) {
            e.setEmpreinteSha256(req.getEmpreinteSha256());
        }
        if (JsonUtils.normaliser(req.getDonneesValidation()) != null) {
            e.setDonneesValidation(JsonUtils.normaliser(req.getDonneesValidation()));
        }
        if (req.getDateGeneration() != null) {
            e.setDateGeneration(req.getDateGeneration());
        }
        if (req.getPrestataire() != null) {
            e.setPrestataire(req.getPrestataire());
        }
        return e;
    }

    @Override
    public void updateEntity(PreuveSignature e, PreuveSignatureRequest req) {
        if (req.getSignatureElectroniqueId() != null) {
            e.setSignatureElectroniqueId(req.getSignatureElectroniqueId());
        }
        if (req.getTypePreuve() != null) {
            e.setTypePreuve(req.getTypePreuve());
        }
        e.setReferencePreuve(req.getReferencePreuve());
        e.setDescription(req.getDescription());
        e.setCheminStockage(req.getCheminStockage());
        e.setEmpreinteSha256(req.getEmpreinteSha256());
        e.setDonneesValidation(JsonUtils.normaliser(req.getDonneesValidation()));
        if (req.getDateGeneration() != null) {
            e.setDateGeneration(req.getDateGeneration());
        }
        e.setPrestataire(req.getPrestataire());
    }

    @Override
    public PreuveSignatureResponse toResponse(PreuveSignature e) {
        PreuveSignatureResponse r = new PreuveSignatureResponse();
        r.setId(e.getId());
        r.setSignatureElectroniqueId(e.getSignatureElectroniqueId());
        r.setTypePreuve(e.getTypePreuve());
        r.setReferencePreuve(e.getReferencePreuve());
        r.setDescription(e.getDescription());
        r.setCheminStockage(e.getCheminStockage());
        r.setEmpreinteSha256(e.getEmpreinteSha256());
        r.setDonneesValidation(e.getDonneesValidation());
        r.setDateGeneration(e.getDateGeneration());
        r.setPrestataire(e.getPrestataire());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(PreuveSignature e) {
        return new OptionResponse(e.getId(), null, e.getTypePreuve());
    }

    @Override
    public void applyDefaults(PreuveSignature e, AutoFillContext ctx) {
        if (e.getDateGeneration() == null) {
            e.setDateGeneration(LocalDateTime.now());
        }
    }
}
