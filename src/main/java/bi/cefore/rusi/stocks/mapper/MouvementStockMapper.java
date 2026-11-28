// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.stocks.dto.request.MouvementStockRequest;
import bi.cefore.rusi.stocks.dto.response.MouvementStockResponse;
import bi.cefore.rusi.stocks.entity.MouvementStock;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour mouvements stock.
 */
@Component
public class MouvementStockMapper implements EntityMapper<MouvementStock, MouvementStockRequest, MouvementStockResponse> {

    @Override
    public MouvementStock toEntity(MouvementStockRequest req) {
        MouvementStock e = new MouvementStock();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getNumeroMouvement() != null) {
            e.setNumeroMouvement(req.getNumeroMouvement());
        }
        if (req.getTypeMouvement() != null) {
            e.setTypeMouvement(req.getTypeMouvement());
        }
        if (req.getDateMouvement() != null) {
            e.setDateMouvement(req.getDateMouvement());
        }
        if (req.getEntrepotSourceId() != null) {
            e.setEntrepotSourceId(req.getEntrepotSourceId());
        }
        if (req.getEntrepotDestinationId() != null) {
            e.setEntrepotDestinationId(req.getEntrepotDestinationId());
        }
        if (req.getReferenceDocument() != null) {
            e.setReferenceDocument(req.getReferenceDocument());
        }
        if (req.getFournisseurId() != null) {
            e.setFournisseurId(req.getFournisseurId());
        }
        if (req.getTiersId() != null) {
            e.setTiersId(req.getTiersId());
        }
        if (req.getDemandeurId() != null) {
            e.setDemandeurId(req.getDemandeurId());
        }
        if (req.getMotif() != null) {
            e.setMotif(req.getMotif());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getPreparePar() != null) {
            e.setPreparePar(req.getPreparePar());
        }
        if (req.getValidePar() != null) {
            e.setValidePar(req.getValidePar());
        }
        if (req.getDateValidation() != null) {
            e.setDateValidation(req.getDateValidation());
        }
        if (req.getExecutePar() != null) {
            e.setExecutePar(req.getExecutePar());
        }
        if (req.getDateExecution() != null) {
            e.setDateExecution(req.getDateExecution());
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
    public void updateEntity(MouvementStock e, MouvementStockRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getNumeroMouvement() != null) {
            e.setNumeroMouvement(req.getNumeroMouvement());
        }
        if (req.getTypeMouvement() != null) {
            e.setTypeMouvement(req.getTypeMouvement());
        }
        if (req.getDateMouvement() != null) {
            e.setDateMouvement(req.getDateMouvement());
        }
        e.setEntrepotSourceId(req.getEntrepotSourceId());
        e.setEntrepotDestinationId(req.getEntrepotDestinationId());
        e.setReferenceDocument(req.getReferenceDocument());
        e.setFournisseurId(req.getFournisseurId());
        e.setTiersId(req.getTiersId());
        e.setDemandeurId(req.getDemandeurId());
        e.setMotif(req.getMotif());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getPreparePar() != null) {
            e.setPreparePar(req.getPreparePar());
        }
        e.setValidePar(req.getValidePar());
        e.setDateValidation(req.getDateValidation());
        e.setExecutePar(req.getExecutePar());
        e.setDateExecution(req.getDateExecution());
        e.setPieceComptableId(req.getPieceComptableId());
        e.setObservation(req.getObservation());
    }

    @Override
    public MouvementStockResponse toResponse(MouvementStock e) {
        MouvementStockResponse r = new MouvementStockResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceComptableId(e.getExerciceComptableId());
        r.setExerciceBudgetaireId(e.getExerciceBudgetaireId());
        r.setNumeroMouvement(e.getNumeroMouvement());
        r.setTypeMouvement(e.getTypeMouvement());
        r.setDateMouvement(e.getDateMouvement());
        r.setEntrepotSourceId(e.getEntrepotSourceId());
        r.setEntrepotDestinationId(e.getEntrepotDestinationId());
        r.setReferenceDocument(e.getReferenceDocument());
        r.setFournisseurId(e.getFournisseurId());
        r.setTiersId(e.getTiersId());
        r.setDemandeurId(e.getDemandeurId());
        r.setMotif(e.getMotif());
        r.setStatut(e.getStatut());
        r.setPreparePar(e.getPreparePar());
        r.setValidePar(e.getValidePar());
        r.setDateValidation(e.getDateValidation());
        r.setExecutePar(e.getExecutePar());
        r.setDateExecution(e.getDateExecution());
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
    public OptionResponse toOption(MouvementStock e) {
        return new OptionResponse(e.getId(), e.getNumeroMouvement(), e.getNumeroMouvement());
    }

    @Override
    public void applyDefaults(MouvementStock e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceComptableId() == null) {
            e.setExerciceComptableId(ctx.exerciceComptableId());
        }
        if (e.getExerciceBudgetaireId() == null) {
            e.setExerciceBudgetaireId(ctx.exerciceBudgetaireId());
        }
        if (e.getDateMouvement() == null) {
            e.setDateMouvement(LocalDateTime.now());
        }
        if (e.getDemandeurId() == null) {
            e.setDemandeurId(ctx.utilisateurId());
        }
        if (e.getPreparePar() == null) {
            e.setPreparePar(ctx.utilisateurId());
        }
        if (e.getExecutePar() == null) {
            e.setExecutePar(ctx.utilisateurId());
        }
        if (e.getNumeroMouvement() == null || e.getNumeroMouvement().isBlank()) {
            e.setNumeroMouvement(ctx.prochainNumero("mouvements_stock"));
        }
    }

    @Override
    public String statutOf(MouvementStock e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(MouvementStock e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(MouvementStock e) {
        return e.getEntiteId();
    }
}
