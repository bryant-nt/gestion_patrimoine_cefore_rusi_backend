// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.mapper;

import bi.cefore.rusi.patrimoine.dto.request.MouvementImmobilisationRequest;
import bi.cefore.rusi.patrimoine.dto.response.MouvementImmobilisationResponse;
import bi.cefore.rusi.patrimoine.entity.MouvementImmobilisation;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour mouvements immobilisations.
 */
@Component
public class MouvementImmobilisationMapper implements EntityMapper<MouvementImmobilisation, MouvementImmobilisationRequest, MouvementImmobilisationResponse> {

    @Override
    public MouvementImmobilisation toEntity(MouvementImmobilisationRequest req) {
        MouvementImmobilisation e = new MouvementImmobilisation();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getImmobilisationId() != null) {
            e.setImmobilisationId(req.getImmobilisationId());
        }
        if (req.getNumeroMouvement() != null) {
            e.setNumeroMouvement(req.getNumeroMouvement());
        }
        if (req.getTypeMouvement() != null) {
            e.setTypeMouvement(req.getTypeMouvement());
        }
        if (req.getDateMouvement() != null) {
            e.setDateMouvement(req.getDateMouvement());
        }
        if (req.getServiceSourceId() != null) {
            e.setServiceSourceId(req.getServiceSourceId());
        }
        if (req.getServiceDestinationId() != null) {
            e.setServiceDestinationId(req.getServiceDestinationId());
        }
        if (req.getUtilisateurSourceId() != null) {
            e.setUtilisateurSourceId(req.getUtilisateurSourceId());
        }
        if (req.getUtilisateurDestinationId() != null) {
            e.setUtilisateurDestinationId(req.getUtilisateurDestinationId());
        }
        if (req.getLieuSource() != null) {
            e.setLieuSource(req.getLieuSource());
        }
        if (req.getLieuDestination() != null) {
            e.setLieuDestination(req.getLieuDestination());
        }
        if (req.getMotif() != null) {
            e.setMotif(req.getMotif());
        }
        if (req.getEffectuePar() != null) {
            e.setEffectuePar(req.getEffectuePar());
        }
        if (req.getValidePar() != null) {
            e.setValidePar(req.getValidePar());
        }
        if (req.getDateValidation() != null) {
            e.setDateValidation(req.getDateValidation());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getDocumentReference() != null) {
            e.setDocumentReference(req.getDocumentReference());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        return e;
    }

    @Override
    public void updateEntity(MouvementImmobilisation e, MouvementImmobilisationRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getImmobilisationId() != null) {
            e.setImmobilisationId(req.getImmobilisationId());
        }
        if (req.getNumeroMouvement() != null) {
            e.setNumeroMouvement(req.getNumeroMouvement());
        }
        if (req.getTypeMouvement() != null) {
            e.setTypeMouvement(req.getTypeMouvement());
        }
        if (req.getDateMouvement() != null) {
            e.setDateMouvement(req.getDateMouvement());
        }
        e.setServiceSourceId(req.getServiceSourceId());
        e.setServiceDestinationId(req.getServiceDestinationId());
        e.setUtilisateurSourceId(req.getUtilisateurSourceId());
        e.setUtilisateurDestinationId(req.getUtilisateurDestinationId());
        e.setLieuSource(req.getLieuSource());
        e.setLieuDestination(req.getLieuDestination());
        e.setMotif(req.getMotif());
        if (req.getEffectuePar() != null) {
            e.setEffectuePar(req.getEffectuePar());
        }
        e.setValidePar(req.getValidePar());
        e.setDateValidation(req.getDateValidation());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setDocumentReference(req.getDocumentReference());
        e.setObservation(req.getObservation());
    }

    @Override
    public MouvementImmobilisationResponse toResponse(MouvementImmobilisation e) {
        MouvementImmobilisationResponse r = new MouvementImmobilisationResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setImmobilisationId(e.getImmobilisationId());
        r.setNumeroMouvement(e.getNumeroMouvement());
        r.setTypeMouvement(e.getTypeMouvement());
        r.setDateMouvement(e.getDateMouvement());
        r.setServiceSourceId(e.getServiceSourceId());
        r.setServiceDestinationId(e.getServiceDestinationId());
        r.setUtilisateurSourceId(e.getUtilisateurSourceId());
        r.setUtilisateurDestinationId(e.getUtilisateurDestinationId());
        r.setLieuSource(e.getLieuSource());
        r.setLieuDestination(e.getLieuDestination());
        r.setMotif(e.getMotif());
        r.setEffectuePar(e.getEffectuePar());
        r.setValidePar(e.getValidePar());
        r.setDateValidation(e.getDateValidation());
        r.setStatut(e.getStatut());
        r.setDocumentReference(e.getDocumentReference());
        r.setObservation(e.getObservation());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(MouvementImmobilisation e) {
        return new OptionResponse(e.getId(), e.getNumeroMouvement(), e.getNumeroMouvement());
    }

    @Override
    public void applyDefaults(MouvementImmobilisation e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateMouvement() == null) {
            e.setDateMouvement(LocalDateTime.now());
        }
        if (e.getEffectuePar() == null) {
            e.setEffectuePar(ctx.utilisateurId());
        }
        if (e.getNumeroMouvement() == null || e.getNumeroMouvement().isBlank()) {
            e.setNumeroMouvement(ctx.prochainNumero("mouvements_immobilisations"));
        }
    }

    @Override
    public String statutOf(MouvementImmobilisation e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(MouvementImmobilisation e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(MouvementImmobilisation e) {
        return e.getEntiteId();
    }
}
