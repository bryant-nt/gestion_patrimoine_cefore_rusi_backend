// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.stocks.dto.request.HistoriqueValorisationRequest;
import bi.cefore.rusi.stocks.dto.response.HistoriqueValorisationResponse;
import bi.cefore.rusi.stocks.entity.HistoriqueValorisation;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour historique valorisation.
 */
@Component
public class HistoriqueValorisationMapper implements EntityMapper<HistoriqueValorisation, HistoriqueValorisationRequest, HistoriqueValorisationResponse> {

    @Override
    public HistoriqueValorisation toEntity(HistoriqueValorisationRequest req) {
        HistoriqueValorisation e = new HistoriqueValorisation();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        if (req.getArticleId() != null) {
            e.setArticleId(req.getArticleId());
        }
        if (req.getEntrepotId() != null) {
            e.setEntrepotId(req.getEntrepotId());
        }
        if (req.getMethodeValorisationId() != null) {
            e.setMethodeValorisationId(req.getMethodeValorisationId());
        }
        if (req.getDateValorisation() != null) {
            e.setDateValorisation(req.getDateValorisation());
        }
        if (req.getQuantiteStock() != null) {
            e.setQuantiteStock(req.getQuantiteStock());
        }
        if (req.getCoutUnitaire() != null) {
            e.setCoutUnitaire(req.getCoutUnitaire());
        }
        if (req.getValeurTotale() != null) {
            e.setValeurTotale(req.getValeurTotale());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getReferenceOperation() != null) {
            e.setReferenceOperation(req.getReferenceOperation());
        }
        if (req.getCalculePar() != null) {
            e.setCalculePar(req.getCalculePar());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        return e;
    }

    @Override
    public void updateEntity(HistoriqueValorisation e, HistoriqueValorisationRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        if (req.getArticleId() != null) {
            e.setArticleId(req.getArticleId());
        }
        if (req.getEntrepotId() != null) {
            e.setEntrepotId(req.getEntrepotId());
        }
        if (req.getMethodeValorisationId() != null) {
            e.setMethodeValorisationId(req.getMethodeValorisationId());
        }
        if (req.getDateValorisation() != null) {
            e.setDateValorisation(req.getDateValorisation());
        }
        if (req.getQuantiteStock() != null) {
            e.setQuantiteStock(req.getQuantiteStock());
        }
        if (req.getCoutUnitaire() != null) {
            e.setCoutUnitaire(req.getCoutUnitaire());
        }
        if (req.getValeurTotale() != null) {
            e.setValeurTotale(req.getValeurTotale());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        e.setReferenceOperation(req.getReferenceOperation());
        if (req.getCalculePar() != null) {
            e.setCalculePar(req.getCalculePar());
        }
        e.setObservation(req.getObservation());
    }

    @Override
    public HistoriqueValorisationResponse toResponse(HistoriqueValorisation e) {
        HistoriqueValorisationResponse r = new HistoriqueValorisationResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceComptableId(e.getExerciceComptableId());
        r.setArticleId(e.getArticleId());
        r.setEntrepotId(e.getEntrepotId());
        r.setMethodeValorisationId(e.getMethodeValorisationId());
        r.setDateValorisation(e.getDateValorisation());
        r.setQuantiteStock(e.getQuantiteStock());
        r.setCoutUnitaire(e.getCoutUnitaire());
        r.setValeurTotale(e.getValeurTotale());
        r.setDeviseId(e.getDeviseId());
        r.setReferenceOperation(e.getReferenceOperation());
        r.setCalculePar(e.getCalculePar());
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
    public OptionResponse toOption(HistoriqueValorisation e) {
        return new OptionResponse(e.getId(), null, e.getReferenceOperation());
    }

    @Override
    public void applyDefaults(HistoriqueValorisation e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceComptableId() == null) {
            e.setExerciceComptableId(ctx.exerciceComptableId());
        }
        if (e.getDateValorisation() == null) {
            e.setDateValorisation(LocalDateTime.now());
        }
        if (e.getCalculePar() == null) {
            e.setCalculePar(ctx.utilisateurId());
        }
    }

    @Override
    public Long entiteOf(HistoriqueValorisation e) {
        return e.getEntiteId();
    }
}
