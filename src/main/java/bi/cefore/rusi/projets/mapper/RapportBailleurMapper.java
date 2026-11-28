// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.projets.mapper;

import bi.cefore.rusi.projets.dto.request.RapportBailleurRequest;
import bi.cefore.rusi.projets.dto.response.RapportBailleurResponse;
import bi.cefore.rusi.projets.entity.RapportBailleur;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour rapports bailleurs.
 */
@Component
public class RapportBailleurMapper implements EntityMapper<RapportBailleur, RapportBailleurRequest, RapportBailleurResponse> {

    @Override
    public RapportBailleur toEntity(RapportBailleurRequest req) {
        RapportBailleur e = new RapportBailleur();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getConventionFinancementId() != null) {
            e.setConventionFinancementId(req.getConventionFinancementId());
        }
        if (req.getProjetId() != null) {
            e.setProjetId(req.getProjetId());
        }
        if (req.getNumeroRapport() != null) {
            e.setNumeroRapport(req.getNumeroRapport());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypeRapport() != null) {
            e.setTypeRapport(req.getTypeRapport());
        }
        if (req.getPeriodeDebut() != null) {
            e.setPeriodeDebut(req.getPeriodeDebut());
        }
        if (req.getPeriodeFin() != null) {
            e.setPeriodeFin(req.getPeriodeFin());
        }
        if (req.getDatePrevueTransmission() != null) {
            e.setDatePrevueTransmission(req.getDatePrevueTransmission());
        }
        if (req.getDateTransmission() != null) {
            e.setDateTransmission(req.getDateTransmission());
        }
        if (req.getMontantFinancementRecu() != null) {
            e.setMontantFinancementRecu(req.getMontantFinancementRecu());
        }
        if (req.getMontantDepenses() != null) {
            e.setMontantDepenses(req.getMontantDepenses());
        }
        if (req.getMontantDepensesEligibles() != null) {
            e.setMontantDepensesEligibles(req.getMontantDepensesEligibles());
        }
        if (req.getTauxExecutionFinanciere() != null) {
            e.setTauxExecutionFinanciere(req.getTauxExecutionFinanciere());
        }
        if (req.getSyntheseActivites() != null) {
            e.setSyntheseActivites(req.getSyntheseActivites());
        }
        if (req.getResultatsObtenus() != null) {
            e.setResultatsObtenus(req.getResultatsObtenus());
        }
        if (req.getDifficultesRencontrees() != null) {
            e.setDifficultesRencontrees(req.getDifficultesRencontrees());
        }
        if (req.getRecommandations() != null) {
            e.setRecommandations(req.getRecommandations());
        }
        if (req.getDocumentId() != null) {
            e.setDocumentId(req.getDocumentId());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getPreparePar() != null) {
            e.setPreparePar(req.getPreparePar());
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
    public void updateEntity(RapportBailleur e, RapportBailleurRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getConventionFinancementId() != null) {
            e.setConventionFinancementId(req.getConventionFinancementId());
        }
        e.setProjetId(req.getProjetId());
        if (req.getNumeroRapport() != null) {
            e.setNumeroRapport(req.getNumeroRapport());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypeRapport() != null) {
            e.setTypeRapport(req.getTypeRapport());
        }
        if (req.getPeriodeDebut() != null) {
            e.setPeriodeDebut(req.getPeriodeDebut());
        }
        if (req.getPeriodeFin() != null) {
            e.setPeriodeFin(req.getPeriodeFin());
        }
        e.setDatePrevueTransmission(req.getDatePrevueTransmission());
        e.setDateTransmission(req.getDateTransmission());
        if (req.getMontantFinancementRecu() != null) {
            e.setMontantFinancementRecu(req.getMontantFinancementRecu());
        }
        if (req.getMontantDepenses() != null) {
            e.setMontantDepenses(req.getMontantDepenses());
        }
        if (req.getMontantDepensesEligibles() != null) {
            e.setMontantDepensesEligibles(req.getMontantDepensesEligibles());
        }
        e.setTauxExecutionFinanciere(req.getTauxExecutionFinanciere());
        e.setSyntheseActivites(req.getSyntheseActivites());
        e.setResultatsObtenus(req.getResultatsObtenus());
        e.setDifficultesRencontrees(req.getDifficultesRencontrees());
        e.setRecommandations(req.getRecommandations());
        e.setDocumentId(req.getDocumentId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setPreparePar(req.getPreparePar());
        e.setValidePar(req.getValidePar());
        e.setDateValidation(req.getDateValidation());
    }

    @Override
    public RapportBailleurResponse toResponse(RapportBailleur e) {
        RapportBailleurResponse r = new RapportBailleurResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setConventionFinancementId(e.getConventionFinancementId());
        r.setProjetId(e.getProjetId());
        r.setNumeroRapport(e.getNumeroRapport());
        r.setLibelle(e.getLibelle());
        r.setTypeRapport(e.getTypeRapport());
        r.setPeriodeDebut(e.getPeriodeDebut());
        r.setPeriodeFin(e.getPeriodeFin());
        r.setDatePrevueTransmission(e.getDatePrevueTransmission());
        r.setDateTransmission(e.getDateTransmission());
        r.setMontantFinancementRecu(e.getMontantFinancementRecu());
        r.setMontantDepenses(e.getMontantDepenses());
        r.setMontantDepensesEligibles(e.getMontantDepensesEligibles());
        r.setTauxExecutionFinanciere(e.getTauxExecutionFinanciere());
        r.setSyntheseActivites(e.getSyntheseActivites());
        r.setResultatsObtenus(e.getResultatsObtenus());
        r.setDifficultesRencontrees(e.getDifficultesRencontrees());
        r.setRecommandations(e.getRecommandations());
        r.setDocumentId(e.getDocumentId());
        r.setStatut(e.getStatut());
        r.setPreparePar(e.getPreparePar());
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
    public OptionResponse toOption(RapportBailleur e) {
        return new OptionResponse(e.getId(), e.getNumeroRapport(), e.getLibelle());
    }

    @Override
    public void applyDefaults(RapportBailleur e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getPreparePar() == null) {
            e.setPreparePar(ctx.utilisateurId());
        }
        if (e.getNumeroRapport() == null || e.getNumeroRapport().isBlank()) {
            e.setNumeroRapport(ctx.prochainNumero("rapports_bailleurs"));
        }
    }

    @Override
    public String statutOf(RapportBailleur e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(RapportBailleur e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(RapportBailleur e) {
        return e.getEntiteId();
    }
}
