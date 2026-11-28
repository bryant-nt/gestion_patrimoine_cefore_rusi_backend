// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.mapper;

import bi.cefore.rusi.achats.dto.request.DetteFournisseurRequest;
import bi.cefore.rusi.achats.dto.response.DetteFournisseurResponse;
import bi.cefore.rusi.achats.entity.DetteFournisseur;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour dettes fournisseurs.
 */
@Component
public class DetteFournisseurMapper implements EntityMapper<DetteFournisseur, DetteFournisseurRequest, DetteFournisseurResponse> {

    @Override
    public DetteFournisseur toEntity(DetteFournisseurRequest req) {
        DetteFournisseur e = new DetteFournisseur();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getFournisseurId() != null) {
            e.setFournisseurId(req.getFournisseurId());
        }
        if (req.getFactureFournisseurId() != null) {
            e.setFactureFournisseurId(req.getFactureFournisseurId());
        }
        if (req.getNumeroDette() != null) {
            e.setNumeroDette(req.getNumeroDette());
        }
        if (req.getDateConstatation() != null) {
            e.setDateConstatation(req.getDateConstatation());
        }
        if (req.getDateEcheance() != null) {
            e.setDateEcheance(req.getDateEcheance());
        }
        if (req.getMontantInitial() != null) {
            e.setMontantInitial(req.getMontantInitial());
        }
        if (req.getMontantRegle() != null) {
            e.setMontantRegle(req.getMontantRegle());
        }
        if (req.getMontantRestant() != null) {
            e.setMontantRestant(req.getMontantRestant());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getDerniereDateReglement() != null) {
            e.setDerniereDateReglement(req.getDerniereDateReglement());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        return e;
    }

    @Override
    public void updateEntity(DetteFournisseur e, DetteFournisseurRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getFournisseurId() != null) {
            e.setFournisseurId(req.getFournisseurId());
        }
        if (req.getFactureFournisseurId() != null) {
            e.setFactureFournisseurId(req.getFactureFournisseurId());
        }
        if (req.getNumeroDette() != null) {
            e.setNumeroDette(req.getNumeroDette());
        }
        if (req.getDateConstatation() != null) {
            e.setDateConstatation(req.getDateConstatation());
        }
        if (req.getDateEcheance() != null) {
            e.setDateEcheance(req.getDateEcheance());
        }
        if (req.getMontantInitial() != null) {
            e.setMontantInitial(req.getMontantInitial());
        }
        if (req.getMontantRegle() != null) {
            e.setMontantRegle(req.getMontantRegle());
        }
        if (req.getMontantRestant() != null) {
            e.setMontantRestant(req.getMontantRestant());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setDerniereDateReglement(req.getDerniereDateReglement());
        e.setObservation(req.getObservation());
    }

    @Override
    public DetteFournisseurResponse toResponse(DetteFournisseur e) {
        DetteFournisseurResponse r = new DetteFournisseurResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceBudgetaireId(e.getExerciceBudgetaireId());
        r.setFournisseurId(e.getFournisseurId());
        r.setFactureFournisseurId(e.getFactureFournisseurId());
        r.setNumeroDette(e.getNumeroDette());
        r.setDateConstatation(e.getDateConstatation());
        r.setDateEcheance(e.getDateEcheance());
        r.setMontantInitial(e.getMontantInitial());
        r.setMontantRegle(e.getMontantRegle());
        r.setMontantRestant(e.getMontantRestant());
        r.setDeviseId(e.getDeviseId());
        r.setStatut(e.getStatut());
        r.setDerniereDateReglement(e.getDerniereDateReglement());
        r.setObservation(e.getObservation());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(DetteFournisseur e) {
        return new OptionResponse(e.getId(), e.getNumeroDette(), e.getNumeroDette());
    }

    @Override
    public void applyDefaults(DetteFournisseur e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceBudgetaireId() == null) {
            e.setExerciceBudgetaireId(ctx.exerciceBudgetaireId());
        }
        if (e.getNumeroDette() == null || e.getNumeroDette().isBlank()) {
            e.setNumeroDette(ctx.prochainNumero("dettes_fournisseurs"));
        }
    }

    @Override
    public String statutOf(DetteFournisseur e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(DetteFournisseur e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "A_PAYER";
    }

    @Override
    public Long entiteOf(DetteFournisseur e) {
        return e.getEntiteId();
    }
}
