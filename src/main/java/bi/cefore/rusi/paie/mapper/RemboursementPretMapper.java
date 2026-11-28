// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.mapper;

import bi.cefore.rusi.paie.dto.request.RemboursementPretRequest;
import bi.cefore.rusi.paie.dto.response.RemboursementPretResponse;
import bi.cefore.rusi.paie.entity.RemboursementPret;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour remboursements prêts.
 */
@Component
public class RemboursementPretMapper implements EntityMapper<RemboursementPret, RemboursementPretRequest, RemboursementPretResponse> {

    @Override
    public RemboursementPret toEntity(RemboursementPretRequest req) {
        RemboursementPret e = new RemboursementPret();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getPretId() != null) {
            e.setPretId(req.getPretId());
        }
        if (req.getPeriodePaieId() != null) {
            e.setPeriodePaieId(req.getPeriodePaieId());
        }
        if (req.getNumeroEcheance() != null) {
            e.setNumeroEcheance(req.getNumeroEcheance());
        }
        if (req.getDateEcheance() != null) {
            e.setDateEcheance(req.getDateEcheance());
        }
        if (req.getMontantCapital() != null) {
            e.setMontantCapital(req.getMontantCapital());
        }
        if (req.getMontantInteret() != null) {
            e.setMontantInteret(req.getMontantInteret());
        }
        if (req.getMontantPaye() != null) {
            e.setMontantPaye(req.getMontantPaye());
        }
        if (req.getSoldeRestant() != null) {
            e.setSoldeRestant(req.getSoldeRestant());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getDatePaiement() != null) {
            e.setDatePaiement(req.getDatePaiement());
        }
        if (req.getPaiementId() != null) {
            e.setPaiementId(req.getPaiementId());
        }
        return e;
    }

    @Override
    public void updateEntity(RemboursementPret e, RemboursementPretRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getPretId() != null) {
            e.setPretId(req.getPretId());
        }
        e.setPeriodePaieId(req.getPeriodePaieId());
        if (req.getNumeroEcheance() != null) {
            e.setNumeroEcheance(req.getNumeroEcheance());
        }
        if (req.getDateEcheance() != null) {
            e.setDateEcheance(req.getDateEcheance());
        }
        if (req.getMontantCapital() != null) {
            e.setMontantCapital(req.getMontantCapital());
        }
        if (req.getMontantInteret() != null) {
            e.setMontantInteret(req.getMontantInteret());
        }
        if (req.getMontantPaye() != null) {
            e.setMontantPaye(req.getMontantPaye());
        }
        e.setSoldeRestant(req.getSoldeRestant());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setDatePaiement(req.getDatePaiement());
        e.setPaiementId(req.getPaiementId());
    }

    @Override
    public RemboursementPretResponse toResponse(RemboursementPret e) {
        RemboursementPretResponse r = new RemboursementPretResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setPretId(e.getPretId());
        r.setPeriodePaieId(e.getPeriodePaieId());
        r.setNumeroEcheance(e.getNumeroEcheance());
        r.setDateEcheance(e.getDateEcheance());
        r.setMontantCapital(e.getMontantCapital());
        r.setMontantInteret(e.getMontantInteret());
        r.setMontantPaye(e.getMontantPaye());
        r.setSoldeRestant(e.getSoldeRestant());
        r.setStatut(e.getStatut());
        r.setDatePaiement(e.getDatePaiement());
        r.setPaiementId(e.getPaiementId());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(RemboursementPret e) {
        return new OptionResponse(e.getId(), null, e.getStatut());
    }

    @Override
    public void applyDefaults(RemboursementPret e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(RemboursementPret e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(RemboursementPret e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "A_PAYER";
    }

    @Override
    public Long entiteOf(RemboursementPret e) {
        return e.getEntiteId();
    }
}
