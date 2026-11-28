// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.mapper;

import bi.cefore.rusi.rh.dto.request.AffectationPersonnelRequest;
import bi.cefore.rusi.rh.dto.response.AffectationPersonnelResponse;
import bi.cefore.rusi.rh.entity.AffectationPersonnel;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour affectations personnel.
 */
@Component
public class AffectationPersonnelMapper implements EntityMapper<AffectationPersonnel, AffectationPersonnelRequest, AffectationPersonnelResponse> {

    @Override
    public AffectationPersonnel toEntity(AffectationPersonnelRequest req) {
        AffectationPersonnel e = new AffectationPersonnel();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getServiceId() != null) {
            e.setServiceId(req.getServiceId());
        }
        if (req.getPosteId() != null) {
            e.setPosteId(req.getPosteId());
        }
        if (req.getFonctionPersonnelId() != null) {
            e.setFonctionPersonnelId(req.getFonctionPersonnelId());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getTypeAffectation() != null) {
            e.setTypeAffectation(req.getTypeAffectation());
        }
        if (req.getMotif() != null) {
            e.setMotif(req.getMotif());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getDecisionReference() != null) {
            e.setDecisionReference(req.getDecisionReference());
        }
        if (req.getDocumentDecision() != null) {
            e.setDocumentDecision(req.getDocumentDecision());
        }
        if (req.getAffectePar() != null) {
            e.setAffectePar(req.getAffectePar());
        }
        if (req.getValidePar() != null) {
            e.setValidePar(req.getValidePar());
        }
        return e;
    }

    @Override
    public void updateEntity(AffectationPersonnel e, AffectationPersonnelRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getServiceId() != null) {
            e.setServiceId(req.getServiceId());
        }
        e.setPosteId(req.getPosteId());
        e.setFonctionPersonnelId(req.getFonctionPersonnelId());
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        e.setDateFin(req.getDateFin());
        if (req.getTypeAffectation() != null) {
            e.setTypeAffectation(req.getTypeAffectation());
        }
        e.setMotif(req.getMotif());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setDecisionReference(req.getDecisionReference());
        e.setDocumentDecision(req.getDocumentDecision());
        e.setAffectePar(req.getAffectePar());
        e.setValidePar(req.getValidePar());
    }

    @Override
    public AffectationPersonnelResponse toResponse(AffectationPersonnel e) {
        AffectationPersonnelResponse r = new AffectationPersonnelResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setEmployeId(e.getEmployeId());
        r.setServiceId(e.getServiceId());
        r.setPosteId(e.getPosteId());
        r.setFonctionPersonnelId(e.getFonctionPersonnelId());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setTypeAffectation(e.getTypeAffectation());
        r.setMotif(e.getMotif());
        r.setStatut(e.getStatut());
        r.setDecisionReference(e.getDecisionReference());
        r.setDocumentDecision(e.getDocumentDecision());
        r.setAffectePar(e.getAffectePar());
        r.setValidePar(e.getValidePar());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(AffectationPersonnel e) {
        return new OptionResponse(e.getId(), null, e.getTypeAffectation());
    }

    @Override
    public void applyDefaults(AffectationPersonnel e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(AffectationPersonnel e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(AffectationPersonnel e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "EN_ATTENTE";
    }

    @Override
    public Long entiteOf(AffectationPersonnel e) {
        return e.getEntiteId();
    }
}
