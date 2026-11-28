// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.mapper;

import bi.cefore.rusi.exercice.dto.request.ReportANouveauRequest;
import bi.cefore.rusi.exercice.dto.response.ReportANouveauResponse;
import bi.cefore.rusi.exercice.entity.ReportANouveau;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour reports à nouveau.
 */
@Component
public class ReportANouveauMapper implements EntityMapper<ReportANouveau, ReportANouveauRequest, ReportANouveauResponse> {

    @Override
    public ReportANouveau toEntity(ReportANouveauRequest req) {
        ReportANouveau e = new ReportANouveau();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceOrigineId() != null) {
            e.setExerciceOrigineId(req.getExerciceOrigineId());
        }
        if (req.getExerciceDestinationId() != null) {
            e.setExerciceDestinationId(req.getExerciceDestinationId());
        }
        if (req.getCompteComptableId() != null) {
            e.setCompteComptableId(req.getCompteComptableId());
        }
        if (req.getTiersId() != null) {
            e.setTiersId(req.getTiersId());
        }
        if (req.getDebit() != null) {
            e.setDebit(req.getDebit());
        }
        if (req.getCredit() != null) {
            e.setCredit(req.getCredit());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getDateReport() != null) {
            e.setDateReport(req.getDateReport());
        }
        if (req.getPieceComptableId() != null) {
            e.setPieceComptableId(req.getPieceComptableId());
        }
        if (req.getGenerePar() != null) {
            e.setGenerePar(req.getGenerePar());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(ReportANouveau e, ReportANouveauRequest req) {
        e.setEntiteId(req.getEntiteId());
        e.setExerciceOrigineId(req.getExerciceOrigineId());
        e.setExerciceDestinationId(req.getExerciceDestinationId());
        e.setCompteComptableId(req.getCompteComptableId());
        e.setTiersId(req.getTiersId());
        if (req.getDebit() != null) {
            e.setDebit(req.getDebit());
        }
        if (req.getCredit() != null) {
            e.setCredit(req.getCredit());
        }
        e.setDeviseId(req.getDeviseId());
        if (req.getDateReport() != null) {
            e.setDateReport(req.getDateReport());
        }
        e.setPieceComptableId(req.getPieceComptableId());
        e.setGenerePar(req.getGenerePar());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public ReportANouveauResponse toResponse(ReportANouveau e) {
        ReportANouveauResponse r = new ReportANouveauResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceOrigineId(e.getExerciceOrigineId());
        r.setExerciceDestinationId(e.getExerciceDestinationId());
        r.setCompteComptableId(e.getCompteComptableId());
        r.setTiersId(e.getTiersId());
        r.setDebit(e.getDebit());
        r.setCredit(e.getCredit());
        r.setDeviseId(e.getDeviseId());
        r.setDateReport(e.getDateReport());
        r.setPieceComptableId(e.getPieceComptableId());
        r.setGenerePar(e.getGenerePar());
        r.setStatut(e.getStatut());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(ReportANouveau e) {
        return new OptionResponse(e.getId(), null, e.getStatut());
    }

    @Override
    public void applyDefaults(ReportANouveau e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateReport() == null) {
            e.setDateReport(LocalDateTime.now());
        }
        if (e.getGenerePar() == null) {
            e.setGenerePar(ctx.utilisateurId());
        }
    }

    @Override
    public String statutOf(ReportANouveau e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(ReportANouveau e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }

    @Override
    public Long entiteOf(ReportANouveau e) {
        return e.getEntiteId();
    }
}
