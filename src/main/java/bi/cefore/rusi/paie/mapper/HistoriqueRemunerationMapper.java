// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.mapper;

import bi.cefore.rusi.paie.dto.request.HistoriqueRemunerationRequest;
import bi.cefore.rusi.paie.dto.response.HistoriqueRemunerationResponse;
import bi.cefore.rusi.paie.entity.HistoriqueRemuneration;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour historique rémunérations.
 */
@Component
public class HistoriqueRemunerationMapper implements EntityMapper<HistoriqueRemuneration, HistoriqueRemunerationRequest, HistoriqueRemunerationResponse> {

    @Override
    public HistoriqueRemuneration toEntity(HistoriqueRemunerationRequest req) {
        HistoriqueRemuneration e = new HistoriqueRemuneration();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getContratId() != null) {
            e.setContratId(req.getContratId());
        }
        if (req.getAncienSalaireBase() != null) {
            e.setAncienSalaireBase(req.getAncienSalaireBase());
        }
        if (req.getNouveauSalaireBase() != null) {
            e.setNouveauSalaireBase(req.getNouveauSalaireBase());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getDateEffet() != null) {
            e.setDateEffet(req.getDateEffet());
        }
        if (req.getMotif() != null) {
            e.setMotif(req.getMotif());
        }
        if (req.getReferenceDecision() != null) {
            e.setReferenceDecision(req.getReferenceDecision());
        }
        if (req.getModifiePar() != null) {
            e.setModifiePar(req.getModifiePar());
        }
        return e;
    }

    @Override
    public void updateEntity(HistoriqueRemuneration e, HistoriqueRemunerationRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        e.setContratId(req.getContratId());
        e.setAncienSalaireBase(req.getAncienSalaireBase());
        if (req.getNouveauSalaireBase() != null) {
            e.setNouveauSalaireBase(req.getNouveauSalaireBase());
        }
        e.setDeviseId(req.getDeviseId());
        if (req.getDateEffet() != null) {
            e.setDateEffet(req.getDateEffet());
        }
        e.setMotif(req.getMotif());
        e.setReferenceDecision(req.getReferenceDecision());
        e.setModifiePar(req.getModifiePar());
    }

    @Override
    public HistoriqueRemunerationResponse toResponse(HistoriqueRemuneration e) {
        HistoriqueRemunerationResponse r = new HistoriqueRemunerationResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setEmployeId(e.getEmployeId());
        r.setContratId(e.getContratId());
        r.setAncienSalaireBase(e.getAncienSalaireBase());
        r.setNouveauSalaireBase(e.getNouveauSalaireBase());
        r.setDeviseId(e.getDeviseId());
        r.setDateEffet(e.getDateEffet());
        r.setMotif(e.getMotif());
        r.setReferenceDecision(e.getReferenceDecision());
        r.setModifiePar(e.getModifiePar());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(HistoriqueRemuneration e) {
        return new OptionResponse(e.getId(), null, e.getMotif());
    }

    @Override
    public void applyDefaults(HistoriqueRemuneration e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(HistoriqueRemuneration e) {
        return e.getEntiteId();
    }
}
