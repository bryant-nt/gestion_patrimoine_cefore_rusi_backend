// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.mapper;

import bi.cefore.rusi.paie.dto.request.PeriodePaieRequest;
import bi.cefore.rusi.paie.dto.response.PeriodePaieResponse;
import bi.cefore.rusi.paie.entity.PeriodePaie;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour périodes paie.
 */
@Component
public class PeriodePaieMapper implements EntityMapper<PeriodePaie, PeriodePaieRequest, PeriodePaieResponse> {

    @Override
    public PeriodePaie toEntity(PeriodePaieRequest req) {
        PeriodePaie e = new PeriodePaie();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getMois() != null) {
            e.setMois(req.getMois());
        }
        if (req.getAnnee() != null) {
            e.setAnnee(req.getAnnee());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getDateLimiteSaisie() != null) {
            e.setDateLimiteSaisie(req.getDateLimiteSaisie());
        }
        if (req.getDatePaiementPrevue() != null) {
            e.setDatePaiementPrevue(req.getDatePaiementPrevue());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getOuvertePar() != null) {
            e.setOuvertePar(req.getOuvertePar());
        }
        if (req.getClotureePar() != null) {
            e.setClotureePar(req.getClotureePar());
        }
        if (req.getDateCloture() != null) {
            e.setDateCloture(req.getDateCloture());
        }
        return e;
    }

    @Override
    public void updateEntity(PeriodePaie e, PeriodePaieRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        e.setExerciceComptableId(req.getExerciceComptableId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getMois() != null) {
            e.setMois(req.getMois());
        }
        if (req.getAnnee() != null) {
            e.setAnnee(req.getAnnee());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        e.setDateLimiteSaisie(req.getDateLimiteSaisie());
        e.setDatePaiementPrevue(req.getDatePaiementPrevue());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setOuvertePar(req.getOuvertePar());
        e.setClotureePar(req.getClotureePar());
        e.setDateCloture(req.getDateCloture());
    }

    @Override
    public PeriodePaieResponse toResponse(PeriodePaie e) {
        PeriodePaieResponse r = new PeriodePaieResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceComptableId(e.getExerciceComptableId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setMois(e.getMois());
        r.setAnnee(e.getAnnee());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setDateLimiteSaisie(e.getDateLimiteSaisie());
        r.setDatePaiementPrevue(e.getDatePaiementPrevue());
        r.setStatut(e.getStatut());
        r.setOuvertePar(e.getOuvertePar());
        r.setClotureePar(e.getClotureePar());
        r.setDateCloture(e.getDateCloture());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(PeriodePaie e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(PeriodePaie e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceComptableId() == null) {
            e.setExerciceComptableId(ctx.exerciceComptableId());
        }
    }

    @Override
    public String statutOf(PeriodePaie e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(PeriodePaie e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "OUVERTE";
    }

    @Override
    public Long entiteOf(PeriodePaie e) {
        return e.getEntiteId();
    }
}
