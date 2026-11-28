// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.mapper;

import bi.cefore.rusi.referentiel.dto.request.CategorieArticleRequest;
import bi.cefore.rusi.referentiel.dto.response.CategorieArticleResponse;
import bi.cefore.rusi.referentiel.entity.CategorieArticle;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour catégories articles.
 */
@Component
public class CategorieArticleMapper implements EntityMapper<CategorieArticle, CategorieArticleRequest, CategorieArticleResponse> {

    @Override
    public CategorieArticle toEntity(CategorieArticleRequest req) {
        CategorieArticle e = new CategorieArticle();
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getCategorieParentId() != null) {
            e.setCategorieParentId(req.getCategorieParentId());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(CategorieArticle e, CategorieArticleRequest req) {
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        e.setCategorieParentId(req.getCategorieParentId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public CategorieArticleResponse toResponse(CategorieArticle e) {
        CategorieArticleResponse r = new CategorieArticleResponse();
        r.setId(e.getId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setCategorieParentId(e.getCategorieParentId());
        r.setStatut(e.getStatut());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(CategorieArticle e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(CategorieArticle e, AutoFillContext ctx) {

    }

    @Override
    public String statutOf(CategorieArticle e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(CategorieArticle e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }
}
