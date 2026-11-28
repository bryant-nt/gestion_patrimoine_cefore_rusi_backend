// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.mapper;

import bi.cefore.rusi.previsions.dto.request.EmpruntEcheanceRequest;
import bi.cefore.rusi.previsions.dto.response.EmpruntEcheanceResponse;
import bi.cefore.rusi.previsions.entity.EmpruntEcheance;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour emprunts échéances.
 */
@Component
public class EmpruntEcheanceMapper implements EntityMapper<EmpruntEcheance, EmpruntEcheanceRequest, EmpruntEcheanceResponse> {

    @Override
    public EmpruntEcheance toEntity(EmpruntEcheanceRequest req) {
        EmpruntEcheance e = new EmpruntEcheance();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getSourceFinancementId() != null) {
            e.setSourceFinancementId(req.getSourceFinancementId());
        }
        if (req.getProjetPrevisionId() != null) {
            e.setProjetPrevisionId(req.getProjetPrevisionId());
        }
        if (req.getReferenceEmprunt() != null) {
            e.setReferenceEmprunt(req.getReferenceEmprunt());
        }
        if (req.getNumeroEcheance() != null) {
            e.setNumeroEcheance(req.getNumeroEcheance());
        }
        if (req.getDateEcheance() != null) {
            e.setDateEcheance(req.getDateEcheance());
        }
        if (req.getCapitalInitial() != null) {
            e.setCapitalInitial(req.getCapitalInitial());
        }
        if (req.getCapitalARembourser() != null) {
            e.setCapitalARembourser(req.getCapitalARembourser());
        }
        if (req.getInteretsAPayer() != null) {
            e.setInteretsAPayer(req.getInteretsAPayer());
        }
        if (req.getFrais() != null) {
            e.setFrais(req.getFrais());
        }
        if (req.getMontantTotal() != null) {
            e.setMontantTotal(req.getMontantTotal());
        }
        if (req.getMontantPaye() != null) {
            e.setMontantPaye(req.getMontantPaye());
        }
        if (req.getSoldeRestant() != null) {
            e.setSoldeRestant(req.getSoldeRestant());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getDatePaiement() != null) {
            e.setDatePaiement(req.getDatePaiement());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        return e;
    }

    @Override
    public void updateEntity(EmpruntEcheance e, EmpruntEcheanceRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getSourceFinancementId() != null) {
            e.setSourceFinancementId(req.getSourceFinancementId());
        }
        e.setProjetPrevisionId(req.getProjetPrevisionId());
        if (req.getReferenceEmprunt() != null) {
            e.setReferenceEmprunt(req.getReferenceEmprunt());
        }
        if (req.getNumeroEcheance() != null) {
            e.setNumeroEcheance(req.getNumeroEcheance());
        }
        if (req.getDateEcheance() != null) {
            e.setDateEcheance(req.getDateEcheance());
        }
        if (req.getCapitalInitial() != null) {
            e.setCapitalInitial(req.getCapitalInitial());
        }
        if (req.getCapitalARembourser() != null) {
            e.setCapitalARembourser(req.getCapitalARembourser());
        }
        if (req.getInteretsAPayer() != null) {
            e.setInteretsAPayer(req.getInteretsAPayer());
        }
        if (req.getFrais() != null) {
            e.setFrais(req.getFrais());
        }
        if (req.getMontantTotal() != null) {
            e.setMontantTotal(req.getMontantTotal());
        }
        if (req.getMontantPaye() != null) {
            e.setMontantPaye(req.getMontantPaye());
        }
        if (req.getSoldeRestant() != null) {
            e.setSoldeRestant(req.getSoldeRestant());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        e.setDatePaiement(req.getDatePaiement());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setObservation(req.getObservation());
    }

    @Override
    public EmpruntEcheanceResponse toResponse(EmpruntEcheance e) {
        EmpruntEcheanceResponse r = new EmpruntEcheanceResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setSourceFinancementId(e.getSourceFinancementId());
        r.setProjetPrevisionId(e.getProjetPrevisionId());
        r.setReferenceEmprunt(e.getReferenceEmprunt());
        r.setNumeroEcheance(e.getNumeroEcheance());
        r.setDateEcheance(e.getDateEcheance());
        r.setCapitalInitial(e.getCapitalInitial());
        r.setCapitalARembourser(e.getCapitalARembourser());
        r.setInteretsAPayer(e.getInteretsAPayer());
        r.setFrais(e.getFrais());
        r.setMontantTotal(e.getMontantTotal());
        r.setMontantPaye(e.getMontantPaye());
        r.setSoldeRestant(e.getSoldeRestant());
        r.setDeviseId(e.getDeviseId());
        r.setDatePaiement(e.getDatePaiement());
        r.setStatut(e.getStatut());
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
    public OptionResponse toOption(EmpruntEcheance e) {
        return new OptionResponse(e.getId(), null, e.getReferenceEmprunt());
    }

    @Override
    public void applyDefaults(EmpruntEcheance e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(EmpruntEcheance e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(EmpruntEcheance e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "A_PAYER";
    }

    @Override
    public Long entiteOf(EmpruntEcheance e) {
        return e.getEntiteId();
    }
}
