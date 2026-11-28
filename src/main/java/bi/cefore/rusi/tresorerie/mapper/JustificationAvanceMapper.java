// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.tresorerie.dto.request.JustificationAvanceRequest;
import bi.cefore.rusi.tresorerie.dto.response.JustificationAvanceResponse;
import bi.cefore.rusi.tresorerie.entity.JustificationAvance;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour justifications avances.
 */
@Component
public class JustificationAvanceMapper implements EntityMapper<JustificationAvance, JustificationAvanceRequest, JustificationAvanceResponse> {

    @Override
    public JustificationAvance toEntity(JustificationAvanceRequest req) {
        JustificationAvance e = new JustificationAvance();
        if (req.getAvanceId() != null) {
            e.setAvanceId(req.getAvanceId());
        }
        if (req.getNumeroJustification() != null) {
            e.setNumeroJustification(req.getNumeroJustification());
        }
        if (req.getDateJustification() != null) {
            e.setDateJustification(req.getDateJustification());
        }
        if (req.getTypeJustificatif() != null) {
            e.setTypeJustificatif(req.getTypeJustificatif());
        }
        if (req.getReferenceDocument() != null) {
            e.setReferenceDocument(req.getReferenceDocument());
        }
        if (req.getMontantJustifie() != null) {
            e.setMontantJustifie(req.getMontantJustifie());
        }
        if (req.getTiersId() != null) {
            e.setTiersId(req.getTiersId());
        }
        if (req.getDocumentId() != null) {
            e.setDocumentId(req.getDocumentId());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getSoumisPar() != null) {
            e.setSoumisPar(req.getSoumisPar());
        }
        if (req.getValidePar() != null) {
            e.setValidePar(req.getValidePar());
        }
        if (req.getDateValidation() != null) {
            e.setDateValidation(req.getDateValidation());
        }
        return e;
    }

    @Override
    public void updateEntity(JustificationAvance e, JustificationAvanceRequest req) {
        e.setAvanceId(req.getAvanceId());
        if (req.getNumeroJustification() != null) {
            e.setNumeroJustification(req.getNumeroJustification());
        }
        if (req.getDateJustification() != null) {
            e.setDateJustification(req.getDateJustification());
        }
        if (req.getTypeJustificatif() != null) {
            e.setTypeJustificatif(req.getTypeJustificatif());
        }
        e.setReferenceDocument(req.getReferenceDocument());
        if (req.getMontantJustifie() != null) {
            e.setMontantJustifie(req.getMontantJustifie());
        }
        e.setTiersId(req.getTiersId());
        e.setDocumentId(req.getDocumentId());
        e.setObservation(req.getObservation());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setSoumisPar(req.getSoumisPar());
        e.setValidePar(req.getValidePar());
        e.setDateValidation(req.getDateValidation());
    }

    @Override
    public JustificationAvanceResponse toResponse(JustificationAvance e) {
        JustificationAvanceResponse r = new JustificationAvanceResponse();
        r.setId(e.getId());
        r.setAvanceId(e.getAvanceId());
        r.setNumeroJustification(e.getNumeroJustification());
        r.setDateJustification(e.getDateJustification());
        r.setTypeJustificatif(e.getTypeJustificatif());
        r.setReferenceDocument(e.getReferenceDocument());
        r.setMontantJustifie(e.getMontantJustifie());
        r.setTiersId(e.getTiersId());
        r.setDocumentId(e.getDocumentId());
        r.setObservation(e.getObservation());
        r.setStatut(e.getStatut());
        r.setSoumisPar(e.getSoumisPar());
        r.setValidePar(e.getValidePar());
        r.setDateValidation(e.getDateValidation());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(JustificationAvance e) {
        return new OptionResponse(e.getId(), e.getNumeroJustification(), e.getNumeroJustification());
    }

    @Override
    public void applyDefaults(JustificationAvance e, AutoFillContext ctx) {
        if (e.getSoumisPar() == null) {
            e.setSoumisPar(ctx.utilisateurId());
        }
        if (e.getNumeroJustification() == null || e.getNumeroJustification().isBlank()) {
            e.setNumeroJustification(ctx.prochainNumero("justifications_avances"));
        }
    }

    @Override
    public String statutOf(JustificationAvance e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(JustificationAvance e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }
}
