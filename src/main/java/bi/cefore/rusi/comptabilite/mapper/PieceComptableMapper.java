// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.mapper;

import bi.cefore.rusi.comptabilite.dto.request.PieceComptableRequest;
import bi.cefore.rusi.comptabilite.dto.response.PieceComptableResponse;
import bi.cefore.rusi.comptabilite.entity.PieceComptable;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour pièces comptables.
 */
@Component
public class PieceComptableMapper implements EntityMapper<PieceComptable, PieceComptableRequest, PieceComptableResponse> {

    @Override
    public PieceComptable toEntity(PieceComptableRequest req) {
        PieceComptable e = new PieceComptable();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        if (req.getPeriodeComptableId() != null) {
            e.setPeriodeComptableId(req.getPeriodeComptableId());
        }
        if (req.getJournalId() != null) {
            e.setJournalId(req.getJournalId());
        }
        if (req.getNumeroPiece() != null) {
            e.setNumeroPiece(req.getNumeroPiece());
        }
        if (req.getDatePiece() != null) {
            e.setDatePiece(req.getDatePiece());
        }
        if (req.getDateComptabilisation() != null) {
            e.setDateComptabilisation(req.getDateComptabilisation());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getReferenceExterne() != null) {
            e.setReferenceExterne(req.getReferenceExterne());
        }
        if (req.getTypePiece() != null) {
            e.setTypePiece(req.getTypePiece());
        }
        if (req.getSourceModule() != null) {
            e.setSourceModule(req.getSourceModule());
        }
        if (req.getSourceId() != null) {
            e.setSourceId(req.getSourceId());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getTotalDebit() != null) {
            e.setTotalDebit(req.getTotalDebit());
        }
        if (req.getTotalCredit() != null) {
            e.setTotalCredit(req.getTotalCredit());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getCreePar() != null) {
            e.setCreePar(req.getCreePar());
        }
        if (req.getControlePar() != null) {
            e.setControlePar(req.getControlePar());
        }
        if (req.getApprouvePar() != null) {
            e.setApprouvePar(req.getApprouvePar());
        }
        if (req.getComptabilisePar() != null) {
            e.setComptabilisePar(req.getComptabilisePar());
        }
        if (req.getDateValidation() != null) {
            e.setDateValidation(req.getDateValidation());
        }
        if (req.getPieceExtourneeId() != null) {
            e.setPieceExtourneeId(req.getPieceExtourneeId());
        }
        if (req.getDateEcheance() != null) {
            e.setDateEcheance(req.getDateEcheance());
        }
        if (req.getMotifRejet() != null) {
            e.setMotifRejet(req.getMotifRejet());
        }
        return e;
    }

    @Override
    public void updateEntity(PieceComptable e, PieceComptableRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        if (req.getPeriodeComptableId() != null) {
            e.setPeriodeComptableId(req.getPeriodeComptableId());
        }
        if (req.getJournalId() != null) {
            e.setJournalId(req.getJournalId());
        }
        e.setNumeroPiece(req.getNumeroPiece());
        if (req.getDatePiece() != null) {
            e.setDatePiece(req.getDatePiece());
        }
        e.setDateComptabilisation(req.getDateComptabilisation());
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setReferenceExterne(req.getReferenceExterne());
        if (req.getTypePiece() != null) {
            e.setTypePiece(req.getTypePiece());
        }
        e.setSourceModule(req.getSourceModule());
        e.setSourceId(req.getSourceId());
        e.setDeviseId(req.getDeviseId());
        if (req.getTotalDebit() != null) {
            e.setTotalDebit(req.getTotalDebit());
        }
        if (req.getTotalCredit() != null) {
            e.setTotalCredit(req.getTotalCredit());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setCreePar(req.getCreePar());
        e.setControlePar(req.getControlePar());
        e.setApprouvePar(req.getApprouvePar());
        e.setComptabilisePar(req.getComptabilisePar());
        e.setDateValidation(req.getDateValidation());
        e.setPieceExtourneeId(req.getPieceExtourneeId());
        e.setDateEcheance(req.getDateEcheance());
        e.setMotifRejet(req.getMotifRejet());
    }

    @Override
    public PieceComptableResponse toResponse(PieceComptable e) {
        PieceComptableResponse r = new PieceComptableResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceComptableId(e.getExerciceComptableId());
        r.setPeriodeComptableId(e.getPeriodeComptableId());
        r.setJournalId(e.getJournalId());
        r.setNumeroPiece(e.getNumeroPiece());
        r.setDatePiece(e.getDatePiece());
        r.setDateComptabilisation(e.getDateComptabilisation());
        r.setLibelle(e.getLibelle());
        r.setReferenceExterne(e.getReferenceExterne());
        r.setTypePiece(e.getTypePiece());
        r.setSourceModule(e.getSourceModule());
        r.setSourceId(e.getSourceId());
        r.setDeviseId(e.getDeviseId());
        r.setTotalDebit(e.getTotalDebit());
        r.setTotalCredit(e.getTotalCredit());
        r.setStatut(e.getStatut());
        r.setCreePar(e.getCreePar());
        r.setControlePar(e.getControlePar());
        r.setApprouvePar(e.getApprouvePar());
        r.setComptabilisePar(e.getComptabilisePar());
        r.setDateValidation(e.getDateValidation());
        r.setPieceExtourneeId(e.getPieceExtourneeId());
        r.setDateEcheance(e.getDateEcheance());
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
    public OptionResponse toOption(PieceComptable e) {
        return new OptionResponse(e.getId(), e.getNumeroPiece(), e.getLibelle());
    }

    @Override
    public void applyDefaults(PieceComptable e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceComptableId() == null) {
            e.setExerciceComptableId(ctx.exerciceComptableId());
        }
        if (e.getCreePar() == null) {
            e.setCreePar(ctx.utilisateurId());
        }
    }

    @Override
    public String statutOf(PieceComptable e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(PieceComptable e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(PieceComptable e) {
        return e.getEntiteId();
    }
}
