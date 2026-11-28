// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.mapper;

import bi.cefore.rusi.comptabilite.dto.request.AuxiliaireComptableRequest;
import bi.cefore.rusi.comptabilite.dto.response.AuxiliaireComptableResponse;
import bi.cefore.rusi.comptabilite.entity.AuxiliaireComptable;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour auxiliaires comptables.
 */
@Component
public class AuxiliaireComptableMapper implements EntityMapper<AuxiliaireComptable, AuxiliaireComptableRequest, AuxiliaireComptableResponse> {

    @Override
    public AuxiliaireComptable toEntity(AuxiliaireComptableRequest req) {
        AuxiliaireComptable e = new AuxiliaireComptable();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCompteCollectifId() != null) {
            e.setCompteCollectifId(req.getCompteCollectifId());
        }
        if (req.getTiersId() != null) {
            e.setTiersId(req.getTiersId());
        }
        if (req.getCodeAuxiliaire() != null) {
            e.setCodeAuxiliaire(req.getCodeAuxiliaire());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDateEcheanceJours() != null) {
            e.setDateEcheanceJours(req.getDateEcheanceJours());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(AuxiliaireComptable e, AuxiliaireComptableRequest req) {
        e.setEntiteId(req.getEntiteId());
        if (req.getCompteCollectifId() != null) {
            e.setCompteCollectifId(req.getCompteCollectifId());
        }
        if (req.getTiersId() != null) {
            e.setTiersId(req.getTiersId());
        }
        if (req.getCodeAuxiliaire() != null) {
            e.setCodeAuxiliaire(req.getCodeAuxiliaire());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDateEcheanceJours() != null) {
            e.setDateEcheanceJours(req.getDateEcheanceJours());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public AuxiliaireComptableResponse toResponse(AuxiliaireComptable e) {
        AuxiliaireComptableResponse r = new AuxiliaireComptableResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCompteCollectifId(e.getCompteCollectifId());
        r.setTiersId(e.getTiersId());
        r.setCodeAuxiliaire(e.getCodeAuxiliaire());
        r.setLibelle(e.getLibelle());
        r.setDateEcheanceJours(e.getDateEcheanceJours());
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
    public OptionResponse toOption(AuxiliaireComptable e) {
        return new OptionResponse(e.getId(), null, e.getLibelle());
    }

    @Override
    public void applyDefaults(AuxiliaireComptable e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(AuxiliaireComptable e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(AuxiliaireComptable e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }

    @Override
    public Long entiteOf(AuxiliaireComptable e) {
        return e.getEntiteId();
    }
}
