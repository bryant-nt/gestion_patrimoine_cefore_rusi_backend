// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.mapper;

import bi.cefore.rusi.referentiel.dto.request.CategorieImmobilisationRequest;
import bi.cefore.rusi.referentiel.dto.response.CategorieImmobilisationResponse;
import bi.cefore.rusi.referentiel.entity.CategorieImmobilisation;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour catégories immobilisations.
 */
@Component
public class CategorieImmobilisationMapper implements EntityMapper<CategorieImmobilisation, CategorieImmobilisationRequest, CategorieImmobilisationResponse> {

    @Override
    public CategorieImmobilisation toEntity(CategorieImmobilisationRequest req) {
        CategorieImmobilisation e = new CategorieImmobilisation();
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDureeAmortissementMois() != null) {
            e.setDureeAmortissementMois(req.getDureeAmortissementMois());
        }
        if (req.getMethodeAmortissement() != null) {
            e.setMethodeAmortissement(req.getMethodeAmortissement());
        }
        if (req.getCompteImmobilisationId() != null) {
            e.setCompteImmobilisationId(req.getCompteImmobilisationId());
        }
        if (req.getCompteAmortissementId() != null) {
            e.setCompteAmortissementId(req.getCompteAmortissementId());
        }
        if (req.getCompteChargeId() != null) {
            e.setCompteChargeId(req.getCompteChargeId());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(CategorieImmobilisation e, CategorieImmobilisationRequest req) {
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDureeAmortissementMois(req.getDureeAmortissementMois());
        e.setMethodeAmortissement(req.getMethodeAmortissement());
        e.setCompteImmobilisationId(req.getCompteImmobilisationId());
        e.setCompteAmortissementId(req.getCompteAmortissementId());
        e.setCompteChargeId(req.getCompteChargeId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public CategorieImmobilisationResponse toResponse(CategorieImmobilisation e) {
        CategorieImmobilisationResponse r = new CategorieImmobilisationResponse();
        r.setId(e.getId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDureeAmortissementMois(e.getDureeAmortissementMois());
        r.setMethodeAmortissement(e.getMethodeAmortissement());
        r.setCompteImmobilisationId(e.getCompteImmobilisationId());
        r.setCompteAmortissementId(e.getCompteAmortissementId());
        r.setCompteChargeId(e.getCompteChargeId());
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
    public OptionResponse toOption(CategorieImmobilisation e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(CategorieImmobilisation e, AutoFillContext ctx) {

    }

    @Override
    public String statutOf(CategorieImmobilisation e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(CategorieImmobilisation e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }
}
