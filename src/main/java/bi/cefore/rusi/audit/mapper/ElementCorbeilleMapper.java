// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.audit.mapper;

import bi.cefore.rusi.audit.dto.request.ElementCorbeilleRequest;
import bi.cefore.rusi.audit.dto.response.ElementCorbeilleResponse;
import bi.cefore.rusi.audit.entity.ElementCorbeille;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.shared.util.JsonUtils;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour éléments corbeille.
 */
@Component
public class ElementCorbeilleMapper implements EntityMapper<ElementCorbeille, ElementCorbeilleRequest, ElementCorbeilleResponse> {

    @Override
    public ElementCorbeille toEntity(ElementCorbeilleRequest req) {
        ElementCorbeille e = new ElementCorbeille();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getModule() != null) {
            e.setModule(req.getModule());
        }
        if (req.getTableOrigine() != null) {
            e.setTableOrigine(req.getTableOrigine());
        }
        if (req.getEnregistrementId() != null) {
            e.setEnregistrementId(req.getEnregistrementId());
        }
        if (JsonUtils.normaliser(req.getDonneesArchivees()) != null) {
            e.setDonneesArchivees(JsonUtils.normaliser(req.getDonneesArchivees()));
        }
        if (req.getMotifSuppression() != null) {
            e.setMotifSuppression(req.getMotifSuppression());
        }
        if (req.getSupprimePar() != null) {
            e.setSupprimePar(req.getSupprimePar());
        }
        if (req.getDateSuppression() != null) {
            e.setDateSuppression(req.getDateSuppression());
        }
        if (req.getRestaurePar() != null) {
            e.setRestaurePar(req.getRestaurePar());
        }
        if (req.getDateRestauration() != null) {
            e.setDateRestauration(req.getDateRestauration());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getDatePurgePrevue() != null) {
            e.setDatePurgePrevue(req.getDatePurgePrevue());
        }
        return e;
    }

    @Override
    public void updateEntity(ElementCorbeille e, ElementCorbeilleRequest req) {
        e.setEntiteId(req.getEntiteId());
        if (req.getModule() != null) {
            e.setModule(req.getModule());
        }
        if (req.getTableOrigine() != null) {
            e.setTableOrigine(req.getTableOrigine());
        }
        if (req.getEnregistrementId() != null) {
            e.setEnregistrementId(req.getEnregistrementId());
        }
        e.setDonneesArchivees(JsonUtils.normaliser(req.getDonneesArchivees()));
        e.setMotifSuppression(req.getMotifSuppression());
        e.setSupprimePar(req.getSupprimePar());
        if (req.getDateSuppression() != null) {
            e.setDateSuppression(req.getDateSuppression());
        }
        e.setRestaurePar(req.getRestaurePar());
        e.setDateRestauration(req.getDateRestauration());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setDatePurgePrevue(req.getDatePurgePrevue());
    }

    @Override
    public ElementCorbeilleResponse toResponse(ElementCorbeille e) {
        ElementCorbeilleResponse r = new ElementCorbeilleResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setModule(e.getModule());
        r.setTableOrigine(e.getTableOrigine());
        r.setEnregistrementId(e.getEnregistrementId());
        r.setDonneesArchivees(e.getDonneesArchivees());
        r.setMotifSuppression(e.getMotifSuppression());
        r.setSupprimePar(e.getSupprimePar());
        r.setDateSuppression(e.getDateSuppression());
        r.setRestaurePar(e.getRestaurePar());
        r.setDateRestauration(e.getDateRestauration());
        r.setStatut(e.getStatut());
        r.setDatePurgePrevue(e.getDatePurgePrevue());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(ElementCorbeille e) {
        return new OptionResponse(e.getId(), null, e.getModule());
    }

    @Override
    public void applyDefaults(ElementCorbeille e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getSupprimePar() == null) {
            e.setSupprimePar(ctx.utilisateurId());
        }
        if (e.getDateSuppression() == null) {
            e.setDateSuppression(LocalDateTime.now());
        }
    }

    @Override
    public String statutOf(ElementCorbeille e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(ElementCorbeille e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "SUPPRIME";
    }

    @Override
    public Long entiteOf(ElementCorbeille e) {
        return e.getEntiteId();
    }
}
