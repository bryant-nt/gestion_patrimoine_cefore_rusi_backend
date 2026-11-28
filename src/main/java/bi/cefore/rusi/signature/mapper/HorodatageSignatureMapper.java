// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.signature.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.signature.dto.request.HorodatageSignatureRequest;
import bi.cefore.rusi.signature.dto.response.HorodatageSignatureResponse;
import bi.cefore.rusi.signature.entity.HorodatageSignature;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour horodatages signature.
 */
@Component
public class HorodatageSignatureMapper implements EntityMapper<HorodatageSignature, HorodatageSignatureRequest, HorodatageSignatureResponse> {

    @Override
    public HorodatageSignature toEntity(HorodatageSignatureRequest req) {
        HorodatageSignature e = new HorodatageSignature();
        if (req.getSignatureElectroniqueId() != null) {
            e.setSignatureElectroniqueId(req.getSignatureElectroniqueId());
        }
        if (req.getReferenceHorodatage() != null) {
            e.setReferenceHorodatage(req.getReferenceHorodatage());
        }
        if (req.getDateHeureUtc() != null) {
            e.setDateHeureUtc(req.getDateHeureUtc());
        }
        if (req.getFuseauHoraire() != null) {
            e.setFuseauHoraire(req.getFuseauHoraire());
        }
        if (req.getAutoriteHorodatage() != null) {
            e.setAutoriteHorodatage(req.getAutoriteHorodatage());
        }
        if (req.getEmpreinteDocument() != null) {
            e.setEmpreinteDocument(req.getEmpreinteDocument());
        }
        if (req.getJetonHorodatage() != null) {
            e.setJetonHorodatage(req.getJetonHorodatage());
        }
        if (req.getAlgorithme() != null) {
            e.setAlgorithme(req.getAlgorithme());
        }
        if (req.getStatutValidation() != null) {
            e.setStatutValidation(req.getStatutValidation());
        }
        if (req.getDateVerification() != null) {
            e.setDateVerification(req.getDateVerification());
        }
        return e;
    }

    @Override
    public void updateEntity(HorodatageSignature e, HorodatageSignatureRequest req) {
        if (req.getSignatureElectroniqueId() != null) {
            e.setSignatureElectroniqueId(req.getSignatureElectroniqueId());
        }
        if (req.getReferenceHorodatage() != null) {
            e.setReferenceHorodatage(req.getReferenceHorodatage());
        }
        if (req.getDateHeureUtc() != null) {
            e.setDateHeureUtc(req.getDateHeureUtc());
        }
        if (req.getFuseauHoraire() != null) {
            e.setFuseauHoraire(req.getFuseauHoraire());
        }
        e.setAutoriteHorodatage(req.getAutoriteHorodatage());
        e.setEmpreinteDocument(req.getEmpreinteDocument());
        e.setJetonHorodatage(req.getJetonHorodatage());
        e.setAlgorithme(req.getAlgorithme());
        if (req.getStatutValidation() != null) {
            e.setStatutValidation(req.getStatutValidation());
        }
        e.setDateVerification(req.getDateVerification());
    }

    @Override
    public HorodatageSignatureResponse toResponse(HorodatageSignature e) {
        HorodatageSignatureResponse r = new HorodatageSignatureResponse();
        r.setId(e.getId());
        r.setSignatureElectroniqueId(e.getSignatureElectroniqueId());
        r.setReferenceHorodatage(e.getReferenceHorodatage());
        r.setDateHeureUtc(e.getDateHeureUtc());
        r.setFuseauHoraire(e.getFuseauHoraire());
        r.setAutoriteHorodatage(e.getAutoriteHorodatage());
        r.setEmpreinteDocument(e.getEmpreinteDocument());
        r.setJetonHorodatage(e.getJetonHorodatage());
        r.setAlgorithme(e.getAlgorithme());
        r.setStatutValidation(e.getStatutValidation());
        r.setDateVerification(e.getDateVerification());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(HorodatageSignature e) {
        return new OptionResponse(e.getId(), null, e.getReferenceHorodatage());
    }

    @Override
    public void applyDefaults(HorodatageSignature e, AutoFillContext ctx) {
        if (e.getDateHeureUtc() == null) {
            e.setDateHeureUtc(LocalDateTime.now());
        }
    }
}
