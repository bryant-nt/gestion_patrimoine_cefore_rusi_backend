// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.mapper;

import bi.cefore.rusi.paie.dto.request.PeriodeApplicationPaieRequest;
import bi.cefore.rusi.paie.dto.response.PeriodeApplicationPaieResponse;
import bi.cefore.rusi.paie.entity.PeriodeApplicationPaie;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour périodes application paie.
 */
@Component
public class PeriodeApplicationPaieMapper implements EntityMapper<PeriodeApplicationPaie, PeriodeApplicationPaieRequest, PeriodeApplicationPaieResponse> {

    @Override
    public PeriodeApplicationPaie toEntity(PeriodeApplicationPaieRequest req) {
        PeriodeApplicationPaie e = new PeriodeApplicationPaie();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getTypeParametre() != null) {
            e.setTypeParametre(req.getTypeParametre());
        }
        if (req.getParametreId() != null) {
            e.setParametreId(req.getParametreId());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getCommentaire() != null) {
            e.setCommentaire(req.getCommentaire());
        }
        if (req.getCreePar() != null) {
            e.setCreePar(req.getCreePar());
        }
        return e;
    }

    @Override
    public void updateEntity(PeriodeApplicationPaie e, PeriodeApplicationPaieRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getTypeParametre() != null) {
            e.setTypeParametre(req.getTypeParametre());
        }
        if (req.getParametreId() != null) {
            e.setParametreId(req.getParametreId());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        e.setDateFin(req.getDateFin());
        e.setCommentaire(req.getCommentaire());
        e.setCreePar(req.getCreePar());
    }

    @Override
    public PeriodeApplicationPaieResponse toResponse(PeriodeApplicationPaie e) {
        PeriodeApplicationPaieResponse r = new PeriodeApplicationPaieResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setTypeParametre(e.getTypeParametre());
        r.setParametreId(e.getParametreId());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setCommentaire(e.getCommentaire());
        r.setCreePar(e.getCreePar());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(PeriodeApplicationPaie e) {
        return new OptionResponse(e.getId(), null, e.getTypeParametre());
    }

    @Override
    public void applyDefaults(PeriodeApplicationPaie e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getCreePar() == null) {
            e.setCreePar(ctx.utilisateurId());
        }
    }

    @Override
    public Long entiteOf(PeriodeApplicationPaie e) {
        return e.getEntiteId();
    }
}
