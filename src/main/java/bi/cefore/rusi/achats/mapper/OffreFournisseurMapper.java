// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.mapper;

import bi.cefore.rusi.achats.dto.request.OffreFournisseurRequest;
import bi.cefore.rusi.achats.dto.response.OffreFournisseurResponse;
import bi.cefore.rusi.achats.entity.OffreFournisseur;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour offres fournisseurs.
 */
@Component
public class OffreFournisseurMapper implements EntityMapper<OffreFournisseur, OffreFournisseurRequest, OffreFournisseurResponse> {

    @Override
    public OffreFournisseur toEntity(OffreFournisseurRequest req) {
        OffreFournisseur e = new OffreFournisseur();
        if (req.getConsultationId() != null) {
            e.setConsultationId(req.getConsultationId());
        }
        if (req.getFournisseurId() != null) {
            e.setFournisseurId(req.getFournisseurId());
        }
        if (req.getNumeroOffre() != null) {
            e.setNumeroOffre(req.getNumeroOffre());
        }
        if (req.getDateOffre() != null) {
            e.setDateOffre(req.getDateOffre());
        }
        if (req.getDateReception() != null) {
            e.setDateReception(req.getDateReception());
        }
        if (req.getMontantHt() != null) {
            e.setMontantHt(req.getMontantHt());
        }
        if (req.getMontantTaxes() != null) {
            e.setMontantTaxes(req.getMontantTaxes());
        }
        if (req.getMontantTtc() != null) {
            e.setMontantTtc(req.getMontantTtc());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getDelaiLivraison() != null) {
            e.setDelaiLivraison(req.getDelaiLivraison());
        }
        if (req.getDureeValidite() != null) {
            e.setDureeValidite(req.getDureeValidite());
        }
        if (req.getConditionsPaiement() != null) {
            e.setConditionsPaiement(req.getConditionsPaiement());
        }
        if (req.getDescriptionTechnique() != null) {
            e.setDescriptionTechnique(req.getDescriptionTechnique());
        }
        if (req.getNoteTechnique() != null) {
            e.setNoteTechnique(req.getNoteTechnique());
        }
        if (req.getNoteFinanciere() != null) {
            e.setNoteFinanciere(req.getNoteFinanciere());
        }
        if (req.getNoteFinale() != null) {
            e.setNoteFinale(req.getNoteFinale());
        }
        if (req.getRangClassement() != null) {
            e.setRangClassement(req.getRangClassement());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getMotifRejet() != null) {
            e.setMotifRejet(req.getMotifRejet());
        }
        if (req.getDocumentId() != null) {
            e.setDocumentId(req.getDocumentId());
        }
        return e;
    }

    @Override
    public void updateEntity(OffreFournisseur e, OffreFournisseurRequest req) {
        if (req.getConsultationId() != null) {
            e.setConsultationId(req.getConsultationId());
        }
        if (req.getFournisseurId() != null) {
            e.setFournisseurId(req.getFournisseurId());
        }
        e.setNumeroOffre(req.getNumeroOffre());
        if (req.getDateOffre() != null) {
            e.setDateOffre(req.getDateOffre());
        }
        if (req.getDateReception() != null) {
            e.setDateReception(req.getDateReception());
        }
        if (req.getMontantHt() != null) {
            e.setMontantHt(req.getMontantHt());
        }
        if (req.getMontantTaxes() != null) {
            e.setMontantTaxes(req.getMontantTaxes());
        }
        if (req.getMontantTtc() != null) {
            e.setMontantTtc(req.getMontantTtc());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        e.setDelaiLivraison(req.getDelaiLivraison());
        e.setDureeValidite(req.getDureeValidite());
        e.setConditionsPaiement(req.getConditionsPaiement());
        e.setDescriptionTechnique(req.getDescriptionTechnique());
        e.setNoteTechnique(req.getNoteTechnique());
        e.setNoteFinanciere(req.getNoteFinanciere());
        e.setNoteFinale(req.getNoteFinale());
        e.setRangClassement(req.getRangClassement());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setMotifRejet(req.getMotifRejet());
        e.setDocumentId(req.getDocumentId());
    }

    @Override
    public OffreFournisseurResponse toResponse(OffreFournisseur e) {
        OffreFournisseurResponse r = new OffreFournisseurResponse();
        r.setId(e.getId());
        r.setConsultationId(e.getConsultationId());
        r.setFournisseurId(e.getFournisseurId());
        r.setNumeroOffre(e.getNumeroOffre());
        r.setDateOffre(e.getDateOffre());
        r.setDateReception(e.getDateReception());
        r.setMontantHt(e.getMontantHt());
        r.setMontantTaxes(e.getMontantTaxes());
        r.setMontantTtc(e.getMontantTtc());
        r.setDeviseId(e.getDeviseId());
        r.setDelaiLivraison(e.getDelaiLivraison());
        r.setDureeValidite(e.getDureeValidite());
        r.setConditionsPaiement(e.getConditionsPaiement());
        r.setDescriptionTechnique(e.getDescriptionTechnique());
        r.setNoteTechnique(e.getNoteTechnique());
        r.setNoteFinanciere(e.getNoteFinanciere());
        r.setNoteFinale(e.getNoteFinale());
        r.setRangClassement(e.getRangClassement());
        r.setStatut(e.getStatut());
        r.setMotifRejet(e.getMotifRejet());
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
    public OptionResponse toOption(OffreFournisseur e) {
        return new OptionResponse(e.getId(), e.getNumeroOffre(), e.getNumeroOffre());
    }

    @Override
    public void applyDefaults(OffreFournisseur e, AutoFillContext ctx) {
        if (e.getDateReception() == null) {
            e.setDateReception(LocalDateTime.now());
        }
    }

    @Override
    public String statutOf(OffreFournisseur e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(OffreFournisseur e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "RECUE";
    }
}
