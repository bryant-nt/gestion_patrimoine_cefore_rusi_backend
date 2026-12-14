// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.stocks.dto.request.ArticleRequest;
import bi.cefore.rusi.stocks.dto.response.ArticleResponse;
import bi.cefore.rusi.stocks.entity.Article;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour articles.
 */
@Component
public class ArticleMapper implements EntityMapper<Article, ArticleRequest, ArticleResponse> {

    @Override
    public Article toEntity(ArticleRequest req) {
        Article e = new Article();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCategorieArticleId() != null) {
            e.setCategorieArticleId(req.getCategorieArticleId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getCodeAnalytique() != null) {
            e.setCodeAnalytique(req.getCodeAnalytique());
        }
        if (req.getDesignation() != null) {
            e.setDesignation(req.getDesignation());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getReferenceFabricant() != null) {
            e.setReferenceFabricant(req.getReferenceFabricant());
        }
        if (req.getCodeBarres() != null) {
            e.setCodeBarres(req.getCodeBarres());
        }
        if (req.getUniteMesureId() != null) {
            e.setUniteMesureId(req.getUniteMesureId());
        }
        if (req.getPrixAchatReference() != null) {
            e.setPrixAchatReference(req.getPrixAchatReference());
        }
        if (req.getPrixVenteReference() != null) {
            e.setPrixVenteReference(req.getPrixVenteReference());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getStockMinimum() != null) {
            e.setStockMinimum(req.getStockMinimum());
        }
        if (req.getStockMaximum() != null) {
            e.setStockMaximum(req.getStockMaximum());
        }
        if (req.getStockSecurite() != null) {
            e.setStockSecurite(req.getStockSecurite());
        }
        if (req.getEstStockable() != null) {
            e.setEstStockable(req.getEstStockable());
        }
        if (req.getEstPerissable() != null) {
            e.setEstPerissable(req.getEstPerissable());
        }
        if (req.getGestionParLot() != null) {
            e.setGestionParLot(req.getGestionParLot());
        }
        if (req.getGestionParSerie() != null) {
            e.setGestionParSerie(req.getGestionParSerie());
        }
        if (req.getCompteStockId() != null) {
            e.setCompteStockId(req.getCompteStockId());
        }
        if (req.getCompteChargeId() != null) {
            e.setCompteChargeId(req.getCompteChargeId());
        }
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
        return e;
    }

    @Override
    public void updateEntity(Article e, ArticleRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        e.setCategorieArticleId(req.getCategorieArticleId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getCodeAnalytique() != null) {
            e.setCodeAnalytique(req.getCodeAnalytique());
        }
        if (req.getDesignation() != null) {
            e.setDesignation(req.getDesignation());
        }
        e.setDescription(req.getDescription());
        e.setReferenceFabricant(req.getReferenceFabricant());
        e.setCodeBarres(req.getCodeBarres());
        if (req.getUniteMesureId() != null) {
            e.setUniteMesureId(req.getUniteMesureId());
        }
        if (req.getPrixAchatReference() != null) {
            e.setPrixAchatReference(req.getPrixAchatReference());
        }
        if (req.getPrixVenteReference() != null) {
            e.setPrixVenteReference(req.getPrixVenteReference());
        }
        e.setDeviseId(req.getDeviseId());
        if (req.getStockMinimum() != null) {
            e.setStockMinimum(req.getStockMinimum());
        }
        e.setStockMaximum(req.getStockMaximum());
        if (req.getStockSecurite() != null) {
            e.setStockSecurite(req.getStockSecurite());
        }
        if (req.getEstStockable() != null) {
            e.setEstStockable(req.getEstStockable());
        }
        if (req.getEstPerissable() != null) {
            e.setEstPerissable(req.getEstPerissable());
        }
        if (req.getGestionParLot() != null) {
            e.setGestionParLot(req.getGestionParLot());
        }
        if (req.getGestionParSerie() != null) {
            e.setGestionParSerie(req.getGestionParSerie());
        }
        e.setCompteStockId(req.getCompteStockId());
        e.setCompteChargeId(req.getCompteChargeId());
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
    }

    @Override
    public ArticleResponse toResponse(Article e) {
        ArticleResponse r = new ArticleResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCategorieArticleId(e.getCategorieArticleId());
        r.setCode(e.getCode());
        r.setCodeAnalytique(e.getCodeAnalytique());
        r.setDesignation(e.getDesignation());
        r.setDescription(e.getDescription());
        r.setReferenceFabricant(e.getReferenceFabricant());
        r.setCodeBarres(e.getCodeBarres());
        r.setUniteMesureId(e.getUniteMesureId());
        r.setPrixAchatReference(e.getPrixAchatReference());
        r.setPrixVenteReference(e.getPrixVenteReference());
        r.setDeviseId(e.getDeviseId());
        r.setStockMinimum(e.getStockMinimum());
        r.setStockMaximum(e.getStockMaximum());
        r.setStockSecurite(e.getStockSecurite());
        r.setEstStockable(e.getEstStockable());
        r.setEstPerissable(e.getEstPerissable());
        r.setGestionParLot(e.getGestionParLot());
        r.setGestionParSerie(e.getGestionParSerie());
        r.setCompteStockId(e.getCompteStockId());
        r.setCompteChargeId(e.getCompteChargeId());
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
    public OptionResponse toOption(Article e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getDesignation());
    }

    @Override
    public void applyDefaults(Article e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(Article e) {
        return e.getEntiteId();
    }
}
