// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.mapper;

import bi.cefore.rusi.referentiel.dto.request.UniteMesureRequest;
import bi.cefore.rusi.referentiel.dto.response.UniteMesureResponse;
import bi.cefore.rusi.referentiel.entity.UniteMesure;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour unités mesure.
 */
@Component
public class UniteMesureMapper implements EntityMapper<UniteMesure, UniteMesureRequest, UniteMesureResponse> {

    @Override
    public UniteMesure toEntity(UniteMesureRequest req) {
        UniteMesure e = new UniteMesure();
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getSymbole() != null) {
            e.setSymbole(req.getSymbole());
        }
        if (req.getTypeUnite() != null) {
            e.setTypeUnite(req.getTypeUnite());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(UniteMesure e, UniteMesureRequest req) {
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setSymbole(req.getSymbole());
        e.setTypeUnite(req.getTypeUnite());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public UniteMesureResponse toResponse(UniteMesure e) {
        UniteMesureResponse r = new UniteMesureResponse();
        r.setId(e.getId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setSymbole(e.getSymbole());
        r.setTypeUnite(e.getTypeUnite());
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
    public OptionResponse toOption(UniteMesure e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(UniteMesure e, AutoFillContext ctx) {

    }

    @Override
    public String statutOf(UniteMesure e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(UniteMesure e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }
}
