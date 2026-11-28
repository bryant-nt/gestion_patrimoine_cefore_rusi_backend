// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.mapper;

import bi.cefore.rusi.achats.dto.request.ReceptionRequest;
import bi.cefore.rusi.achats.dto.response.ReceptionResponse;
import bi.cefore.rusi.achats.entity.Reception;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour réceptions.
 */
@Component
public class ReceptionMapper implements EntityMapper<Reception, ReceptionRequest, ReceptionResponse> {

    @Override
    public Reception toEntity(ReceptionRequest req) {
        Reception e = new Reception();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCommandeAchatId() != null) {
            e.setCommandeAchatId(req.getCommandeAchatId());
        }
        if (req.getNumeroReception() != null) {
            e.setNumeroReception(req.getNumeroReception());
        }
        if (req.getDateReception() != null) {
            e.setDateReception(req.getDateReception());
        }
        if (req.getTypeReception() != null) {
            e.setTypeReception(req.getTypeReception());
        }
        if (req.getLieuReception() != null) {
            e.setLieuReception(req.getLieuReception());
        }
        if (req.getLivreur() != null) {
            e.setLivreur(req.getLivreur());
        }
        if (req.getReferenceBonLivraison() != null) {
            e.setReferenceBonLivraison(req.getReferenceBonLivraison());
        }
        if (req.getConformiteGlobale() != null) {
            e.setConformiteGlobale(req.getConformiteGlobale());
        }
        if (req.getObservations() != null) {
            e.setObservations(req.getObservations());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getReceptionnePar() != null) {
            e.setReceptionnePar(req.getReceptionnePar());
        }
        if (req.getControlePar() != null) {
            e.setControlePar(req.getControlePar());
        }
        if (req.getDateControle() != null) {
            e.setDateControle(req.getDateControle());
        }
        if (req.getDocumentId() != null) {
            e.setDocumentId(req.getDocumentId());
        }
        return e;
    }

    @Override
    public void updateEntity(Reception e, ReceptionRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCommandeAchatId() != null) {
            e.setCommandeAchatId(req.getCommandeAchatId());
        }
        if (req.getNumeroReception() != null) {
            e.setNumeroReception(req.getNumeroReception());
        }
        if (req.getDateReception() != null) {
            e.setDateReception(req.getDateReception());
        }
        if (req.getTypeReception() != null) {
            e.setTypeReception(req.getTypeReception());
        }
        e.setLieuReception(req.getLieuReception());
        e.setLivreur(req.getLivreur());
        e.setReferenceBonLivraison(req.getReferenceBonLivraison());
        if (req.getConformiteGlobale() != null) {
            e.setConformiteGlobale(req.getConformiteGlobale());
        }
        e.setObservations(req.getObservations());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getReceptionnePar() != null) {
            e.setReceptionnePar(req.getReceptionnePar());
        }
        e.setControlePar(req.getControlePar());
        e.setDateControle(req.getDateControle());
        e.setDocumentId(req.getDocumentId());
    }

    @Override
    public ReceptionResponse toResponse(Reception e) {
        ReceptionResponse r = new ReceptionResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCommandeAchatId(e.getCommandeAchatId());
        r.setNumeroReception(e.getNumeroReception());
        r.setDateReception(e.getDateReception());
        r.setTypeReception(e.getTypeReception());
        r.setLieuReception(e.getLieuReception());
        r.setLivreur(e.getLivreur());
        r.setReferenceBonLivraison(e.getReferenceBonLivraison());
        r.setConformiteGlobale(e.getConformiteGlobale());
        r.setObservations(e.getObservations());
        r.setStatut(e.getStatut());
        r.setReceptionnePar(e.getReceptionnePar());
        r.setControlePar(e.getControlePar());
        r.setDateControle(e.getDateControle());
        r.setDocumentId(e.getDocumentId());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(Reception e) {
        return new OptionResponse(e.getId(), e.getNumeroReception(), e.getNumeroReception());
    }

    @Override
    public void applyDefaults(Reception e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateReception() == null) {
            e.setDateReception(LocalDateTime.now());
        }
        if (e.getReceptionnePar() == null) {
            e.setReceptionnePar(ctx.utilisateurId());
        }
        if (e.getNumeroReception() == null || e.getNumeroReception().isBlank()) {
            e.setNumeroReception(ctx.prochainNumero("receptions"));
        }
    }

    @Override
    public String statutOf(Reception e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(Reception e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(Reception e) {
        return e.getEntiteId();
    }
}
