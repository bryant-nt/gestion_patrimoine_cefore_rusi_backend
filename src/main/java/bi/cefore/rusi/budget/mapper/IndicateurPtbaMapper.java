// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.mapper;

import bi.cefore.rusi.budget.dto.request.IndicateurPtbaRequest;
import bi.cefore.rusi.budget.dto.response.IndicateurPtbaResponse;
import bi.cefore.rusi.budget.entity.IndicateurPtba;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour indicateurs ptba.
 */
@Component
public class IndicateurPtbaMapper implements EntityMapper<IndicateurPtba, IndicateurPtbaRequest, IndicateurPtbaResponse> {

    @Override
    public IndicateurPtba toEntity(IndicateurPtbaRequest req) {
        IndicateurPtba e = new IndicateurPtba();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getActivitePtbaId() != null) {
            e.setActivitePtbaId(req.getActivitePtbaId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getTypeIndicateur() != null) {
            e.setTypeIndicateur(req.getTypeIndicateur());
        }
        if (req.getValeurCible() != null) {
            e.setValeurCible(req.getValeurCible());
        }
        if (req.getUniteMesureId() != null) {
            e.setUniteMesureId(req.getUniteMesureId());
        }
        if (req.getFrequenceMesure() != null) {
            e.setFrequenceMesure(req.getFrequenceMesure());
        }
        if (req.getMethodeCalcul() != null) {
            e.setMethodeCalcul(req.getMethodeCalcul());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(IndicateurPtba e, IndicateurPtbaRequest req) {
        e.setEntiteId(req.getEntiteId());
        e.setActivitePtbaId(req.getActivitePtbaId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        if (req.getTypeIndicateur() != null) {
            e.setTypeIndicateur(req.getTypeIndicateur());
        }
        e.setValeurCible(req.getValeurCible());
        e.setUniteMesureId(req.getUniteMesureId());
        e.setFrequenceMesure(req.getFrequenceMesure());
        e.setMethodeCalcul(req.getMethodeCalcul());
        e.setDateDebut(req.getDateDebut());
        e.setDateFin(req.getDateFin());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public IndicateurPtbaResponse toResponse(IndicateurPtba e) {
        IndicateurPtbaResponse r = new IndicateurPtbaResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setActivitePtbaId(e.getActivitePtbaId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setTypeIndicateur(e.getTypeIndicateur());
        r.setValeurCible(e.getValeurCible());
        r.setUniteMesureId(e.getUniteMesureId());
        r.setFrequenceMesure(e.getFrequenceMesure());
        r.setMethodeCalcul(e.getMethodeCalcul());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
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
    public OptionResponse toOption(IndicateurPtba e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(IndicateurPtba e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(IndicateurPtba e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(IndicateurPtba e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }

    @Override
    public Long entiteOf(IndicateurPtba e) {
        return e.getEntiteId();
    }
}
