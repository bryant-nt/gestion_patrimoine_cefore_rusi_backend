// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.mapper;

import bi.cefore.rusi.comptabilite.dto.request.EcritureRecurrenteRequest;
import bi.cefore.rusi.comptabilite.dto.response.EcritureRecurrenteResponse;
import bi.cefore.rusi.comptabilite.entity.EcritureRecurrente;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour écritures récurrentes.
 */
@Component
public class EcritureRecurrenteMapper implements EntityMapper<EcritureRecurrente, EcritureRecurrenteRequest, EcritureRecurrenteResponse> {

    @Override
    public EcritureRecurrente toEntity(EcritureRecurrenteRequest req) {
        EcritureRecurrente e = new EcritureRecurrente();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getModeleEcritureId() != null) {
            e.setModeleEcritureId(req.getModeleEcritureId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getPeriodicite() != null) {
            e.setPeriodicite(req.getPeriodicite());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getProchaineExecution() != null) {
            e.setProchaineExecution(req.getProchaineExecution());
        }
        if (req.getDerniereExecution() != null) {
            e.setDerniereExecution(req.getDerniereExecution());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getCreePar() != null) {
            e.setCreePar(req.getCreePar());
        }
        return e;
    }

    @Override
    public void updateEntity(EcritureRecurrente e, EcritureRecurrenteRequest req) {
        e.setEntiteId(req.getEntiteId());
        e.setModeleEcritureId(req.getModeleEcritureId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getPeriodicite() != null) {
            e.setPeriodicite(req.getPeriodicite());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        e.setDateFin(req.getDateFin());
        e.setProchaineExecution(req.getProchaineExecution());
        e.setDerniereExecution(req.getDerniereExecution());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setCreePar(req.getCreePar());
    }

    @Override
    public EcritureRecurrenteResponse toResponse(EcritureRecurrente e) {
        EcritureRecurrenteResponse r = new EcritureRecurrenteResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setModeleEcritureId(e.getModeleEcritureId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setPeriodicite(e.getPeriodicite());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setProchaineExecution(e.getProchaineExecution());
        r.setDerniereExecution(e.getDerniereExecution());
        r.setStatut(e.getStatut());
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
    public OptionResponse toOption(EcritureRecurrente e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(EcritureRecurrente e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getCreePar() == null) {
            e.setCreePar(ctx.utilisateurId());
        }
    }

    @Override
    public String statutOf(EcritureRecurrente e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(EcritureRecurrente e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }

    @Override
    public Long entiteOf(EcritureRecurrente e) {
        return e.getEntiteId();
    }
}
