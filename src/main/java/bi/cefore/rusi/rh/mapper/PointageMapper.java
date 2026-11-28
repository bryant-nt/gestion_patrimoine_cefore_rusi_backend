// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.mapper;

import bi.cefore.rusi.rh.dto.request.PointageRequest;
import bi.cefore.rusi.rh.dto.response.PointageResponse;
import bi.cefore.rusi.rh.entity.Pointage;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour pointages.
 */
@Component
public class PointageMapper implements EntityMapper<Pointage, PointageRequest, PointageResponse> {

    @Override
    public Pointage toEntity(PointageRequest req) {
        Pointage e = new Pointage();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getDatePointage() != null) {
            e.setDatePointage(req.getDatePointage());
        }
        if (req.getHeureEntree() != null) {
            e.setHeureEntree(req.getHeureEntree());
        }
        if (req.getHeureSortie() != null) {
            e.setHeureSortie(req.getHeureSortie());
        }
        if (req.getSourcePointage() != null) {
            e.setSourcePointage(req.getSourcePointage());
        }
        if (req.getAppareilReference() != null) {
            e.setAppareilReference(req.getAppareilReference());
        }
        if (req.getRetardMinutes() != null) {
            e.setRetardMinutes(req.getRetardMinutes());
        }
        if (req.getHeuresEffectuees() != null) {
            e.setHeuresEffectuees(req.getHeuresEffectuees());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getCommentaire() != null) {
            e.setCommentaire(req.getCommentaire());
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
    public void updateEntity(Pointage e, PointageRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getDatePointage() != null) {
            e.setDatePointage(req.getDatePointage());
        }
        e.setHeureEntree(req.getHeureEntree());
        e.setHeureSortie(req.getHeureSortie());
        if (req.getSourcePointage() != null) {
            e.setSourcePointage(req.getSourcePointage());
        }
        e.setAppareilReference(req.getAppareilReference());
        if (req.getRetardMinutes() != null) {
            e.setRetardMinutes(req.getRetardMinutes());
        }
        e.setHeuresEffectuees(req.getHeuresEffectuees());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setCommentaire(req.getCommentaire());
        e.setValidePar(req.getValidePar());
        e.setDateValidation(req.getDateValidation());
    }

    @Override
    public PointageResponse toResponse(Pointage e) {
        PointageResponse r = new PointageResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setEmployeId(e.getEmployeId());
        r.setDatePointage(e.getDatePointage());
        r.setHeureEntree(e.getHeureEntree());
        r.setHeureSortie(e.getHeureSortie());
        r.setSourcePointage(e.getSourcePointage());
        r.setAppareilReference(e.getAppareilReference());
        r.setRetardMinutes(e.getRetardMinutes());
        r.setHeuresEffectuees(e.getHeuresEffectuees());
        r.setStatut(e.getStatut());
        r.setCommentaire(e.getCommentaire());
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
    public OptionResponse toOption(Pointage e) {
        return new OptionResponse(e.getId(), null, e.getSourcePointage());
    }

    @Override
    public void applyDefaults(Pointage e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(Pointage e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(Pointage e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "NORMAL";
    }

    @Override
    public Long entiteOf(Pointage e) {
        return e.getEntiteId();
    }
}
