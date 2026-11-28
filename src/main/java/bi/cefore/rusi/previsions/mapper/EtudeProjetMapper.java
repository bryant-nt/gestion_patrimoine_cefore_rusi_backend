// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.mapper;

import bi.cefore.rusi.previsions.dto.request.EtudeProjetRequest;
import bi.cefore.rusi.previsions.dto.response.EtudeProjetResponse;
import bi.cefore.rusi.previsions.entity.EtudeProjet;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour études projets.
 */
@Component
public class EtudeProjetMapper implements EntityMapper<EtudeProjet, EtudeProjetRequest, EtudeProjetResponse> {

    @Override
    public EtudeProjet toEntity(EtudeProjetRequest req) {
        EtudeProjet e = new EtudeProjet();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getProjetPrevisionId() != null) {
            e.setProjetPrevisionId(req.getProjetPrevisionId());
        }
        if (req.getReferenceEtude() != null) {
            e.setReferenceEtude(req.getReferenceEtude());
        }
        if (req.getTitre() != null) {
            e.setTitre(req.getTitre());
        }
        if (req.getTypeEtude() != null) {
            e.setTypeEtude(req.getTypeEtude());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getOrganismeRealisation() != null) {
            e.setOrganismeRealisation(req.getOrganismeRealisation());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getCoutEtude() != null) {
            e.setCoutEtude(req.getCoutEtude());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getConclusion() != null) {
            e.setConclusion(req.getConclusion());
        }
        if (req.getRecommandations() != null) {
            e.setRecommandations(req.getRecommandations());
        }
        if (req.getDocumentId() != null) {
            e.setDocumentId(req.getDocumentId());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getCreePar() != null) {
            e.setCreePar(req.getCreePar());
        }
        return e;
    }

    @Override
    public void updateEntity(EtudeProjet e, EtudeProjetRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getProjetPrevisionId() != null) {
            e.setProjetPrevisionId(req.getProjetPrevisionId());
        }
        if (req.getReferenceEtude() != null) {
            e.setReferenceEtude(req.getReferenceEtude());
        }
        if (req.getTitre() != null) {
            e.setTitre(req.getTitre());
        }
        if (req.getTypeEtude() != null) {
            e.setTypeEtude(req.getTypeEtude());
        }
        e.setDescription(req.getDescription());
        e.setOrganismeRealisation(req.getOrganismeRealisation());
        e.setDateDebut(req.getDateDebut());
        e.setDateFin(req.getDateFin());
        if (req.getCoutEtude() != null) {
            e.setCoutEtude(req.getCoutEtude());
        }
        e.setDeviseId(req.getDeviseId());
        e.setConclusion(req.getConclusion());
        e.setRecommandations(req.getRecommandations());
        e.setDocumentId(req.getDocumentId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setCreePar(req.getCreePar());
    }

    @Override
    public EtudeProjetResponse toResponse(EtudeProjet e) {
        EtudeProjetResponse r = new EtudeProjetResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setProjetPrevisionId(e.getProjetPrevisionId());
        r.setReferenceEtude(e.getReferenceEtude());
        r.setTitre(e.getTitre());
        r.setTypeEtude(e.getTypeEtude());
        r.setDescription(e.getDescription());
        r.setOrganismeRealisation(e.getOrganismeRealisation());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setCoutEtude(e.getCoutEtude());
        r.setDeviseId(e.getDeviseId());
        r.setConclusion(e.getConclusion());
        r.setRecommandations(e.getRecommandations());
        r.setDocumentId(e.getDocumentId());
        r.setStatut(e.getStatut());
        r.setCreePar(e.getCreePar());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(EtudeProjet e) {
        return new OptionResponse(e.getId(), null, e.getTitre());
    }

    @Override
    public void applyDefaults(EtudeProjet e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getCreePar() == null) {
            e.setCreePar(ctx.utilisateurId());
        }
    }

    @Override
    public String statutOf(EtudeProjet e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(EtudeProjet e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "EN_COURS";
    }

    @Override
    public Long entiteOf(EtudeProjet e) {
        return e.getEntiteId();
    }
}
