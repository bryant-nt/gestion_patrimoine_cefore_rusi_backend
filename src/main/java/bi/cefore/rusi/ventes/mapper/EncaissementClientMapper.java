// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.ventes.dto.request.EncaissementClientRequest;
import bi.cefore.rusi.ventes.dto.response.EncaissementClientResponse;
import bi.cefore.rusi.ventes.entity.EncaissementClient;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour encaissements clients.
 */
@Component
public class EncaissementClientMapper implements EntityMapper<EncaissementClient, EncaissementClientRequest, EncaissementClientResponse> {

    @Override
    public EncaissementClient toEntity(EncaissementClientRequest req) {
        EncaissementClient e = new EncaissementClient();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        if (req.getClientId() != null) {
            e.setClientId(req.getClientId());
        }
        if (req.getFactureClientId() != null) {
            e.setFactureClientId(req.getFactureClientId());
        }
        if (req.getPaiementId() != null) {
            e.setPaiementId(req.getPaiementId());
        }
        if (req.getNumeroEncaissement() != null) {
            e.setNumeroEncaissement(req.getNumeroEncaissement());
        }
        if (req.getDateEncaissement() != null) {
            e.setDateEncaissement(req.getDateEncaissement());
        }
        if (req.getMontant() != null) {
            e.setMontant(req.getMontant());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getModePaiementId() != null) {
            e.setModePaiementId(req.getModePaiementId());
        }
        if (req.getCompteBancaireId() != null) {
            e.setCompteBancaireId(req.getCompteBancaireId());
        }
        if (req.getCaisseId() != null) {
            e.setCaisseId(req.getCaisseId());
        }
        if (req.getReferencePaiement() != null) {
            e.setReferencePaiement(req.getReferencePaiement());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getRecuPar() != null) {
            e.setRecuPar(req.getRecuPar());
        }
        if (req.getConfirmePar() != null) {
            e.setConfirmePar(req.getConfirmePar());
        }
        if (req.getDateConfirmation() != null) {
            e.setDateConfirmation(req.getDateConfirmation());
        }
        if (req.getPieceComptableId() != null) {
            e.setPieceComptableId(req.getPieceComptableId());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        return e;
    }

    @Override
    public void updateEntity(EncaissementClient e, EncaissementClientRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        if (req.getClientId() != null) {
            e.setClientId(req.getClientId());
        }
        e.setFactureClientId(req.getFactureClientId());
        e.setPaiementId(req.getPaiementId());
        if (req.getNumeroEncaissement() != null) {
            e.setNumeroEncaissement(req.getNumeroEncaissement());
        }
        if (req.getDateEncaissement() != null) {
            e.setDateEncaissement(req.getDateEncaissement());
        }
        if (req.getMontant() != null) {
            e.setMontant(req.getMontant());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getModePaiementId() != null) {
            e.setModePaiementId(req.getModePaiementId());
        }
        e.setCompteBancaireId(req.getCompteBancaireId());
        e.setCaisseId(req.getCaisseId());
        e.setReferencePaiement(req.getReferencePaiement());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getRecuPar() != null) {
            e.setRecuPar(req.getRecuPar());
        }
        e.setConfirmePar(req.getConfirmePar());
        e.setDateConfirmation(req.getDateConfirmation());
        e.setPieceComptableId(req.getPieceComptableId());
        e.setObservation(req.getObservation());
    }

    @Override
    public EncaissementClientResponse toResponse(EncaissementClient e) {
        EncaissementClientResponse r = new EncaissementClientResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceComptableId(e.getExerciceComptableId());
        r.setClientId(e.getClientId());
        r.setFactureClientId(e.getFactureClientId());
        r.setPaiementId(e.getPaiementId());
        r.setNumeroEncaissement(e.getNumeroEncaissement());
        r.setDateEncaissement(e.getDateEncaissement());
        r.setMontant(e.getMontant());
        r.setDeviseId(e.getDeviseId());
        r.setModePaiementId(e.getModePaiementId());
        r.setCompteBancaireId(e.getCompteBancaireId());
        r.setCaisseId(e.getCaisseId());
        r.setReferencePaiement(e.getReferencePaiement());
        r.setStatut(e.getStatut());
        r.setRecuPar(e.getRecuPar());
        r.setConfirmePar(e.getConfirmePar());
        r.setDateConfirmation(e.getDateConfirmation());
        r.setPieceComptableId(e.getPieceComptableId());
        r.setObservation(e.getObservation());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(EncaissementClient e) {
        return new OptionResponse(e.getId(), e.getNumeroEncaissement(), e.getNumeroEncaissement());
    }

    @Override
    public void applyDefaults(EncaissementClient e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceComptableId() == null) {
            e.setExerciceComptableId(ctx.exerciceComptableId());
        }
        if (e.getDateEncaissement() == null) {
            e.setDateEncaissement(LocalDateTime.now());
        }
        if (e.getRecuPar() == null) {
            e.setRecuPar(ctx.utilisateurId());
        }
        if (e.getNumeroEncaissement() == null || e.getNumeroEncaissement().isBlank()) {
            e.setNumeroEncaissement(ctx.prochainNumero("encaissements_clients"));
        }
    }

    @Override
    public String statutOf(EncaissementClient e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(EncaissementClient e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(EncaissementClient e) {
        return e.getEntiteId();
    }
}
