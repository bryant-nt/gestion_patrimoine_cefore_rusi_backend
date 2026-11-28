// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.tresorerie.dto.request.AvanceRequest;
import bi.cefore.rusi.tresorerie.dto.response.AvanceResponse;
import bi.cefore.rusi.tresorerie.entity.Avance;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour avances.
 */
@Component
public class AvanceMapper implements EntityMapper<Avance, AvanceRequest, AvanceResponse> {

    @Override
    public Avance toEntity(AvanceRequest req) {
        Avance e = new Avance();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getBeneficiaireId() != null) {
            e.setBeneficiaireId(req.getBeneficiaireId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getLigneBudgetaireId() != null) {
            e.setLigneBudgetaireId(req.getLigneBudgetaireId());
        }
        if (req.getNumeroAvance() != null) {
            e.setNumeroAvance(req.getNumeroAvance());
        }
        if (req.getDateAvance() != null) {
            e.setDateAvance(req.getDateAvance());
        }
        if (req.getDateEcheanceJustification() != null) {
            e.setDateEcheanceJustification(req.getDateEcheanceJustification());
        }
        if (req.getObjet() != null) {
            e.setObjet(req.getObjet());
        }
        if (req.getMontantAccorde() != null) {
            e.setMontantAccorde(req.getMontantAccorde());
        }
        if (req.getMontantJustifie() != null) {
            e.setMontantJustifie(req.getMontantJustifie());
        }
        if (req.getMontantRembourse() != null) {
            e.setMontantRembourse(req.getMontantRembourse());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getModePaiementId() != null) {
            e.setModePaiementId(req.getModePaiementId());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getAccordePar() != null) {
            e.setAccordePar(req.getAccordePar());
        }
        return e;
    }

    @Override
    public void updateEntity(Avance e, AvanceRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        e.setBeneficiaireId(req.getBeneficiaireId());
        e.setEmployeId(req.getEmployeId());
        e.setLigneBudgetaireId(req.getLigneBudgetaireId());
        if (req.getNumeroAvance() != null) {
            e.setNumeroAvance(req.getNumeroAvance());
        }
        if (req.getDateAvance() != null) {
            e.setDateAvance(req.getDateAvance());
        }
        e.setDateEcheanceJustification(req.getDateEcheanceJustification());
        if (req.getObjet() != null) {
            e.setObjet(req.getObjet());
        }
        if (req.getMontantAccorde() != null) {
            e.setMontantAccorde(req.getMontantAccorde());
        }
        if (req.getMontantJustifie() != null) {
            e.setMontantJustifie(req.getMontantJustifie());
        }
        if (req.getMontantRembourse() != null) {
            e.setMontantRembourse(req.getMontantRembourse());
        }
        e.setDeviseId(req.getDeviseId());
        e.setModePaiementId(req.getModePaiementId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setAccordePar(req.getAccordePar());
    }

    @Override
    public AvanceResponse toResponse(Avance e) {
        AvanceResponse r = new AvanceResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceBudgetaireId(e.getExerciceBudgetaireId());
        r.setBeneficiaireId(e.getBeneficiaireId());
        r.setEmployeId(e.getEmployeId());
        r.setLigneBudgetaireId(e.getLigneBudgetaireId());
        r.setNumeroAvance(e.getNumeroAvance());
        r.setDateAvance(e.getDateAvance());
        r.setDateEcheanceJustification(e.getDateEcheanceJustification());
        r.setObjet(e.getObjet());
        r.setMontantAccorde(e.getMontantAccorde());
        r.setMontantJustifie(e.getMontantJustifie());
        r.setMontantRembourse(e.getMontantRembourse());
        r.setDeviseId(e.getDeviseId());
        r.setModePaiementId(e.getModePaiementId());
        r.setStatut(e.getStatut());
        r.setAccordePar(e.getAccordePar());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(Avance e) {
        return new OptionResponse(e.getId(), e.getNumeroAvance(), e.getObjet());
    }

    @Override
    public void applyDefaults(Avance e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceBudgetaireId() == null) {
            e.setExerciceBudgetaireId(ctx.exerciceBudgetaireId());
        }
        if (e.getAccordePar() == null) {
            e.setAccordePar(ctx.utilisateurId());
        }
        if (e.getNumeroAvance() == null || e.getNumeroAvance().isBlank()) {
            e.setNumeroAvance(ctx.prochainNumero("avances"));
        }
    }

    @Override
    public String statutOf(Avance e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(Avance e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(Avance e) {
        return e.getEntiteId();
    }
}
