// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.mapper;

import bi.cefore.rusi.comptabilite.dto.request.LettrageRequest;
import bi.cefore.rusi.comptabilite.dto.response.LettrageResponse;
import bi.cefore.rusi.comptabilite.entity.Lettrage;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour lettrages.
 */
@Component
public class LettrageMapper implements EntityMapper<Lettrage, LettrageRequest, LettrageResponse> {

    @Override
    public Lettrage toEntity(LettrageRequest req) {
        Lettrage e = new Lettrage();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCompteComptableId() != null) {
            e.setCompteComptableId(req.getCompteComptableId());
        }
        if (req.getCodeLettrage() != null) {
            e.setCodeLettrage(req.getCodeLettrage());
        }
        if (req.getDateLettrage() != null) {
            e.setDateLettrage(req.getDateLettrage());
        }
        if (req.getTypeLettrage() != null) {
            e.setTypeLettrage(req.getTypeLettrage());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        return e;
    }

    @Override
    public void updateEntity(Lettrage e, LettrageRequest req) {
        e.setEntiteId(req.getEntiteId());
        e.setCompteComptableId(req.getCompteComptableId());
        if (req.getCodeLettrage() != null) {
            e.setCodeLettrage(req.getCodeLettrage());
        }
        if (req.getDateLettrage() != null) {
            e.setDateLettrage(req.getDateLettrage());
        }
        if (req.getTypeLettrage() != null) {
            e.setTypeLettrage(req.getTypeLettrage());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setUtilisateurId(req.getUtilisateurId());
    }

    @Override
    public LettrageResponse toResponse(Lettrage e) {
        LettrageResponse r = new LettrageResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCompteComptableId(e.getCompteComptableId());
        r.setCodeLettrage(e.getCodeLettrage());
        r.setDateLettrage(e.getDateLettrage());
        r.setTypeLettrage(e.getTypeLettrage());
        r.setStatut(e.getStatut());
        r.setUtilisateurId(e.getUtilisateurId());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(Lettrage e) {
        return new OptionResponse(e.getId(), null, e.getCodeLettrage());
    }

    @Override
    public void applyDefaults(Lettrage e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(Lettrage e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(Lettrage e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }

    @Override
    public Long entiteOf(Lettrage e) {
        return e.getEntiteId();
    }
}
