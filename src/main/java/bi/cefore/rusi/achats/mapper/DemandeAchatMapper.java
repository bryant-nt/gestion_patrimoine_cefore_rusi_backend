// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.mapper;

import bi.cefore.rusi.achats.dto.request.DemandeAchatRequest;
import bi.cefore.rusi.achats.dto.response.DemandeAchatResponse;
import bi.cefore.rusi.achats.entity.DemandeAchat;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour demandes achat.
 */
@Component
public class DemandeAchatMapper implements EntityMapper<DemandeAchat, DemandeAchatRequest, DemandeAchatResponse> {

    @Override
    public DemandeAchat toEntity(DemandeAchatRequest req) {
        DemandeAchat e = new DemandeAchat();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getServiceId() != null) {
            e.setServiceId(req.getServiceId());
        }
        if (req.getDemandeurId() != null) {
            e.setDemandeurId(req.getDemandeurId());
        }
        if (req.getNumeroDemande() != null) {
            e.setNumeroDemande(req.getNumeroDemande());
        }
        if (req.getDateDemande() != null) {
            e.setDateDemande(req.getDateDemande());
        }
        if (req.getObjet() != null) {
            e.setObjet(req.getObjet());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getMotifAchat() != null) {
            e.setMotifAchat(req.getMotifAchat());
        }
        if (req.getPriorite() != null) {
            e.setPriorite(req.getPriorite());
        }
        if (req.getMontantEstime() != null) {
            e.setMontantEstime(req.getMontantEstime());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getDateBesoin() != null) {
            e.setDateBesoin(req.getDateBesoin());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getSoumisPar() != null) {
            e.setSoumisPar(req.getSoumisPar());
        }
        if (req.getDateSoumission() != null) {
            e.setDateSoumission(req.getDateSoumission());
        }
        if (req.getApprouvePar() != null) {
            e.setApprouvePar(req.getApprouvePar());
        }
        if (req.getDateApprobation() != null) {
            e.setDateApprobation(req.getDateApprobation());
        }
        if (req.getMotifRejet() != null) {
            e.setMotifRejet(req.getMotifRejet());
        }
        return e;
    }

    @Override
    public void updateEntity(DemandeAchat e, DemandeAchatRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getServiceId() != null) {
            e.setServiceId(req.getServiceId());
        }
        if (req.getDemandeurId() != null) {
            e.setDemandeurId(req.getDemandeurId());
        }
        if (req.getNumeroDemande() != null) {
            e.setNumeroDemande(req.getNumeroDemande());
        }
        if (req.getDateDemande() != null) {
            e.setDateDemande(req.getDateDemande());
        }
        if (req.getObjet() != null) {
            e.setObjet(req.getObjet());
        }
        e.setDescription(req.getDescription());
        e.setMotifAchat(req.getMotifAchat());
        if (req.getPriorite() != null) {
            e.setPriorite(req.getPriorite());
        }
        if (req.getMontantEstime() != null) {
            e.setMontantEstime(req.getMontantEstime());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        e.setDateBesoin(req.getDateBesoin());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setSoumisPar(req.getSoumisPar());
        e.setDateSoumission(req.getDateSoumission());
        e.setApprouvePar(req.getApprouvePar());
        e.setDateApprobation(req.getDateApprobation());
        e.setMotifRejet(req.getMotifRejet());
    }

    @Override
    public DemandeAchatResponse toResponse(DemandeAchat e) {
        DemandeAchatResponse r = new DemandeAchatResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceBudgetaireId(e.getExerciceBudgetaireId());
        r.setServiceId(e.getServiceId());
        r.setDemandeurId(e.getDemandeurId());
        r.setNumeroDemande(e.getNumeroDemande());
        r.setDateDemande(e.getDateDemande());
        r.setObjet(e.getObjet());
        r.setDescription(e.getDescription());
        r.setMotifAchat(e.getMotifAchat());
        r.setPriorite(e.getPriorite());
        r.setMontantEstime(e.getMontantEstime());
        r.setDeviseId(e.getDeviseId());
        r.setDateBesoin(e.getDateBesoin());
        r.setStatut(e.getStatut());
        r.setSoumisPar(e.getSoumisPar());
        r.setDateSoumission(e.getDateSoumission());
        r.setApprouvePar(e.getApprouvePar());
        r.setDateApprobation(e.getDateApprobation());
        r.setMotifRejet(e.getMotifRejet());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(DemandeAchat e) {
        return new OptionResponse(e.getId(), e.getNumeroDemande(), e.getObjet());
    }

    @Override
    public void applyDefaults(DemandeAchat e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceBudgetaireId() == null) {
            e.setExerciceBudgetaireId(ctx.exerciceBudgetaireId());
        }
        if (e.getDemandeurId() == null) {
            e.setDemandeurId(ctx.utilisateurId());
        }
        if (e.getDateDemande() == null) {
            e.setDateDemande(java.time.LocalDate.now());
        }
        if (e.getSoumisPar() == null) {
            e.setSoumisPar(ctx.utilisateurId());
        }
        if (e.getNumeroDemande() == null || e.getNumeroDemande().isBlank()) {
            e.setNumeroDemande(ctx.prochainNumero("demandes_achat"));
        }
    }

    @Override
    public String statutOf(DemandeAchat e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(DemandeAchat e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(DemandeAchat e) {
        return e.getEntiteId();
    }
}
