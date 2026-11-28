// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.analytique.mapper;

import bi.cefore.rusi.analytique.dto.request.RepartitionCoutLigneRequest;
import bi.cefore.rusi.analytique.dto.response.RepartitionCoutLigneResponse;
import bi.cefore.rusi.analytique.entity.RepartitionCoutLigne;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour répartitions coûts lignes.
 */
@Component
public class RepartitionCoutLigneMapper implements EntityMapper<RepartitionCoutLigne, RepartitionCoutLigneRequest, RepartitionCoutLigneResponse> {

    @Override
    public RepartitionCoutLigne toEntity(RepartitionCoutLigneRequest req) {
        RepartitionCoutLigne e = new RepartitionCoutLigne();
        if (req.getRepartitionCoutId() != null) {
            e.setRepartitionCoutId(req.getRepartitionCoutId());
        }
        if (req.getProjetId() != null) {
            e.setProjetId(req.getProjetId());
        }
        if (req.getActiviteProjetId() != null) {
            e.setActiviteProjetId(req.getActiviteProjetId());
        }
        if (req.getCentreCoutId() != null) {
            e.setCentreCoutId(req.getCentreCoutId());
        }
        if (req.getAxeAnalytiqueId() != null) {
            e.setAxeAnalytiqueId(req.getAxeAnalytiqueId());
        }
        if (req.getPourcentage() != null) {
            e.setPourcentage(req.getPourcentage());
        }
        if (req.getMontant() != null) {
            e.setMontant(req.getMontant());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        return e;
    }

    @Override
    public void updateEntity(RepartitionCoutLigne e, RepartitionCoutLigneRequest req) {
        if (req.getRepartitionCoutId() != null) {
            e.setRepartitionCoutId(req.getRepartitionCoutId());
        }
        e.setProjetId(req.getProjetId());
        e.setActiviteProjetId(req.getActiviteProjetId());
        e.setCentreCoutId(req.getCentreCoutId());
        e.setAxeAnalytiqueId(req.getAxeAnalytiqueId());
        if (req.getPourcentage() != null) {
            e.setPourcentage(req.getPourcentage());
        }
        if (req.getMontant() != null) {
            e.setMontant(req.getMontant());
        }
        e.setDescription(req.getDescription());
    }

    @Override
    public RepartitionCoutLigneResponse toResponse(RepartitionCoutLigne e) {
        RepartitionCoutLigneResponse r = new RepartitionCoutLigneResponse();
        r.setId(e.getId());
        r.setRepartitionCoutId(e.getRepartitionCoutId());
        r.setProjetId(e.getProjetId());
        r.setActiviteProjetId(e.getActiviteProjetId());
        r.setCentreCoutId(e.getCentreCoutId());
        r.setAxeAnalytiqueId(e.getAxeAnalytiqueId());
        r.setPourcentage(e.getPourcentage());
        r.setMontant(e.getMontant());
        r.setDescription(e.getDescription());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(RepartitionCoutLigne e) {
        return new OptionResponse(e.getId(), null, e.getDescription());
    }

    @Override
    public void applyDefaults(RepartitionCoutLigne e, AutoFillContext ctx) {

    }
}
