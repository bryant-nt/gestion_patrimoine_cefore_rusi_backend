// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.notification.mapper;

import bi.cefore.rusi.notification.dto.request.AlerteRequest;
import bi.cefore.rusi.notification.dto.response.AlerteResponse;
import bi.cefore.rusi.notification.entity.Alerte;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.shared.util.JsonUtils;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour alertes.
 */
@Component
public class AlerteMapper implements EntityMapper<Alerte, AlerteRequest, AlerteResponse> {

    @Override
    public Alerte toEntity(AlerteRequest req) {
        Alerte e = new Alerte();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getRegleAlerteId() != null) {
            e.setRegleAlerteId(req.getRegleAlerteId());
        }
        if (req.getCodeAlerte() != null) {
            e.setCodeAlerte(req.getCodeAlerte());
        }
        if (req.getTitre() != null) {
            e.setTitre(req.getTitre());
        }
        if (req.getMessage() != null) {
            e.setMessage(req.getMessage());
        }
        if (req.getModuleSource() != null) {
            e.setModuleSource(req.getModuleSource());
        }
        if (req.getTableSource() != null) {
            e.setTableSource(req.getTableSource());
        }
        if (req.getEnregistrementId() != null) {
            e.setEnregistrementId(req.getEnregistrementId());
        }
        if (req.getNiveauGravite() != null) {
            e.setNiveauGravite(req.getNiveauGravite());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getDestinataireId() != null) {
            e.setDestinataireId(req.getDestinataireId());
        }
        if (req.getDateGeneration() != null) {
            e.setDateGeneration(req.getDateGeneration());
        }
        if (req.getDateLecture() != null) {
            e.setDateLecture(req.getDateLecture());
        }
        if (req.getDateTraitement() != null) {
            e.setDateTraitement(req.getDateTraitement());
        }
        if (req.getTraiteePar() != null) {
            e.setTraiteePar(req.getTraiteePar());
        }
        if (req.getCommentaireTraitement() != null) {
            e.setCommentaireTraitement(req.getCommentaireTraitement());
        }
        if (JsonUtils.normaliser(req.getDonneesContexte()) != null) {
            e.setDonneesContexte(JsonUtils.normaliser(req.getDonneesContexte()));
        }
        return e;
    }

    @Override
    public void updateEntity(Alerte e, AlerteRequest req) {
        e.setEntiteId(req.getEntiteId());
        e.setRegleAlerteId(req.getRegleAlerteId());
        if (req.getCodeAlerte() != null) {
            e.setCodeAlerte(req.getCodeAlerte());
        }
        if (req.getTitre() != null) {
            e.setTitre(req.getTitre());
        }
        if (req.getMessage() != null) {
            e.setMessage(req.getMessage());
        }
        if (req.getModuleSource() != null) {
            e.setModuleSource(req.getModuleSource());
        }
        e.setTableSource(req.getTableSource());
        e.setEnregistrementId(req.getEnregistrementId());
        if (req.getNiveauGravite() != null) {
            e.setNiveauGravite(req.getNiveauGravite());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setDestinataireId(req.getDestinataireId());
        if (req.getDateGeneration() != null) {
            e.setDateGeneration(req.getDateGeneration());
        }
        e.setDateLecture(req.getDateLecture());
        e.setDateTraitement(req.getDateTraitement());
        e.setTraiteePar(req.getTraiteePar());
        e.setCommentaireTraitement(req.getCommentaireTraitement());
        e.setDonneesContexte(JsonUtils.normaliser(req.getDonneesContexte()));
    }

    @Override
    public AlerteResponse toResponse(Alerte e) {
        AlerteResponse r = new AlerteResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setRegleAlerteId(e.getRegleAlerteId());
        r.setCodeAlerte(e.getCodeAlerte());
        r.setTitre(e.getTitre());
        r.setMessage(e.getMessage());
        r.setModuleSource(e.getModuleSource());
        r.setTableSource(e.getTableSource());
        r.setEnregistrementId(e.getEnregistrementId());
        r.setNiveauGravite(e.getNiveauGravite());
        r.setStatut(e.getStatut());
        r.setDestinataireId(e.getDestinataireId());
        r.setDateGeneration(e.getDateGeneration());
        r.setDateLecture(e.getDateLecture());
        r.setDateTraitement(e.getDateTraitement());
        r.setTraiteePar(e.getTraiteePar());
        r.setCommentaireTraitement(e.getCommentaireTraitement());
        r.setDonneesContexte(e.getDonneesContexte());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(Alerte e) {
        return new OptionResponse(e.getId(), null, e.getTitre());
    }

    @Override
    public void applyDefaults(Alerte e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateGeneration() == null) {
            e.setDateGeneration(LocalDateTime.now());
        }
    }

    @Override
    public String statutOf(Alerte e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(Alerte e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "NOUVELLE";
    }

    @Override
    public Long entiteOf(Alerte e) {
        return e.getEntiteId();
    }
}
