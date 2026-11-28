// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.projets.mapper;

import bi.cefore.rusi.projets.dto.request.ConventionFinancementRequest;
import bi.cefore.rusi.projets.dto.response.ConventionFinancementResponse;
import bi.cefore.rusi.projets.entity.ConventionFinancement;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour conventions financement.
 */
@Component
public class ConventionFinancementMapper implements EntityMapper<ConventionFinancement, ConventionFinancementRequest, ConventionFinancementResponse> {

    @Override
    public ConventionFinancement toEntity(ConventionFinancementRequest req) {
        ConventionFinancement e = new ConventionFinancement();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getProjetId() != null) {
            e.setProjetId(req.getProjetId());
        }
        if (req.getBailleurId() != null) {
            e.setBailleurId(req.getBailleurId());
        }
        if (req.getNumeroConvention() != null) {
            e.setNumeroConvention(req.getNumeroConvention());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getTypeFinancement() != null) {
            e.setTypeFinancement(req.getTypeFinancement());
        }
        if (req.getDateSignature() != null) {
            e.setDateSignature(req.getDateSignature());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getMontantConvention() != null) {
            e.setMontantConvention(req.getMontantConvention());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getContrepartieNationale() != null) {
            e.setContrepartieNationale(req.getContrepartieNationale());
        }
        if (req.getConditionsFinancement() != null) {
            e.setConditionsFinancement(req.getConditionsFinancement());
        }
        if (req.getPeriodiciteRapport() != null) {
            e.setPeriodiciteRapport(req.getPeriodiciteRapport());
        }
        if (req.getDocumentId() != null) {
            e.setDocumentId(req.getDocumentId());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getCreePar() != null) {
            e.setCreePar(req.getCreePar());
        }
        if (req.getValidePar() != null) {
            e.setValidePar(req.getValidePar());
        }
        return e;
    }

    @Override
    public void updateEntity(ConventionFinancement e, ConventionFinancementRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        e.setProjetId(req.getProjetId());
        if (req.getBailleurId() != null) {
            e.setBailleurId(req.getBailleurId());
        }
        if (req.getNumeroConvention() != null) {
            e.setNumeroConvention(req.getNumeroConvention());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        if (req.getTypeFinancement() != null) {
            e.setTypeFinancement(req.getTypeFinancement());
        }
        e.setDateSignature(req.getDateSignature());
        e.setDateDebut(req.getDateDebut());
        e.setDateFin(req.getDateFin());
        if (req.getMontantConvention() != null) {
            e.setMontantConvention(req.getMontantConvention());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getContrepartieNationale() != null) {
            e.setContrepartieNationale(req.getContrepartieNationale());
        }
        e.setConditionsFinancement(req.getConditionsFinancement());
        e.setPeriodiciteRapport(req.getPeriodiciteRapport());
        e.setDocumentId(req.getDocumentId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setCreePar(req.getCreePar());
        e.setValidePar(req.getValidePar());
    }

    @Override
    public ConventionFinancementResponse toResponse(ConventionFinancement e) {
        ConventionFinancementResponse r = new ConventionFinancementResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setProjetId(e.getProjetId());
        r.setBailleurId(e.getBailleurId());
        r.setNumeroConvention(e.getNumeroConvention());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setTypeFinancement(e.getTypeFinancement());
        r.setDateSignature(e.getDateSignature());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setMontantConvention(e.getMontantConvention());
        r.setDeviseId(e.getDeviseId());
        r.setContrepartieNationale(e.getContrepartieNationale());
        r.setConditionsFinancement(e.getConditionsFinancement());
        r.setPeriodiciteRapport(e.getPeriodiciteRapport());
        r.setDocumentId(e.getDocumentId());
        r.setStatut(e.getStatut());
        r.setCreePar(e.getCreePar());
        r.setValidePar(e.getValidePar());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(ConventionFinancement e) {
        return new OptionResponse(e.getId(), e.getNumeroConvention(), e.getLibelle());
    }

    @Override
    public void applyDefaults(ConventionFinancement e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getCreePar() == null) {
            e.setCreePar(ctx.utilisateurId());
        }
        if (e.getNumeroConvention() == null || e.getNumeroConvention().isBlank()) {
            e.setNumeroConvention(ctx.prochainNumero("conventions_financement"));
        }
    }

    @Override
    public String statutOf(ConventionFinancement e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(ConventionFinancement e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(ConventionFinancement e) {
        return e.getEntiteId();
    }
}
