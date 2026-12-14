// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.mapper;

import bi.cefore.rusi.paie.dto.request.AvantagePersonnelRequest;
import bi.cefore.rusi.paie.dto.response.AvantagePersonnelResponse;
import bi.cefore.rusi.paie.entity.AvantagePersonnel;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour avantages personnel.
 */
@Component
public class AvantagePersonnelMapper implements EntityMapper<AvantagePersonnel, AvantagePersonnelRequest, AvantagePersonnelResponse> {

    @Override
    public AvantagePersonnel toEntity(AvantagePersonnelRequest req) {
        AvantagePersonnel e = new AvantagePersonnel();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getRubriqueId() != null) {
            e.setRubriqueId(req.getRubriqueId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypeAvantage() != null) {
            e.setTypeAvantage(req.getTypeAvantage());
        }
        if (req.getValeur() != null) {
            e.setValeur(req.getValeur());
        }
        if (req.getTauxBase() != null) {
            e.setTauxBase(req.getTauxBase());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getNatureAvantage() != null) {
            e.setNatureAvantage(req.getNatureAvantage());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(AvantagePersonnel e, AvantagePersonnelRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        e.setRubriqueId(req.getRubriqueId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypeAvantage() != null) {
            e.setTypeAvantage(req.getTypeAvantage());
        }
        if (req.getValeur() != null) {
            e.setValeur(req.getValeur());
        }
        e.setTauxBase(req.getTauxBase());
        e.setDeviseId(req.getDeviseId());
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        e.setDateFin(req.getDateFin());
        if (req.getNatureAvantage() != null) {
            e.setNatureAvantage(req.getNatureAvantage());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public AvantagePersonnelResponse toResponse(AvantagePersonnel e) {
        AvantagePersonnelResponse r = new AvantagePersonnelResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setEmployeId(e.getEmployeId());
        r.setRubriqueId(e.getRubriqueId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setTypeAvantage(e.getTypeAvantage());
        r.setValeur(e.getValeur());
        r.setTauxBase(e.getTauxBase());
        r.setDeviseId(e.getDeviseId());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setNatureAvantage(e.getNatureAvantage());
        r.setStatut(e.getStatut());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(AvantagePersonnel e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(AvantagePersonnel e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(AvantagePersonnel e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(AvantagePersonnel e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }

    @Override
    public Long entiteOf(AvantagePersonnel e) {
        return e.getEntiteId();
    }
}
