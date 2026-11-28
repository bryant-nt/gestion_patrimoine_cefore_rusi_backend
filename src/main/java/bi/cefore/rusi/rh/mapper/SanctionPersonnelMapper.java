// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.mapper;

import bi.cefore.rusi.rh.dto.request.SanctionPersonnelRequest;
import bi.cefore.rusi.rh.dto.response.SanctionPersonnelResponse;
import bi.cefore.rusi.rh.entity.SanctionPersonnel;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour sanctions personnel.
 */
@Component
public class SanctionPersonnelMapper implements EntityMapper<SanctionPersonnel, SanctionPersonnelRequest, SanctionPersonnelResponse> {

    @Override
    public SanctionPersonnel toEntity(SanctionPersonnelRequest req) {
        SanctionPersonnel e = new SanctionPersonnel();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getReferenceSanction() != null) {
            e.setReferenceSanction(req.getReferenceSanction());
        }
        if (req.getTypeSanction() != null) {
            e.setTypeSanction(req.getTypeSanction());
        }
        if (req.getDateFaits() != null) {
            e.setDateFaits(req.getDateFaits());
        }
        if (req.getDateSanction() != null) {
            e.setDateSanction(req.getDateSanction());
        }
        if (req.getMotif() != null) {
            e.setMotif(req.getMotif());
        }
        if (req.getDureeJours() != null) {
            e.setDureeJours(req.getDureeJours());
        }
        if (req.getDateDebutEffet() != null) {
            e.setDateDebutEffet(req.getDateDebutEffet());
        }
        if (req.getDateFinEffet() != null) {
            e.setDateFinEffet(req.getDateFinEffet());
        }
        if (req.getAutoriteDecision() != null) {
            e.setAutoriteDecision(req.getAutoriteDecision());
        }
        if (req.getDocumentDecision() != null) {
            e.setDocumentDecision(req.getDocumentDecision());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getEnregistrePar() != null) {
            e.setEnregistrePar(req.getEnregistrePar());
        }
        if (req.getApprouvePar() != null) {
            e.setApprouvePar(req.getApprouvePar());
        }
        return e;
    }

    @Override
    public void updateEntity(SanctionPersonnel e, SanctionPersonnelRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getReferenceSanction() != null) {
            e.setReferenceSanction(req.getReferenceSanction());
        }
        if (req.getTypeSanction() != null) {
            e.setTypeSanction(req.getTypeSanction());
        }
        e.setDateFaits(req.getDateFaits());
        if (req.getDateSanction() != null) {
            e.setDateSanction(req.getDateSanction());
        }
        if (req.getMotif() != null) {
            e.setMotif(req.getMotif());
        }
        e.setDureeJours(req.getDureeJours());
        e.setDateDebutEffet(req.getDateDebutEffet());
        e.setDateFinEffet(req.getDateFinEffet());
        e.setAutoriteDecision(req.getAutoriteDecision());
        e.setDocumentDecision(req.getDocumentDecision());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setEnregistrePar(req.getEnregistrePar());
        e.setApprouvePar(req.getApprouvePar());
    }

    @Override
    public SanctionPersonnelResponse toResponse(SanctionPersonnel e) {
        SanctionPersonnelResponse r = new SanctionPersonnelResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setEmployeId(e.getEmployeId());
        r.setReferenceSanction(e.getReferenceSanction());
        r.setTypeSanction(e.getTypeSanction());
        r.setDateFaits(e.getDateFaits());
        r.setDateSanction(e.getDateSanction());
        r.setMotif(e.getMotif());
        r.setDureeJours(e.getDureeJours());
        r.setDateDebutEffet(e.getDateDebutEffet());
        r.setDateFinEffet(e.getDateFinEffet());
        r.setAutoriteDecision(e.getAutoriteDecision());
        r.setDocumentDecision(e.getDocumentDecision());
        r.setStatut(e.getStatut());
        r.setEnregistrePar(e.getEnregistrePar());
        r.setApprouvePar(e.getApprouvePar());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(SanctionPersonnel e) {
        return new OptionResponse(e.getId(), null, e.getReferenceSanction());
    }

    @Override
    public void applyDefaults(SanctionPersonnel e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getEnregistrePar() == null) {
            e.setEnregistrePar(ctx.utilisateurId());
        }
    }

    @Override
    public String statutOf(SanctionPersonnel e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(SanctionPersonnel e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "PROPOSEE";
    }

    @Override
    public Long entiteOf(SanctionPersonnel e) {
        return e.getEntiteId();
    }
}
