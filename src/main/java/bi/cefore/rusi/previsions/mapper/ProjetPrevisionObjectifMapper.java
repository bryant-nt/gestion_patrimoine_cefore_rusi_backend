// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.mapper;

import bi.cefore.rusi.previsions.dto.request.ProjetPrevisionObjectifRequest;
import bi.cefore.rusi.previsions.dto.response.ProjetPrevisionObjectifResponse;
import bi.cefore.rusi.previsions.entity.ProjetPrevisionObjectif;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour projets prévisions objectifs.
 */
@Component
public class ProjetPrevisionObjectifMapper implements EntityMapper<ProjetPrevisionObjectif, ProjetPrevisionObjectifRequest, ProjetPrevisionObjectifResponse> {

    @Override
    public ProjetPrevisionObjectif toEntity(ProjetPrevisionObjectifRequest req) {
        ProjetPrevisionObjectif e = new ProjetPrevisionObjectif();
        if (req.getProjetPrevisionId() != null) {
            e.setProjetPrevisionId(req.getProjetPrevisionId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getTypeObjectif() != null) {
            e.setTypeObjectif(req.getTypeObjectif());
        }
        if (req.getIndicateur() != null) {
            e.setIndicateur(req.getIndicateur());
        }
        if (req.getValeurInitiale() != null) {
            e.setValeurInitiale(req.getValeurInitiale());
        }
        if (req.getValeurCible() != null) {
            e.setValeurCible(req.getValeurCible());
        }
        if (req.getUniteMesureId() != null) {
            e.setUniteMesureId(req.getUniteMesureId());
        }
        if (req.getDateEcheance() != null) {
            e.setDateEcheance(req.getDateEcheance());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(ProjetPrevisionObjectif e, ProjetPrevisionObjectifRequest req) {
        if (req.getProjetPrevisionId() != null) {
            e.setProjetPrevisionId(req.getProjetPrevisionId());
        }
        e.setCode(req.getCode());
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        e.setTypeObjectif(req.getTypeObjectif());
        e.setIndicateur(req.getIndicateur());
        e.setValeurInitiale(req.getValeurInitiale());
        e.setValeurCible(req.getValeurCible());
        e.setUniteMesureId(req.getUniteMesureId());
        e.setDateEcheance(req.getDateEcheance());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public ProjetPrevisionObjectifResponse toResponse(ProjetPrevisionObjectif e) {
        ProjetPrevisionObjectifResponse r = new ProjetPrevisionObjectifResponse();
        r.setId(e.getId());
        r.setProjetPrevisionId(e.getProjetPrevisionId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setTypeObjectif(e.getTypeObjectif());
        r.setIndicateur(e.getIndicateur());
        r.setValeurInitiale(e.getValeurInitiale());
        r.setValeurCible(e.getValeurCible());
        r.setUniteMesureId(e.getUniteMesureId());
        r.setDateEcheance(e.getDateEcheance());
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
    public OptionResponse toOption(ProjetPrevisionObjectif e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(ProjetPrevisionObjectif e, AutoFillContext ctx) {

    }

    @Override
    public String statutOf(ProjetPrevisionObjectif e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(ProjetPrevisionObjectif e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "PREVU";
    }
}
