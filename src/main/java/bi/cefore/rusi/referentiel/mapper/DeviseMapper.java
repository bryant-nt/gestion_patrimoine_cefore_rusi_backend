// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.mapper;

import bi.cefore.rusi.referentiel.dto.request.DeviseRequest;
import bi.cefore.rusi.referentiel.dto.response.DeviseResponse;
import bi.cefore.rusi.referentiel.entity.Devise;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour devises.
 */
@Component
public class DeviseMapper implements EntityMapper<Devise, DeviseRequest, DeviseResponse> {

    @Override
    public Devise toEntity(DeviseRequest req) {
        Devise e = new Devise();
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getSymbole() != null) {
            e.setSymbole(req.getSymbole());
        }
        if (req.getNombreDecimales() != null) {
            e.setNombreDecimales(req.getNombreDecimales());
        }
        if (req.getModeArrondi() != null) {
            e.setModeArrondi(req.getModeArrondi());
        }
        if (req.getEstDeviseBase() != null) {
            e.setEstDeviseBase(req.getEstDeviseBase());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(Devise e, DeviseRequest req) {
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setSymbole(req.getSymbole());
        if (req.getNombreDecimales() != null) {
            e.setNombreDecimales(req.getNombreDecimales());
        }
        if (req.getModeArrondi() != null) {
            e.setModeArrondi(req.getModeArrondi());
        }
        if (req.getEstDeviseBase() != null) {
            e.setEstDeviseBase(req.getEstDeviseBase());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public DeviseResponse toResponse(Devise e) {
        DeviseResponse r = new DeviseResponse();
        r.setId(e.getId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setSymbole(e.getSymbole());
        r.setNombreDecimales(e.getNombreDecimales());
        r.setModeArrondi(e.getModeArrondi());
        r.setEstDeviseBase(e.getEstDeviseBase());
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
    public OptionResponse toOption(Devise e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(Devise e, AutoFillContext ctx) {

    }

    @Override
    public String statutOf(Devise e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(Devise e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }
}
