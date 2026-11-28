// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.mapper;

import bi.cefore.rusi.referentiel.dto.request.CategorieTaxeRequest;
import bi.cefore.rusi.referentiel.dto.response.CategorieTaxeResponse;
import bi.cefore.rusi.referentiel.entity.CategorieTaxe;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour catégories taxes.
 */
@Component
public class CategorieTaxeMapper implements EntityMapper<CategorieTaxe, CategorieTaxeRequest, CategorieTaxeResponse> {

    @Override
    public CategorieTaxe toEntity(CategorieTaxeRequest req) {
        CategorieTaxe e = new CategorieTaxe();
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(CategorieTaxe e, CategorieTaxeRequest req) {
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public CategorieTaxeResponse toResponse(CategorieTaxe e) {
        CategorieTaxeResponse r = new CategorieTaxeResponse();
        r.setId(e.getId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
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
    public OptionResponse toOption(CategorieTaxe e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(CategorieTaxe e, AutoFillContext ctx) {

    }

    @Override
    public String statutOf(CategorieTaxe e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(CategorieTaxe e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }
}
