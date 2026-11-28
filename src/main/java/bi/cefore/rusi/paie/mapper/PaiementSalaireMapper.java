// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.mapper;

import bi.cefore.rusi.paie.dto.request.PaiementSalaireRequest;
import bi.cefore.rusi.paie.dto.response.PaiementSalaireResponse;
import bi.cefore.rusi.paie.entity.PaiementSalaire;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour paiements salaires.
 */
@Component
public class PaiementSalaireMapper implements EntityMapper<PaiementSalaire, PaiementSalaireRequest, PaiementSalaireResponse> {

    @Override
    public PaiementSalaire toEntity(PaiementSalaireRequest req) {
        PaiementSalaire e = new PaiementSalaire();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getBulletinPaieId() != null) {
            e.setBulletinPaieId(req.getBulletinPaieId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getNumeroPaiement() != null) {
            e.setNumeroPaiement(req.getNumeroPaiement());
        }
        if (req.getDatePaiement() != null) {
            e.setDatePaiement(req.getDatePaiement());
        }
        if (req.getMontantAPayer() != null) {
            e.setMontantAPayer(req.getMontantAPayer());
        }
        if (req.getMontantPaye() != null) {
            e.setMontantPaye(req.getMontantPaye());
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
        if (req.getReferenceTransaction() != null) {
            e.setReferenceTransaction(req.getReferenceTransaction());
        }
        if (req.getPaiementTresorerieId() != null) {
            e.setPaiementTresorerieId(req.getPaiementTresorerieId());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getExecutePar() != null) {
            e.setExecutePar(req.getExecutePar());
        }
        if (req.getConfirmePar() != null) {
            e.setConfirmePar(req.getConfirmePar());
        }
        if (req.getDateConfirmation() != null) {
            e.setDateConfirmation(req.getDateConfirmation());
        }
        return e;
    }

    @Override
    public void updateEntity(PaiementSalaire e, PaiementSalaireRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getBulletinPaieId() != null) {
            e.setBulletinPaieId(req.getBulletinPaieId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getNumeroPaiement() != null) {
            e.setNumeroPaiement(req.getNumeroPaiement());
        }
        if (req.getDatePaiement() != null) {
            e.setDatePaiement(req.getDatePaiement());
        }
        if (req.getMontantAPayer() != null) {
            e.setMontantAPayer(req.getMontantAPayer());
        }
        if (req.getMontantPaye() != null) {
            e.setMontantPaye(req.getMontantPaye());
        }
        e.setDeviseId(req.getDeviseId());
        e.setModePaiementId(req.getModePaiementId());
        e.setCompteBancaireId(req.getCompteBancaireId());
        e.setReferenceTransaction(req.getReferenceTransaction());
        e.setPaiementTresorerieId(req.getPaiementTresorerieId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setExecutePar(req.getExecutePar());
        e.setConfirmePar(req.getConfirmePar());
        e.setDateConfirmation(req.getDateConfirmation());
    }

    @Override
    public PaiementSalaireResponse toResponse(PaiementSalaire e) {
        PaiementSalaireResponse r = new PaiementSalaireResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setBulletinPaieId(e.getBulletinPaieId());
        r.setEmployeId(e.getEmployeId());
        r.setNumeroPaiement(e.getNumeroPaiement());
        r.setDatePaiement(e.getDatePaiement());
        r.setMontantAPayer(e.getMontantAPayer());
        r.setMontantPaye(e.getMontantPaye());
        r.setDeviseId(e.getDeviseId());
        r.setModePaiementId(e.getModePaiementId());
        r.setCompteBancaireId(e.getCompteBancaireId());
        r.setReferenceTransaction(e.getReferenceTransaction());
        r.setPaiementTresorerieId(e.getPaiementTresorerieId());
        r.setStatut(e.getStatut());
        r.setExecutePar(e.getExecutePar());
        r.setConfirmePar(e.getConfirmePar());
        r.setDateConfirmation(e.getDateConfirmation());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(PaiementSalaire e) {
        return new OptionResponse(e.getId(), e.getNumeroPaiement(), e.getNumeroPaiement());
    }

    @Override
    public void applyDefaults(PaiementSalaire e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExecutePar() == null) {
            e.setExecutePar(ctx.utilisateurId());
        }
        if (e.getNumeroPaiement() == null || e.getNumeroPaiement().isBlank()) {
            e.setNumeroPaiement(ctx.prochainNumero("paiements_salaires"));
        }
    }

    @Override
    public String statutOf(PaiementSalaire e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(PaiementSalaire e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "EN_ATTENTE";
    }

    @Override
    public Long entiteOf(PaiementSalaire e) {
        return e.getEntiteId();
    }
}
