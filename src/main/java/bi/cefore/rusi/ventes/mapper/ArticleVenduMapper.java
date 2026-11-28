// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.ventes.dto.request.ArticleVenduRequest;
import bi.cefore.rusi.ventes.dto.response.ArticleVenduResponse;
import bi.cefore.rusi.ventes.entity.ArticleVendu;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour articles vendus.
 */
@Component
public class ArticleVenduMapper implements EntityMapper<ArticleVendu, ArticleVenduRequest, ArticleVenduResponse> {

    @Override
    public ArticleVendu toEntity(ArticleVenduRequest req) {
        ArticleVendu e = new ArticleVendu();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getArticleId() != null) {
            e.setArticleId(req.getArticleId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getDesignation() != null) {
            e.setDesignation(req.getDesignation());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getCategorie() != null) {
            e.setCategorie(req.getCategorie());
        }
        if (req.getPrixVente() != null) {
            e.setPrixVente(req.getPrixVente());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getUniteMesureId() != null) {
            e.setUniteMesureId(req.getUniteMesureId());
        }
        if (req.getTauxTaxeId() != null) {
            e.setTauxTaxeId(req.getTauxTaxeId());
        }
        if (req.getCompteComptableId() != null) {
            e.setCompteComptableId(req.getCompteComptableId());
        }
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
        return e;
    }

    @Override
    public void updateEntity(ArticleVendu e, ArticleVenduRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        e.setArticleId(req.getArticleId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getDesignation() != null) {
            e.setDesignation(req.getDesignation());
        }
        e.setDescription(req.getDescription());
        e.setCategorie(req.getCategorie());
        if (req.getPrixVente() != null) {
            e.setPrixVente(req.getPrixVente());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        e.setUniteMesureId(req.getUniteMesureId());
        e.setTauxTaxeId(req.getTauxTaxeId());
        e.setCompteComptableId(req.getCompteComptableId());
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
    }

    @Override
    public ArticleVenduResponse toResponse(ArticleVendu e) {
        ArticleVenduResponse r = new ArticleVenduResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setArticleId(e.getArticleId());
        r.setCode(e.getCode());
        r.setDesignation(e.getDesignation());
        r.setDescription(e.getDescription());
        r.setCategorie(e.getCategorie());
        r.setPrixVente(e.getPrixVente());
        r.setDeviseId(e.getDeviseId());
        r.setUniteMesureId(e.getUniteMesureId());
        r.setTauxTaxeId(e.getTauxTaxeId());
        r.setCompteComptableId(e.getCompteComptableId());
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
    public OptionResponse toOption(ArticleVendu e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getDesignation());
    }

    @Override
    public void applyDefaults(ArticleVendu e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(ArticleVendu e) {
        return e.getEntiteId();
    }
}
