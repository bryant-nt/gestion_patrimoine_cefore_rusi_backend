// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.ventes.dto.request.ConsommationProductionRequest;
import bi.cefore.rusi.ventes.dto.response.ConsommationProductionResponse;
import bi.cefore.rusi.ventes.entity.ConsommationProduction;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour consommations production.
 */
@Component
public class ConsommationProductionMapper implements EntityMapper<ConsommationProduction, ConsommationProductionRequest, ConsommationProductionResponse> {

    @Override
    public ConsommationProduction toEntity(ConsommationProductionRequest req) {
        ConsommationProduction e = new ConsommationProduction();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getOrdreProductionId() != null) {
            e.setOrdreProductionId(req.getOrdreProductionId());
        }
        if (req.getArticleId() != null) {
            e.setArticleId(req.getArticleId());
        }
        if (req.getMouvementStockId() != null) {
            e.setMouvementStockId(req.getMouvementStockId());
        }
        if (req.getDateConsommation() != null) {
            e.setDateConsommation(req.getDateConsommation());
        }
        if (req.getQuantitePrevue() != null) {
            e.setQuantitePrevue(req.getQuantitePrevue());
        }
        if (req.getQuantiteConsommee() != null) {
            e.setQuantiteConsommee(req.getQuantiteConsommee());
        }
        if (req.getUniteMesureId() != null) {
            e.setUniteMesureId(req.getUniteMesureId());
        }
        if (req.getCoutUnitaire() != null) {
            e.setCoutUnitaire(req.getCoutUnitaire());
        }
        if (req.getCoutTotal() != null) {
            e.setCoutTotal(req.getCoutTotal());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getConsommePar() != null) {
            e.setConsommePar(req.getConsommePar());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        return e;
    }

    @Override
    public void updateEntity(ConsommationProduction e, ConsommationProductionRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getOrdreProductionId() != null) {
            e.setOrdreProductionId(req.getOrdreProductionId());
        }
        if (req.getArticleId() != null) {
            e.setArticleId(req.getArticleId());
        }
        e.setMouvementStockId(req.getMouvementStockId());
        if (req.getDateConsommation() != null) {
            e.setDateConsommation(req.getDateConsommation());
        }
        if (req.getQuantitePrevue() != null) {
            e.setQuantitePrevue(req.getQuantitePrevue());
        }
        if (req.getQuantiteConsommee() != null) {
            e.setQuantiteConsommee(req.getQuantiteConsommee());
        }
        e.setUniteMesureId(req.getUniteMesureId());
        if (req.getCoutUnitaire() != null) {
            e.setCoutUnitaire(req.getCoutUnitaire());
        }
        if (req.getCoutTotal() != null) {
            e.setCoutTotal(req.getCoutTotal());
        }
        e.setDeviseId(req.getDeviseId());
        if (req.getConsommePar() != null) {
            e.setConsommePar(req.getConsommePar());
        }
        e.setObservation(req.getObservation());
    }

    @Override
    public ConsommationProductionResponse toResponse(ConsommationProduction e) {
        ConsommationProductionResponse r = new ConsommationProductionResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setOrdreProductionId(e.getOrdreProductionId());
        r.setArticleId(e.getArticleId());
        r.setMouvementStockId(e.getMouvementStockId());
        r.setDateConsommation(e.getDateConsommation());
        r.setQuantitePrevue(e.getQuantitePrevue());
        r.setQuantiteConsommee(e.getQuantiteConsommee());
        r.setUniteMesureId(e.getUniteMesureId());
        r.setCoutUnitaire(e.getCoutUnitaire());
        r.setCoutTotal(e.getCoutTotal());
        r.setDeviseId(e.getDeviseId());
        r.setConsommePar(e.getConsommePar());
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
    public OptionResponse toOption(ConsommationProduction e) {
        return new OptionResponse(e.getId(), null, e.getObservation());
    }

    @Override
    public void applyDefaults(ConsommationProduction e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateConsommation() == null) {
            e.setDateConsommation(LocalDateTime.now());
        }
        if (e.getConsommePar() == null) {
            e.setConsommePar(ctx.utilisateurId());
        }
    }

    @Override
    public Long entiteOf(ConsommationProduction e) {
        return e.getEntiteId();
    }
}
