// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.mapper;

import bi.cefore.rusi.paie.dto.request.TauxCotisationRequest;
import bi.cefore.rusi.paie.dto.response.TauxCotisationResponse;
import bi.cefore.rusi.paie.entity.TauxCotisation;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour taux cotisations.
 */
@Component
public class TauxCotisationMapper implements EntityMapper<TauxCotisation, TauxCotisationRequest, TauxCotisationResponse> {

    @Override
    public TauxCotisation toEntity(TauxCotisationRequest req) {
        TauxCotisation e = new TauxCotisation();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getOrganismeId() != null) {
            e.setOrganismeId(req.getOrganismeId());
        }
        if (req.getTauxSalarial() != null) {
            e.setTauxSalarial(req.getTauxSalarial());
        }
        if (req.getTauxPatronal() != null) {
            e.setTauxPatronal(req.getTauxPatronal());
        }
        if (req.getBaseCalcul() != null) {
            e.setBaseCalcul(req.getBaseCalcul());
        }
        if (req.getPlafond() != null) {
            e.setPlafond(req.getPlafond());
        }
        if (req.getRubriquesExclues() != null) {
            e.setRubriquesExclues(req.getRubriquesExclues());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
        return e;
    }

    @Override
    public void updateEntity(TauxCotisation e, TauxCotisationRequest req) {
        e.setEntiteId(req.getEntiteId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setOrganismeId(req.getOrganismeId());
        if (req.getTauxSalarial() != null) {
            e.setTauxSalarial(req.getTauxSalarial());
        }
        if (req.getTauxPatronal() != null) {
            e.setTauxPatronal(req.getTauxPatronal());
        }
        e.setBaseCalcul(req.getBaseCalcul());
        e.setPlafond(req.getPlafond());
        e.setRubriquesExclues(req.getRubriquesExclues());
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        e.setDateFin(req.getDateFin());
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
    }

    @Override
    public TauxCotisationResponse toResponse(TauxCotisation e) {
        TauxCotisationResponse r = new TauxCotisationResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setOrganismeId(e.getOrganismeId());
        r.setTauxSalarial(e.getTauxSalarial());
        r.setTauxPatronal(e.getTauxPatronal());
        r.setBaseCalcul(e.getBaseCalcul());
        r.setPlafond(e.getPlafond());
        r.setRubriquesExclues(e.getRubriquesExclues());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setEstActif(e.getEstActif());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(TauxCotisation e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(TauxCotisation e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(TauxCotisation e) {
        return e.getEntiteId();
    }
}
