// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.tresorerie.dto.request.OuvertureCaisseRequest;
import bi.cefore.rusi.tresorerie.dto.response.OuvertureCaisseResponse;
import bi.cefore.rusi.tresorerie.entity.OuvertureCaisse;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour ouvertures caisses.
 */
@Component
public class OuvertureCaisseMapper implements EntityMapper<OuvertureCaisse, OuvertureCaisseRequest, OuvertureCaisseResponse> {

    @Override
    public OuvertureCaisse toEntity(OuvertureCaisseRequest req) {
        OuvertureCaisse e = new OuvertureCaisse();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCaisseId() != null) {
            e.setCaisseId(req.getCaisseId());
        }
        if (req.getDateOuverture() != null) {
            e.setDateOuverture(req.getDateOuverture());
        }
        if (req.getSoldeInitial() != null) {
            e.setSoldeInitial(req.getSoldeInitial());
        }
        if (req.getMontantFondCaisse() != null) {
            e.setMontantFondCaisse(req.getMontantFondCaisse());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getResponsableId() != null) {
            e.setResponsableId(req.getResponsableId());
        }
        if (req.getOuvertPar() != null) {
            e.setOuvertPar(req.getOuvertPar());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getObservations() != null) {
            e.setObservations(req.getObservations());
        }
        return e;
    }

    @Override
    public void updateEntity(OuvertureCaisse e, OuvertureCaisseRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        e.setCaisseId(req.getCaisseId());
        if (req.getDateOuverture() != null) {
            e.setDateOuverture(req.getDateOuverture());
        }
        if (req.getSoldeInitial() != null) {
            e.setSoldeInitial(req.getSoldeInitial());
        }
        if (req.getMontantFondCaisse() != null) {
            e.setMontantFondCaisse(req.getMontantFondCaisse());
        }
        e.setDeviseId(req.getDeviseId());
        e.setResponsableId(req.getResponsableId());
        e.setOuvertPar(req.getOuvertPar());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setObservations(req.getObservations());
    }

    @Override
    public OuvertureCaisseResponse toResponse(OuvertureCaisse e) {
        OuvertureCaisseResponse r = new OuvertureCaisseResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCaisseId(e.getCaisseId());
        r.setDateOuverture(e.getDateOuverture());
        r.setSoldeInitial(e.getSoldeInitial());
        r.setMontantFondCaisse(e.getMontantFondCaisse());
        r.setDeviseId(e.getDeviseId());
        r.setResponsableId(e.getResponsableId());
        r.setOuvertPar(e.getOuvertPar());
        r.setStatut(e.getStatut());
        r.setObservations(e.getObservations());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(OuvertureCaisse e) {
        return new OptionResponse(e.getId(), null, e.getStatut());
    }

    @Override
    public void applyDefaults(OuvertureCaisse e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateOuverture() == null) {
            e.setDateOuverture(LocalDateTime.now());
        }
        if (e.getOuvertPar() == null) {
            e.setOuvertPar(ctx.utilisateurId());
        }
    }

    @Override
    public String statutOf(OuvertureCaisse e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(OuvertureCaisse e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }

    @Override
    public Long entiteOf(OuvertureCaisse e) {
        return e.getEntiteId();
    }
}
