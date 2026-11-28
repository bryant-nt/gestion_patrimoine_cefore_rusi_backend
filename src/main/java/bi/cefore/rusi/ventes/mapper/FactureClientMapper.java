// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.ventes.dto.request.FactureClientRequest;
import bi.cefore.rusi.ventes.dto.response.FactureClientResponse;
import bi.cefore.rusi.ventes.entity.FactureClient;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour factures clients.
 */
@Component
public class FactureClientMapper implements EntityMapper<FactureClient, FactureClientRequest, FactureClientResponse> {

    @Override
    public FactureClient toEntity(FactureClientRequest req) {
        FactureClient e = new FactureClient();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getClientId() != null) {
            e.setClientId(req.getClientId());
        }
        if (req.getCommandeClientId() != null) {
            e.setCommandeClientId(req.getCommandeClientId());
        }
        if (req.getNumeroFacture() != null) {
            e.setNumeroFacture(req.getNumeroFacture());
        }
        if (req.getDateFacture() != null) {
            e.setDateFacture(req.getDateFacture());
        }
        if (req.getDateEcheance() != null) {
            e.setDateEcheance(req.getDateEcheance());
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
        if (req.getMontantEncaisse() != null) {
            e.setMontantEncaisse(req.getMontantEncaisse());
        }
        if (req.getMontantRestant() != null) {
            e.setMontantRestant(req.getMontantRestant());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getReferenceExterne() != null) {
            e.setReferenceExterne(req.getReferenceExterne());
        }
        if (req.getFichierFacture() != null) {
            e.setFichierFacture(req.getFichierFacture());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getEmisPar() != null) {
            e.setEmisPar(req.getEmisPar());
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
    public void updateEntity(FactureClient e, FactureClientRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getClientId() != null) {
            e.setClientId(req.getClientId());
        }
        e.setCommandeClientId(req.getCommandeClientId());
        if (req.getNumeroFacture() != null) {
            e.setNumeroFacture(req.getNumeroFacture());
        }
        if (req.getDateFacture() != null) {
            e.setDateFacture(req.getDateFacture());
        }
        e.setDateEcheance(req.getDateEcheance());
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
        if (req.getMontantEncaisse() != null) {
            e.setMontantEncaisse(req.getMontantEncaisse());
        }
        if (req.getMontantRestant() != null) {
            e.setMontantRestant(req.getMontantRestant());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        e.setReferenceExterne(req.getReferenceExterne());
        e.setFichierFacture(req.getFichierFacture());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getEmisPar() != null) {
            e.setEmisPar(req.getEmisPar());
        }
        e.setValidePar(req.getValidePar());
        e.setDateValidation(req.getDateValidation());
        e.setObservation(req.getObservation());
    }

    @Override
    public FactureClientResponse toResponse(FactureClient e) {
        FactureClientResponse r = new FactureClientResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceComptableId(e.getExerciceComptableId());
        r.setExerciceBudgetaireId(e.getExerciceBudgetaireId());
        r.setClientId(e.getClientId());
        r.setCommandeClientId(e.getCommandeClientId());
        r.setNumeroFacture(e.getNumeroFacture());
        r.setDateFacture(e.getDateFacture());
        r.setDateEcheance(e.getDateEcheance());
        r.setMontantHt(e.getMontantHt());
        r.setMontantTaxes(e.getMontantTaxes());
        r.setMontantRemise(e.getMontantRemise());
        r.setMontantTtc(e.getMontantTtc());
        r.setMontantEncaisse(e.getMontantEncaisse());
        r.setMontantRestant(e.getMontantRestant());
        r.setDeviseId(e.getDeviseId());
        r.setReferenceExterne(e.getReferenceExterne());
        r.setFichierFacture(e.getFichierFacture());
        r.setStatut(e.getStatut());
        r.setEmisPar(e.getEmisPar());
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
    public OptionResponse toOption(FactureClient e) {
        return new OptionResponse(e.getId(), e.getNumeroFacture(), e.getNumeroFacture());
    }

    @Override
    public void applyDefaults(FactureClient e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceComptableId() == null) {
            e.setExerciceComptableId(ctx.exerciceComptableId());
        }
        if (e.getExerciceBudgetaireId() == null) {
            e.setExerciceBudgetaireId(ctx.exerciceBudgetaireId());
        }
        if (e.getEmisPar() == null) {
            e.setEmisPar(ctx.utilisateurId());
        }
        if (e.getNumeroFacture() == null || e.getNumeroFacture().isBlank()) {
            e.setNumeroFacture(ctx.prochainNumero("factures_clients"));
        }
    }

    @Override
    public String statutOf(FactureClient e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(FactureClient e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(FactureClient e) {
        return e.getEntiteId();
    }
}
