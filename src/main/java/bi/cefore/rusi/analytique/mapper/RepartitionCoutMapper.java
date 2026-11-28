// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.analytique.mapper;

import bi.cefore.rusi.analytique.dto.request.RepartitionCoutRequest;
import bi.cefore.rusi.analytique.dto.response.RepartitionCoutResponse;
import bi.cefore.rusi.analytique.entity.RepartitionCout;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour répartitions coûts.
 */
@Component
public class RepartitionCoutMapper implements EntityMapper<RepartitionCout, RepartitionCoutRequest, RepartitionCoutResponse> {

    @Override
    public RepartitionCout toEntity(RepartitionCoutRequest req) {
        RepartitionCout e = new RepartitionCout();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        if (req.getNumeroRepartition() != null) {
            e.setNumeroRepartition(req.getNumeroRepartition());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDateRepartition() != null) {
            e.setDateRepartition(req.getDateRepartition());
        }
        if (req.getTypeCout() != null) {
            e.setTypeCout(req.getTypeCout());
        }
        if (req.getMontantTotal() != null) {
            e.setMontantTotal(req.getMontantTotal());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getMethodeRepartition() != null) {
            e.setMethodeRepartition(req.getMethodeRepartition());
        }
        if (req.getBaseRepartition() != null) {
            e.setBaseRepartition(req.getBaseRepartition());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getPieceComptableId() != null) {
            e.setPieceComptableId(req.getPieceComptableId());
        }
        if (req.getCreePar() != null) {
            e.setCreePar(req.getCreePar());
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
    public void updateEntity(RepartitionCout e, RepartitionCoutRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        if (req.getNumeroRepartition() != null) {
            e.setNumeroRepartition(req.getNumeroRepartition());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDateRepartition() != null) {
            e.setDateRepartition(req.getDateRepartition());
        }
        if (req.getTypeCout() != null) {
            e.setTypeCout(req.getTypeCout());
        }
        if (req.getMontantTotal() != null) {
            e.setMontantTotal(req.getMontantTotal());
        }
        e.setDeviseId(req.getDeviseId());
        if (req.getMethodeRepartition() != null) {
            e.setMethodeRepartition(req.getMethodeRepartition());
        }
        e.setBaseRepartition(req.getBaseRepartition());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setPieceComptableId(req.getPieceComptableId());
        e.setCreePar(req.getCreePar());
        e.setValidePar(req.getValidePar());
        e.setDateValidation(req.getDateValidation());
    }

    @Override
    public RepartitionCoutResponse toResponse(RepartitionCout e) {
        RepartitionCoutResponse r = new RepartitionCoutResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceComptableId(e.getExerciceComptableId());
        r.setNumeroRepartition(e.getNumeroRepartition());
        r.setLibelle(e.getLibelle());
        r.setDateRepartition(e.getDateRepartition());
        r.setTypeCout(e.getTypeCout());
        r.setMontantTotal(e.getMontantTotal());
        r.setDeviseId(e.getDeviseId());
        r.setMethodeRepartition(e.getMethodeRepartition());
        r.setBaseRepartition(e.getBaseRepartition());
        r.setStatut(e.getStatut());
        r.setPieceComptableId(e.getPieceComptableId());
        r.setCreePar(e.getCreePar());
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
    public OptionResponse toOption(RepartitionCout e) {
        return new OptionResponse(e.getId(), e.getNumeroRepartition(), e.getLibelle());
    }

    @Override
    public void applyDefaults(RepartitionCout e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceComptableId() == null) {
            e.setExerciceComptableId(ctx.exerciceComptableId());
        }
        if (e.getCreePar() == null) {
            e.setCreePar(ctx.utilisateurId());
        }
        if (e.getNumeroRepartition() == null || e.getNumeroRepartition().isBlank()) {
            e.setNumeroRepartition(ctx.prochainNumero("repartitions_couts"));
        }
    }

    @Override
    public String statutOf(RepartitionCout e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(RepartitionCout e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(RepartitionCout e) {
        return e.getEntiteId();
    }
}
