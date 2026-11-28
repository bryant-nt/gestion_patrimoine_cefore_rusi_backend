// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.mapper;

import bi.cefore.rusi.rh.dto.request.CalendrierTravailRequest;
import bi.cefore.rusi.rh.dto.response.CalendrierTravailResponse;
import bi.cefore.rusi.rh.entity.CalendrierTravail;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour calendriers travail.
 */
@Component
public class CalendrierTravailMapper implements EntityMapper<CalendrierTravail, CalendrierTravailRequest, CalendrierTravailResponse> {

    @Override
    public CalendrierTravail toEntity(CalendrierTravailRequest req) {
        CalendrierTravail e = new CalendrierTravail();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getAnnee() != null) {
            e.setAnnee(req.getAnnee());
        }
        if (req.getDateJour() != null) {
            e.setDateJour(req.getDateJour());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypeJour() != null) {
            e.setTypeJour(req.getTypeJour());
        }
        if (req.getEstTravaille() != null) {
            e.setEstTravaille(req.getEstTravaille());
        }
        if (req.getNombreHeures() != null) {
            e.setNombreHeures(req.getNombreHeures());
        }
        if (req.getCommentaire() != null) {
            e.setCommentaire(req.getCommentaire());
        }
        return e;
    }

    @Override
    public void updateEntity(CalendrierTravail e, CalendrierTravailRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getAnnee() != null) {
            e.setAnnee(req.getAnnee());
        }
        if (req.getDateJour() != null) {
            e.setDateJour(req.getDateJour());
        }
        e.setLibelle(req.getLibelle());
        if (req.getTypeJour() != null) {
            e.setTypeJour(req.getTypeJour());
        }
        if (req.getEstTravaille() != null) {
            e.setEstTravaille(req.getEstTravaille());
        }
        if (req.getNombreHeures() != null) {
            e.setNombreHeures(req.getNombreHeures());
        }
        e.setCommentaire(req.getCommentaire());
    }

    @Override
    public CalendrierTravailResponse toResponse(CalendrierTravail e) {
        CalendrierTravailResponse r = new CalendrierTravailResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setAnnee(e.getAnnee());
        r.setDateJour(e.getDateJour());
        r.setLibelle(e.getLibelle());
        r.setTypeJour(e.getTypeJour());
        r.setEstTravaille(e.getEstTravaille());
        r.setNombreHeures(e.getNombreHeures());
        r.setCommentaire(e.getCommentaire());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(CalendrierTravail e) {
        return new OptionResponse(e.getId(), null, e.getLibelle());
    }

    @Override
    public void applyDefaults(CalendrierTravail e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(CalendrierTravail e) {
        return e.getEntiteId();
    }
}
