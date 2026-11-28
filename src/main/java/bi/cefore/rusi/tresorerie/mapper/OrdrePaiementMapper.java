// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.tresorerie.dto.request.OrdrePaiementRequest;
import bi.cefore.rusi.tresorerie.dto.response.OrdrePaiementResponse;
import bi.cefore.rusi.tresorerie.entity.OrdrePaiement;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour ordres paiement.
 */
@Component
public class OrdrePaiementMapper implements EntityMapper<OrdrePaiement, OrdrePaiementRequest, OrdrePaiementResponse> {

    @Override
    public OrdrePaiement toEntity(OrdrePaiementRequest req) {
        OrdrePaiement e = new OrdrePaiement();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getLiquidationId() != null) {
            e.setLiquidationId(req.getLiquidationId());
        }
        if (req.getOrdonnancementId() != null) {
            e.setOrdonnancementId(req.getOrdonnancementId());
        }
        if (req.getTiersBeneficiaireId() != null) {
            e.setTiersBeneficiaireId(req.getTiersBeneficiaireId());
        }
        if (req.getCompteBancaireId() != null) {
            e.setCompteBancaireId(req.getCompteBancaireId());
        }
        if (req.getCaisseId() != null) {
            e.setCaisseId(req.getCaisseId());
        }
        if (req.getModePaiementId() != null) {
            e.setModePaiementId(req.getModePaiementId());
        }
        if (req.getNumeroOrdre() != null) {
            e.setNumeroOrdre(req.getNumeroOrdre());
        }
        if (req.getDateOrdre() != null) {
            e.setDateOrdre(req.getDateOrdre());
        }
        if (req.getObjet() != null) {
            e.setObjet(req.getObjet());
        }
        if (req.getMontant() != null) {
            e.setMontant(req.getMontant());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getReferencePaiement() != null) {
            e.setReferencePaiement(req.getReferencePaiement());
        }
        if (req.getDateEcheance() != null) {
            e.setDateEcheance(req.getDateEcheance());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getPreparePar() != null) {
            e.setPreparePar(req.getPreparePar());
        }
        if (req.getAutorisePar() != null) {
            e.setAutorisePar(req.getAutorisePar());
        }
        if (req.getDateAutorisation() != null) {
            e.setDateAutorisation(req.getDateAutorisation());
        }
        if (req.getRejetePar() != null) {
            e.setRejetePar(req.getRejetePar());
        }
        if (req.getMotifRejet() != null) {
            e.setMotifRejet(req.getMotifRejet());
        }
        return e;
    }

    @Override
    public void updateEntity(OrdrePaiement e, OrdrePaiementRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        e.setLiquidationId(req.getLiquidationId());
        e.setOrdonnancementId(req.getOrdonnancementId());
        e.setTiersBeneficiaireId(req.getTiersBeneficiaireId());
        e.setCompteBancaireId(req.getCompteBancaireId());
        e.setCaisseId(req.getCaisseId());
        e.setModePaiementId(req.getModePaiementId());
        if (req.getNumeroOrdre() != null) {
            e.setNumeroOrdre(req.getNumeroOrdre());
        }
        if (req.getDateOrdre() != null) {
            e.setDateOrdre(req.getDateOrdre());
        }
        if (req.getObjet() != null) {
            e.setObjet(req.getObjet());
        }
        if (req.getMontant() != null) {
            e.setMontant(req.getMontant());
        }
        e.setDeviseId(req.getDeviseId());
        e.setReferencePaiement(req.getReferencePaiement());
        e.setDateEcheance(req.getDateEcheance());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setPreparePar(req.getPreparePar());
        e.setAutorisePar(req.getAutorisePar());
        e.setDateAutorisation(req.getDateAutorisation());
        e.setRejetePar(req.getRejetePar());
        e.setMotifRejet(req.getMotifRejet());
    }

    @Override
    public OrdrePaiementResponse toResponse(OrdrePaiement e) {
        OrdrePaiementResponse r = new OrdrePaiementResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceBudgetaireId(e.getExerciceBudgetaireId());
        r.setLiquidationId(e.getLiquidationId());
        r.setOrdonnancementId(e.getOrdonnancementId());
        r.setTiersBeneficiaireId(e.getTiersBeneficiaireId());
        r.setCompteBancaireId(e.getCompteBancaireId());
        r.setCaisseId(e.getCaisseId());
        r.setModePaiementId(e.getModePaiementId());
        r.setNumeroOrdre(e.getNumeroOrdre());
        r.setDateOrdre(e.getDateOrdre());
        r.setObjet(e.getObjet());
        r.setMontant(e.getMontant());
        r.setDeviseId(e.getDeviseId());
        r.setReferencePaiement(e.getReferencePaiement());
        r.setDateEcheance(e.getDateEcheance());
        r.setStatut(e.getStatut());
        r.setPreparePar(e.getPreparePar());
        r.setAutorisePar(e.getAutorisePar());
        r.setDateAutorisation(e.getDateAutorisation());
        r.setRejetePar(e.getRejetePar());
        r.setMotifRejet(e.getMotifRejet());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(OrdrePaiement e) {
        return new OptionResponse(e.getId(), e.getNumeroOrdre(), e.getObjet());
    }

    @Override
    public void applyDefaults(OrdrePaiement e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceBudgetaireId() == null) {
            e.setExerciceBudgetaireId(ctx.exerciceBudgetaireId());
        }
        if (e.getPreparePar() == null) {
            e.setPreparePar(ctx.utilisateurId());
        }
        if (e.getNumeroOrdre() == null || e.getNumeroOrdre().isBlank()) {
            e.setNumeroOrdre(ctx.prochainNumero("ordres_paiement"));
        }
    }

    @Override
    public String statutOf(OrdrePaiement e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(OrdrePaiement e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(OrdrePaiement e) {
        return e.getEntiteId();
    }
}
