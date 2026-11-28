// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.mapper;

import bi.cefore.rusi.achats.dto.request.CommandeAchatRequest;
import bi.cefore.rusi.achats.dto.response.CommandeAchatResponse;
import bi.cefore.rusi.achats.entity.CommandeAchat;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour commandes achat.
 */
@Component
public class CommandeAchatMapper implements EntityMapper<CommandeAchat, CommandeAchatRequest, CommandeAchatResponse> {

    @Override
    public CommandeAchat toEntity(CommandeAchatRequest req) {
        CommandeAchat e = new CommandeAchat();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getDemandeAchatId() != null) {
            e.setDemandeAchatId(req.getDemandeAchatId());
        }
        if (req.getConsultationId() != null) {
            e.setConsultationId(req.getConsultationId());
        }
        if (req.getOffreFournisseurId() != null) {
            e.setOffreFournisseurId(req.getOffreFournisseurId());
        }
        if (req.getFournisseurId() != null) {
            e.setFournisseurId(req.getFournisseurId());
        }
        if (req.getNumeroCommande() != null) {
            e.setNumeroCommande(req.getNumeroCommande());
        }
        if (req.getDateCommande() != null) {
            e.setDateCommande(req.getDateCommande());
        }
        if (req.getObjet() != null) {
            e.setObjet(req.getObjet());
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
        if (req.getDateLivraisonPrevue() != null) {
            e.setDateLivraisonPrevue(req.getDateLivraisonPrevue());
        }
        if (req.getAdresseLivraison() != null) {
            e.setAdresseLivraison(req.getAdresseLivraison());
        }
        if (req.getConditionsPaiement() != null) {
            e.setConditionsPaiement(req.getConditionsPaiement());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getPreparePar() != null) {
            e.setPreparePar(req.getPreparePar());
        }
        if (req.getApprouvePar() != null) {
            e.setApprouvePar(req.getApprouvePar());
        }
        if (req.getDateApprobation() != null) {
            e.setDateApprobation(req.getDateApprobation());
        }
        if (req.getDateEnvoiFournisseur() != null) {
            e.setDateEnvoiFournisseur(req.getDateEnvoiFournisseur());
        }
        if (req.getMotifAnnulation() != null) {
            e.setMotifAnnulation(req.getMotifAnnulation());
        }
        return e;
    }

    @Override
    public void updateEntity(CommandeAchat e, CommandeAchatRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        e.setDemandeAchatId(req.getDemandeAchatId());
        e.setConsultationId(req.getConsultationId());
        e.setOffreFournisseurId(req.getOffreFournisseurId());
        if (req.getFournisseurId() != null) {
            e.setFournisseurId(req.getFournisseurId());
        }
        if (req.getNumeroCommande() != null) {
            e.setNumeroCommande(req.getNumeroCommande());
        }
        if (req.getDateCommande() != null) {
            e.setDateCommande(req.getDateCommande());
        }
        if (req.getObjet() != null) {
            e.setObjet(req.getObjet());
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
        e.setDateLivraisonPrevue(req.getDateLivraisonPrevue());
        e.setAdresseLivraison(req.getAdresseLivraison());
        e.setConditionsPaiement(req.getConditionsPaiement());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getPreparePar() != null) {
            e.setPreparePar(req.getPreparePar());
        }
        e.setApprouvePar(req.getApprouvePar());
        e.setDateApprobation(req.getDateApprobation());
        e.setDateEnvoiFournisseur(req.getDateEnvoiFournisseur());
        e.setMotifAnnulation(req.getMotifAnnulation());
    }

    @Override
    public CommandeAchatResponse toResponse(CommandeAchat e) {
        CommandeAchatResponse r = new CommandeAchatResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceBudgetaireId(e.getExerciceBudgetaireId());
        r.setDemandeAchatId(e.getDemandeAchatId());
        r.setConsultationId(e.getConsultationId());
        r.setOffreFournisseurId(e.getOffreFournisseurId());
        r.setFournisseurId(e.getFournisseurId());
        r.setNumeroCommande(e.getNumeroCommande());
        r.setDateCommande(e.getDateCommande());
        r.setObjet(e.getObjet());
        r.setMontantHt(e.getMontantHt());
        r.setMontantTaxes(e.getMontantTaxes());
        r.setMontantTtc(e.getMontantTtc());
        r.setDeviseId(e.getDeviseId());
        r.setDateLivraisonPrevue(e.getDateLivraisonPrevue());
        r.setAdresseLivraison(e.getAdresseLivraison());
        r.setConditionsPaiement(e.getConditionsPaiement());
        r.setStatut(e.getStatut());
        r.setPreparePar(e.getPreparePar());
        r.setApprouvePar(e.getApprouvePar());
        r.setDateApprobation(e.getDateApprobation());
        r.setDateEnvoiFournisseur(e.getDateEnvoiFournisseur());
        r.setMotifAnnulation(e.getMotifAnnulation());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(CommandeAchat e) {
        return new OptionResponse(e.getId(), e.getNumeroCommande(), e.getObjet());
    }

    @Override
    public void applyDefaults(CommandeAchat e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceBudgetaireId() == null) {
            e.setExerciceBudgetaireId(ctx.exerciceBudgetaireId());
        }
        if (e.getPreparePar() == null) {
            e.setPreparePar(ctx.utilisateurId());
        }
        if (e.getNumeroCommande() == null || e.getNumeroCommande().isBlank()) {
            e.setNumeroCommande(ctx.prochainNumero("commandes_achat"));
        }
    }

    @Override
    public String statutOf(CommandeAchat e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(CommandeAchat e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(CommandeAchat e) {
        return e.getEntiteId();
    }
}
