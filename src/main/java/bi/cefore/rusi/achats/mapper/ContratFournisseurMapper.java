// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.mapper;

import bi.cefore.rusi.achats.dto.request.ContratFournisseurRequest;
import bi.cefore.rusi.achats.dto.response.ContratFournisseurResponse;
import bi.cefore.rusi.achats.entity.ContratFournisseur;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour contrats fournisseurs.
 */
@Component
public class ContratFournisseurMapper implements EntityMapper<ContratFournisseur, ContratFournisseurRequest, ContratFournisseurResponse> {

    @Override
    public ContratFournisseur toEntity(ContratFournisseurRequest req) {
        ContratFournisseur e = new ContratFournisseur();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getFournisseurId() != null) {
            e.setFournisseurId(req.getFournisseurId());
        }
        if (req.getCommandeAchatId() != null) {
            e.setCommandeAchatId(req.getCommandeAchatId());
        }
        if (req.getNumeroContrat() != null) {
            e.setNumeroContrat(req.getNumeroContrat());
        }
        if (req.getObjet() != null) {
            e.setObjet(req.getObjet());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getDateSignature() != null) {
            e.setDateSignature(req.getDateSignature());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getMontantContrat() != null) {
            e.setMontantContrat(req.getMontantContrat());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getModalitesPaiement() != null) {
            e.setModalitesPaiement(req.getModalitesPaiement());
        }
        if (req.getConditionsExecution() != null) {
            e.setConditionsExecution(req.getConditionsExecution());
        }
        if (req.getRenouvelable() != null) {
            e.setRenouvelable(req.getRenouvelable());
        }
        if (req.getDelaiPreavisJours() != null) {
            e.setDelaiPreavisJours(req.getDelaiPreavisJours());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getResponsableSuiviId() != null) {
            e.setResponsableSuiviId(req.getResponsableSuiviId());
        }
        if (req.getDocumentId() != null) {
            e.setDocumentId(req.getDocumentId());
        }
        return e;
    }

    @Override
    public void updateEntity(ContratFournisseur e, ContratFournisseurRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getFournisseurId() != null) {
            e.setFournisseurId(req.getFournisseurId());
        }
        e.setCommandeAchatId(req.getCommandeAchatId());
        if (req.getNumeroContrat() != null) {
            e.setNumeroContrat(req.getNumeroContrat());
        }
        if (req.getObjet() != null) {
            e.setObjet(req.getObjet());
        }
        e.setDescription(req.getDescription());
        e.setDateSignature(req.getDateSignature());
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        e.setDateFin(req.getDateFin());
        if (req.getMontantContrat() != null) {
            e.setMontantContrat(req.getMontantContrat());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        e.setModalitesPaiement(req.getModalitesPaiement());
        e.setConditionsExecution(req.getConditionsExecution());
        if (req.getRenouvelable() != null) {
            e.setRenouvelable(req.getRenouvelable());
        }
        e.setDelaiPreavisJours(req.getDelaiPreavisJours());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setResponsableSuiviId(req.getResponsableSuiviId());
        e.setDocumentId(req.getDocumentId());
    }

    @Override
    public ContratFournisseurResponse toResponse(ContratFournisseur e) {
        ContratFournisseurResponse r = new ContratFournisseurResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setFournisseurId(e.getFournisseurId());
        r.setCommandeAchatId(e.getCommandeAchatId());
        r.setNumeroContrat(e.getNumeroContrat());
        r.setObjet(e.getObjet());
        r.setDescription(e.getDescription());
        r.setDateSignature(e.getDateSignature());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setMontantContrat(e.getMontantContrat());
        r.setDeviseId(e.getDeviseId());
        r.setModalitesPaiement(e.getModalitesPaiement());
        r.setConditionsExecution(e.getConditionsExecution());
        r.setRenouvelable(e.getRenouvelable());
        r.setDelaiPreavisJours(e.getDelaiPreavisJours());
        r.setStatut(e.getStatut());
        r.setResponsableSuiviId(e.getResponsableSuiviId());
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
    public OptionResponse toOption(ContratFournisseur e) {
        return new OptionResponse(e.getId(), e.getNumeroContrat(), e.getObjet());
    }

    @Override
    public void applyDefaults(ContratFournisseur e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getNumeroContrat() == null || e.getNumeroContrat().isBlank()) {
            e.setNumeroContrat(ctx.prochainNumero("contrats_fournisseurs"));
        }
    }

    @Override
    public String statutOf(ContratFournisseur e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(ContratFournisseur e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(ContratFournisseur e) {
        return e.getEntiteId();
    }
}
