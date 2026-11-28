// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.mapper;

import bi.cefore.rusi.rh.dto.request.HeureSupplementaireRequest;
import bi.cefore.rusi.rh.dto.response.HeureSupplementaireResponse;
import bi.cefore.rusi.rh.entity.HeureSupplementaire;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour heures supplémentaires.
 */
@Component
public class HeureSupplementaireMapper implements EntityMapper<HeureSupplementaire, HeureSupplementaireRequest, HeureSupplementaireResponse> {

    @Override
    public HeureSupplementaire toEntity(HeureSupplementaireRequest req) {
        HeureSupplementaire e = new HeureSupplementaire();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getDateTravail() != null) {
            e.setDateTravail(req.getDateTravail());
        }
        if (req.getHeureDebut() != null) {
            e.setHeureDebut(req.getHeureDebut());
        }
        if (req.getHeureFin() != null) {
            e.setHeureFin(req.getHeureFin());
        }
        if (req.getNombreHeures() != null) {
            e.setNombreHeures(req.getNombreHeures());
        }
        if (req.getTauxMajoration() != null) {
            e.setTauxMajoration(req.getTauxMajoration());
        }
        if (req.getMotif() != null) {
            e.setMotif(req.getMotif());
        }
        if (req.getReferenceAutorisation() != null) {
            e.setReferenceAutorisation(req.getReferenceAutorisation());
        }
        if (req.getMontantEstime() != null) {
            e.setMontantEstime(req.getMontantEstime());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getAutorisePar() != null) {
            e.setAutorisePar(req.getAutorisePar());
        }
        if (req.getValidePar() != null) {
            e.setValidePar(req.getValidePar());
        }
        return e;
    }

    @Override
    public void updateEntity(HeureSupplementaire e, HeureSupplementaireRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getDateTravail() != null) {
            e.setDateTravail(req.getDateTravail());
        }
        if (req.getHeureDebut() != null) {
            e.setHeureDebut(req.getHeureDebut());
        }
        if (req.getHeureFin() != null) {
            e.setHeureFin(req.getHeureFin());
        }
        if (req.getNombreHeures() != null) {
            e.setNombreHeures(req.getNombreHeures());
        }
        e.setTauxMajoration(req.getTauxMajoration());
        if (req.getMotif() != null) {
            e.setMotif(req.getMotif());
        }
        e.setReferenceAutorisation(req.getReferenceAutorisation());
        e.setMontantEstime(req.getMontantEstime());
        e.setDeviseId(req.getDeviseId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setAutorisePar(req.getAutorisePar());
        e.setValidePar(req.getValidePar());
    }

    @Override
    public HeureSupplementaireResponse toResponse(HeureSupplementaire e) {
        HeureSupplementaireResponse r = new HeureSupplementaireResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setEmployeId(e.getEmployeId());
        r.setDateTravail(e.getDateTravail());
        r.setHeureDebut(e.getHeureDebut());
        r.setHeureFin(e.getHeureFin());
        r.setNombreHeures(e.getNombreHeures());
        r.setTauxMajoration(e.getTauxMajoration());
        r.setMotif(e.getMotif());
        r.setReferenceAutorisation(e.getReferenceAutorisation());
        r.setMontantEstime(e.getMontantEstime());
        r.setDeviseId(e.getDeviseId());
        r.setStatut(e.getStatut());
        r.setAutorisePar(e.getAutorisePar());
        r.setValidePar(e.getValidePar());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(HeureSupplementaire e) {
        return new OptionResponse(e.getId(), null, e.getMotif());
    }

    @Override
    public void applyDefaults(HeureSupplementaire e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(HeureSupplementaire e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(HeureSupplementaire e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "EN_ATTENTE";
    }

    @Override
    public Long entiteOf(HeureSupplementaire e) {
        return e.getEntiteId();
    }
}
