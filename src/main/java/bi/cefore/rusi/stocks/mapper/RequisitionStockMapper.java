// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.stocks.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.stocks.dto.request.RequisitionStockRequest;
import bi.cefore.rusi.stocks.dto.response.RequisitionStockResponse;
import bi.cefore.rusi.stocks.entity.RequisitionStock;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour réquisitions stock.
 */
@Component
public class RequisitionStockMapper implements EntityMapper<RequisitionStock, RequisitionStockRequest, RequisitionStockResponse> {

    @Override
    public RequisitionStock toEntity(RequisitionStockRequest req) {
        RequisitionStock e = new RequisitionStock();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getEntrepotId() != null) {
            e.setEntrepotId(req.getEntrepotId());
        }
        if (req.getServiceId() != null) {
            e.setServiceId(req.getServiceId());
        }
        if (req.getNumeroRequisition() != null) {
            e.setNumeroRequisition(req.getNumeroRequisition());
        }
        if (req.getDateRequisition() != null) {
            e.setDateRequisition(req.getDateRequisition());
        }
        if (req.getDemandeurId() != null) {
            e.setDemandeurId(req.getDemandeurId());
        }
        if (req.getMotif() != null) {
            e.setMotif(req.getMotif());
        }
        if (req.getPriorite() != null) {
            e.setPriorite(req.getPriorite());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getValidePar() != null) {
            e.setValidePar(req.getValidePar());
        }
        if (req.getDateValidation() != null) {
            e.setDateValidation(req.getDateValidation());
        }
        if (req.getPreparePar() != null) {
            e.setPreparePar(req.getPreparePar());
        }
        if (req.getDatePreparation() != null) {
            e.setDatePreparation(req.getDatePreparation());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        return e;
    }

    @Override
    public void updateEntity(RequisitionStock e, RequisitionStockRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceBudgetaireId() != null) {
            e.setExerciceBudgetaireId(req.getExerciceBudgetaireId());
        }
        if (req.getEntrepotId() != null) {
            e.setEntrepotId(req.getEntrepotId());
        }
        e.setServiceId(req.getServiceId());
        if (req.getNumeroRequisition() != null) {
            e.setNumeroRequisition(req.getNumeroRequisition());
        }
        if (req.getDateRequisition() != null) {
            e.setDateRequisition(req.getDateRequisition());
        }
        if (req.getDemandeurId() != null) {
            e.setDemandeurId(req.getDemandeurId());
        }
        if (req.getMotif() != null) {
            e.setMotif(req.getMotif());
        }
        if (req.getPriorite() != null) {
            e.setPriorite(req.getPriorite());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setValidePar(req.getValidePar());
        e.setDateValidation(req.getDateValidation());
        e.setPreparePar(req.getPreparePar());
        e.setDatePreparation(req.getDatePreparation());
        e.setObservation(req.getObservation());
    }

    @Override
    public RequisitionStockResponse toResponse(RequisitionStock e) {
        RequisitionStockResponse r = new RequisitionStockResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceBudgetaireId(e.getExerciceBudgetaireId());
        r.setEntrepotId(e.getEntrepotId());
        r.setServiceId(e.getServiceId());
        r.setNumeroRequisition(e.getNumeroRequisition());
        r.setDateRequisition(e.getDateRequisition());
        r.setDemandeurId(e.getDemandeurId());
        r.setMotif(e.getMotif());
        r.setPriorite(e.getPriorite());
        r.setStatut(e.getStatut());
        r.setValidePar(e.getValidePar());
        r.setDateValidation(e.getDateValidation());
        r.setPreparePar(e.getPreparePar());
        r.setDatePreparation(e.getDatePreparation());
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
    public OptionResponse toOption(RequisitionStock e) {
        return new OptionResponse(e.getId(), e.getNumeroRequisition(), e.getNumeroRequisition());
    }

    @Override
    public void applyDefaults(RequisitionStock e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceBudgetaireId() == null) {
            e.setExerciceBudgetaireId(ctx.exerciceBudgetaireId());
        }
        if (e.getDemandeurId() == null) {
            e.setDemandeurId(ctx.utilisateurId());
        }
        if (e.getPreparePar() == null) {
            e.setPreparePar(ctx.utilisateurId());
        }
        if (e.getNumeroRequisition() == null || e.getNumeroRequisition().isBlank()) {
            e.setNumeroRequisition(ctx.prochainNumero("requisitions_stock"));
        }
    }

    @Override
    public String statutOf(RequisitionStock e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(RequisitionStock e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(RequisitionStock e) {
        return e.getEntiteId();
    }
}
