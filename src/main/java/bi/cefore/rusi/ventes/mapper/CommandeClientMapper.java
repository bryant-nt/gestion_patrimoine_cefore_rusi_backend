// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.ventes.dto.request.CommandeClientRequest;
import bi.cefore.rusi.ventes.dto.response.CommandeClientResponse;
import bi.cefore.rusi.ventes.entity.CommandeClient;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour commandes clients.
 */
@Component
public class CommandeClientMapper implements EntityMapper<CommandeClient, CommandeClientRequest, CommandeClientResponse> {

    @Override
    public CommandeClient toEntity(CommandeClientRequest req) {
        CommandeClient e = new CommandeClient();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getClientId() != null) {
            e.setClientId(req.getClientId());
        }
        if (req.getNumeroCommande() != null) {
            e.setNumeroCommande(req.getNumeroCommande());
        }
        if (req.getDateCommande() != null) {
            e.setDateCommande(req.getDateCommande());
        }
        if (req.getDateLivraisonPrevue() != null) {
            e.setDateLivraisonPrevue(req.getDateLivraisonPrevue());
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
        if (req.getMontantRemise() != null) {
            e.setMontantRemise(req.getMontantRemise());
        }
        if (req.getMontantTtc() != null) {
            e.setMontantTtc(req.getMontantTtc());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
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
        if (req.getSaisiPar() != null) {
            e.setSaisiPar(req.getSaisiPar());
        }
        if (req.getValidePar() != null) {
            e.setValidePar(req.getValidePar());
        }
        if (req.getDateValidation() != null) {
            e.setDateValidation(req.getDateValidation());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        return e;
    }

    @Override
    public void updateEntity(CommandeClient e, CommandeClientRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getClientId() != null) {
            e.setClientId(req.getClientId());
        }
        if (req.getNumeroCommande() != null) {
            e.setNumeroCommande(req.getNumeroCommande());
        }
        if (req.getDateCommande() != null) {
            e.setDateCommande(req.getDateCommande());
        }
        e.setDateLivraisonPrevue(req.getDateLivraisonPrevue());
        e.setObjet(req.getObjet());
        if (req.getMontantHt() != null) {
            e.setMontantHt(req.getMontantHt());
        }
        if (req.getMontantTaxes() != null) {
            e.setMontantTaxes(req.getMontantTaxes());
        }
        if (req.getMontantRemise() != null) {
            e.setMontantRemise(req.getMontantRemise());
        }
        if (req.getMontantTtc() != null) {
            e.setMontantTtc(req.getMontantTtc());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        e.setAdresseLivraison(req.getAdresseLivraison());
        e.setConditionsPaiement(req.getConditionsPaiement());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getSaisiPar() != null) {
            e.setSaisiPar(req.getSaisiPar());
        }
        e.setValidePar(req.getValidePar());
        e.setDateValidation(req.getDateValidation());
        e.setObservation(req.getObservation());
    }

    @Override
    public CommandeClientResponse toResponse(CommandeClient e) {
        CommandeClientResponse r = new CommandeClientResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceBudgetaireId(e.getExerciceBudgetaireId());
        r.setClientId(e.getClientId());
        r.setNumeroCommande(e.getNumeroCommande());
        r.setDateCommande(e.getDateCommande());
        r.setDateLivraisonPrevue(e.getDateLivraisonPrevue());
        r.setObjet(e.getObjet());
        r.setMontantHt(e.getMontantHt());
        r.setMontantTaxes(e.getMontantTaxes());
        r.setMontantRemise(e.getMontantRemise());
        r.setMontantTtc(e.getMontantTtc());
        r.setDeviseId(e.getDeviseId());
        r.setAdresseLivraison(e.getAdresseLivraison());
        r.setConditionsPaiement(e.getConditionsPaiement());
        r.setStatut(e.getStatut());
        r.setSaisiPar(e.getSaisiPar());
        r.setValidePar(e.getValidePar());
        r.setDateValidation(e.getDateValidation());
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
    public OptionResponse toOption(CommandeClient e) {
        return new OptionResponse(e.getId(), e.getNumeroCommande(), e.getObjet());
    }

    @Override
    public void applyDefaults(CommandeClient e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceBudgetaireId() == null) {
            e.setExerciceBudgetaireId(ctx.exerciceBudgetaireId());
        }
        if (e.getSaisiPar() == null) {
            e.setSaisiPar(ctx.utilisateurId());
        }
        if (e.getNumeroCommande() == null || e.getNumeroCommande().isBlank()) {
            e.setNumeroCommande(ctx.prochainNumero("commandes_clients"));
        }
    }

    @Override
    public String statutOf(CommandeClient e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(CommandeClient e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(CommandeClient e) {
        return e.getEntiteId();
    }
}
