// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.mapper;

import bi.cefore.rusi.referentiel.dto.request.TiersRequest;
import bi.cefore.rusi.referentiel.dto.response.TiersResponse;
import bi.cefore.rusi.referentiel.entity.Tiers;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour tiers.
 */
@Component
public class TiersMapper implements EntityMapper<Tiers, TiersRequest, TiersResponse> {

    @Override
    public Tiers toEntity(TiersRequest req) {
        Tiers e = new Tiers();
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getTypeTiers() != null) {
            e.setTypeTiers(req.getTypeTiers());
        }
        if (req.getNature() != null) {
            e.setNature(req.getNature());
        }
        if (req.getNom() != null) {
            e.setNom(req.getNom());
        }
        if (req.getPrenom() != null) {
            e.setPrenom(req.getPrenom());
        }
        if (req.getDenomination() != null) {
            e.setDenomination(req.getDenomination());
        }
        if (req.getNumeroIdentification() != null) {
            e.setNumeroIdentification(req.getNumeroIdentification());
        }
        if (req.getAdresse() != null) {
            e.setAdresse(req.getAdresse());
        }
        if (req.getPays() != null) {
            e.setPays(req.getPays());
        }
        if (req.getTelephone() != null) {
            e.setTelephone(req.getTelephone());
        }
        if (req.getEmail() != null) {
            e.setEmail(req.getEmail());
        }
        if (req.getSiteWeb() != null) {
            e.setSiteWeb(req.getSiteWeb());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(Tiers e, TiersRequest req) {
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getTypeTiers() != null) {
            e.setTypeTiers(req.getTypeTiers());
        }
        if (req.getNature() != null) {
            e.setNature(req.getNature());
        }
        if (req.getNom() != null) {
            e.setNom(req.getNom());
        }
        e.setPrenom(req.getPrenom());
        e.setDenomination(req.getDenomination());
        e.setNumeroIdentification(req.getNumeroIdentification());
        e.setAdresse(req.getAdresse());
        e.setPays(req.getPays());
        e.setTelephone(req.getTelephone());
        e.setEmail(req.getEmail());
        e.setSiteWeb(req.getSiteWeb());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public TiersResponse toResponse(Tiers e) {
        TiersResponse r = new TiersResponse();
        r.setId(e.getId());
        r.setComptesAuxiliaires(e.getComptesAuxiliaires());
        r.setCode(e.getCode());
        r.setTypeTiers(e.getTypeTiers());
        r.setNature(e.getNature());
        r.setNom(e.getNom());
        r.setPrenom(e.getPrenom());
        r.setDenomination(e.getDenomination());
        r.setNumeroIdentification(e.getNumeroIdentification());
        r.setAdresse(e.getAdresse());
        r.setPays(e.getPays());
        r.setTelephone(e.getTelephone());
        r.setEmail(e.getEmail());
        r.setSiteWeb(e.getSiteWeb());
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
    public OptionResponse toOption(Tiers e) {
        String nom = e.getDenomination() != null && !e.getDenomination().isBlank() ? e.getDenomination()
                : (e.getNom() + (e.getPrenom() != null ? " " + e.getPrenom() : ""));
        return new OptionResponse(e.getId(), e.getComptesAuxiliaires() != null ? e.getComptesAuxiliaires() : e.getCode(), nom);
    }

    @Override
    public void applyDefaults(Tiers e, AutoFillContext ctx) {

    }

    @Override
    public String statutOf(Tiers e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(Tiers e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }
}
