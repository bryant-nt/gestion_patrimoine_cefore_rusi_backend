// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.mapper;

import bi.cefore.rusi.patrimoine.dto.request.AffectationImmobilisationRequest;
import bi.cefore.rusi.patrimoine.dto.response.AffectationImmobilisationResponse;
import bi.cefore.rusi.patrimoine.entity.AffectationImmobilisation;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour affectations immobilisations.
 */
@Component
public class AffectationImmobilisationMapper implements EntityMapper<AffectationImmobilisation, AffectationImmobilisationRequest, AffectationImmobilisationResponse> {

    @Override
    public AffectationImmobilisation toEntity(AffectationImmobilisationRequest req) {
        AffectationImmobilisation e = new AffectationImmobilisation();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getImmobilisationId() != null) {
            e.setImmobilisationId(req.getImmobilisationId());
        }
        if (req.getServiceId() != null) {
            e.setServiceId(req.getServiceId());
        }
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        if (req.getPosteId() != null) {
            e.setPosteId(req.getPosteId());
        }
        if (req.getLieuAffectation() != null) {
            e.setLieuAffectation(req.getLieuAffectation());
        }
        if (req.getDateAffectation() != null) {
            e.setDateAffectation(req.getDateAffectation());
        }
        if (req.getDateFinAffectation() != null) {
            e.setDateFinAffectation(req.getDateFinAffectation());
        }
        if (req.getAffectePar() != null) {
            e.setAffectePar(req.getAffectePar());
        }
        if (req.getReceptionnePar() != null) {
            e.setReceptionnePar(req.getReceptionnePar());
        }
        if (req.getEtatInitial() != null) {
            e.setEtatInitial(req.getEtatInitial());
        }
        if (req.getEtatFinal() != null) {
            e.setEtatFinal(req.getEtatFinal());
        }
        if (req.getReferenceDocument() != null) {
            e.setReferenceDocument(req.getReferenceDocument());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        return e;
    }

    @Override
    public void updateEntity(AffectationImmobilisation e, AffectationImmobilisationRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getImmobilisationId() != null) {
            e.setImmobilisationId(req.getImmobilisationId());
        }
        e.setServiceId(req.getServiceId());
        e.setUtilisateurId(req.getUtilisateurId());
        e.setPosteId(req.getPosteId());
        e.setLieuAffectation(req.getLieuAffectation());
        if (req.getDateAffectation() != null) {
            e.setDateAffectation(req.getDateAffectation());
        }
        e.setDateFinAffectation(req.getDateFinAffectation());
        if (req.getAffectePar() != null) {
            e.setAffectePar(req.getAffectePar());
        }
        e.setReceptionnePar(req.getReceptionnePar());
        e.setEtatInitial(req.getEtatInitial());
        e.setEtatFinal(req.getEtatFinal());
        e.setReferenceDocument(req.getReferenceDocument());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setObservation(req.getObservation());
    }

    @Override
    public AffectationImmobilisationResponse toResponse(AffectationImmobilisation e) {
        AffectationImmobilisationResponse r = new AffectationImmobilisationResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setImmobilisationId(e.getImmobilisationId());
        r.setServiceId(e.getServiceId());
        r.setUtilisateurId(e.getUtilisateurId());
        r.setPosteId(e.getPosteId());
        r.setLieuAffectation(e.getLieuAffectation());
        r.setDateAffectation(e.getDateAffectation());
        r.setDateFinAffectation(e.getDateFinAffectation());
        r.setAffectePar(e.getAffectePar());
        r.setReceptionnePar(e.getReceptionnePar());
        r.setEtatInitial(e.getEtatInitial());
        r.setEtatFinal(e.getEtatFinal());
        r.setReferenceDocument(e.getReferenceDocument());
        r.setStatut(e.getStatut());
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
    public OptionResponse toOption(AffectationImmobilisation e) {
        return new OptionResponse(e.getId(), null, e.getLieuAffectation());
    }

    @Override
    public void applyDefaults(AffectationImmobilisation e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getAffectePar() == null) {
            e.setAffectePar(ctx.utilisateurId());
        }
    }

    @Override
    public String statutOf(AffectationImmobilisation e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(AffectationImmobilisation e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }

    @Override
    public Long entiteOf(AffectationImmobilisation e) {
        return e.getEntiteId();
    }
}
