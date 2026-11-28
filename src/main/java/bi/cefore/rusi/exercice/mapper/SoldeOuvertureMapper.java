// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.exercice.mapper;

import bi.cefore.rusi.exercice.dto.request.SoldeOuvertureRequest;
import bi.cefore.rusi.exercice.dto.response.SoldeOuvertureResponse;
import bi.cefore.rusi.exercice.entity.SoldeOuverture;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour soldes ouverture.
 */
@Component
public class SoldeOuvertureMapper implements EntityMapper<SoldeOuverture, SoldeOuvertureRequest, SoldeOuvertureResponse> {

    @Override
    public SoldeOuverture toEntity(SoldeOuvertureRequest req) {
        SoldeOuverture e = new SoldeOuverture();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        if (req.getCompteComptableId() != null) {
            e.setCompteComptableId(req.getCompteComptableId());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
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
        if (req.getMontantDeviseOrigine() != null) {
            e.setMontantDeviseOrigine(req.getMontantDeviseOrigine());
        }
        if (req.getReferenceOrigine() != null) {
            e.setReferenceOrigine(req.getReferenceOrigine());
        }
        if (req.getPieceComptableId() != null) {
            e.setPieceComptableId(req.getPieceComptableId());
        }
        if (req.getDateGeneration() != null) {
            e.setDateGeneration(req.getDateGeneration());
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
    public void updateEntity(SoldeOuverture e, SoldeOuvertureRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        e.setExerciceComptableId(req.getExerciceComptableId());
        e.setCompteComptableId(req.getCompteComptableId());
        e.setDeviseId(req.getDeviseId());
        e.setTiersId(req.getTiersId());
        if (req.getDebit() != null) {
            e.setDebit(req.getDebit());
        }
        if (req.getCredit() != null) {
            e.setCredit(req.getCredit());
        }
        e.setMontantDeviseOrigine(req.getMontantDeviseOrigine());
        e.setReferenceOrigine(req.getReferenceOrigine());
        e.setPieceComptableId(req.getPieceComptableId());
        e.setDateGeneration(req.getDateGeneration());
        e.setGenerePar(req.getGenerePar());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public SoldeOuvertureResponse toResponse(SoldeOuverture e) {
        SoldeOuvertureResponse r = new SoldeOuvertureResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceComptableId(e.getExerciceComptableId());
        r.setCompteComptableId(e.getCompteComptableId());
        r.setDeviseId(e.getDeviseId());
        r.setTiersId(e.getTiersId());
        r.setDebit(e.getDebit());
        r.setCredit(e.getCredit());
        r.setMontantDeviseOrigine(e.getMontantDeviseOrigine());
        r.setReferenceOrigine(e.getReferenceOrigine());
        r.setPieceComptableId(e.getPieceComptableId());
        r.setDateGeneration(e.getDateGeneration());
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
    public OptionResponse toOption(SoldeOuverture e) {
        return new OptionResponse(e.getId(), null, e.getReferenceOrigine());
    }

    @Override
    public void applyDefaults(SoldeOuverture e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceComptableId() == null) {
            e.setExerciceComptableId(ctx.exerciceComptableId());
        }
        if (e.getGenerePar() == null) {
            e.setGenerePar(ctx.utilisateurId());
        }
    }

    @Override
    public String statutOf(SoldeOuverture e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(SoldeOuverture e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }

    @Override
    public Long entiteOf(SoldeOuverture e) {
        return e.getEntiteId();
    }
}
