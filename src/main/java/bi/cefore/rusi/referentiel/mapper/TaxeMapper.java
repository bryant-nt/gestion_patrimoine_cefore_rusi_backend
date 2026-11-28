// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.mapper;

import bi.cefore.rusi.referentiel.dto.request.TaxeRequest;
import bi.cefore.rusi.referentiel.dto.response.TaxeResponse;
import bi.cefore.rusi.referentiel.entity.Taxe;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour taxes.
 */
@Component
public class TaxeMapper implements EntityMapper<Taxe, TaxeRequest, TaxeResponse> {

    @Override
    public Taxe toEntity(TaxeRequest req) {
        Taxe e = new Taxe();
        if (req.getCategorieTaxeId() != null) {
            e.setCategorieTaxeId(req.getCategorieTaxeId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTaux() != null) {
            e.setTaux(req.getTaux());
        }
        if (req.getBaseCalcul() != null) {
            e.setBaseCalcul(req.getBaseCalcul());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getEstInclusif() != null) {
            e.setEstInclusif(req.getEstInclusif());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(Taxe e, TaxeRequest req) {
        e.setCategorieTaxeId(req.getCategorieTaxeId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTaux() != null) {
            e.setTaux(req.getTaux());
        }
        if (req.getBaseCalcul() != null) {
            e.setBaseCalcul(req.getBaseCalcul());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        e.setDateFin(req.getDateFin());
        if (req.getEstInclusif() != null) {
            e.setEstInclusif(req.getEstInclusif());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public TaxeResponse toResponse(Taxe e) {
        TaxeResponse r = new TaxeResponse();
        r.setId(e.getId());
        r.setCategorieTaxeId(e.getCategorieTaxeId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setTaux(e.getTaux());
        r.setBaseCalcul(e.getBaseCalcul());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setEstInclusif(e.getEstInclusif());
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
    public OptionResponse toOption(Taxe e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(Taxe e, AutoFillContext ctx) {

    }

    @Override
    public String statutOf(Taxe e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(Taxe e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }
}
