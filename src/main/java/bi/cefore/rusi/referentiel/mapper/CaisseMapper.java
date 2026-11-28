// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.mapper;

import bi.cefore.rusi.referentiel.dto.request.CaisseRequest;
import bi.cefore.rusi.referentiel.dto.response.CaisseResponse;
import bi.cefore.rusi.referentiel.entity.Caisse;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour caisses.
 */
@Component
public class CaisseMapper implements EntityMapper<Caisse, CaisseRequest, CaisseResponse> {

    @Override
    public Caisse toEntity(CaisseRequest req) {
        Caisse e = new Caisse();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getCompteComptableId() != null) {
            e.setCompteComptableId(req.getCompteComptableId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getLieu() != null) {
            e.setLieu(req.getLieu());
        }
        if (req.getSoldeInitial() != null) {
            e.setSoldeInitial(req.getSoldeInitial());
        }
        if (req.getPlafond() != null) {
            e.setPlafond(req.getPlafond());
        }
        if (req.getResponsableId() != null) {
            e.setResponsableId(req.getResponsableId());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(Caisse e, CaisseRequest req) {
        e.setEntiteId(req.getEntiteId());
        e.setDeviseId(req.getDeviseId());
        e.setCompteComptableId(req.getCompteComptableId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setLieu(req.getLieu());
        if (req.getSoldeInitial() != null) {
            e.setSoldeInitial(req.getSoldeInitial());
        }
        e.setPlafond(req.getPlafond());
        e.setResponsableId(req.getResponsableId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public CaisseResponse toResponse(Caisse e) {
        CaisseResponse r = new CaisseResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setDeviseId(e.getDeviseId());
        r.setCompteComptableId(e.getCompteComptableId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setLieu(e.getLieu());
        r.setSoldeInitial(e.getSoldeInitial());
        r.setPlafond(e.getPlafond());
        r.setResponsableId(e.getResponsableId());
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
    public OptionResponse toOption(Caisse e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(Caisse e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(Caisse e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(Caisse e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }

    @Override
    public Long entiteOf(Caisse e) {
        return e.getEntiteId();
    }
}
