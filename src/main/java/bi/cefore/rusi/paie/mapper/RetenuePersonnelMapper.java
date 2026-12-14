// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.mapper;

import bi.cefore.rusi.paie.dto.request.RetenuePersonnelRequest;
import bi.cefore.rusi.paie.dto.response.RetenuePersonnelResponse;
import bi.cefore.rusi.paie.entity.RetenuePersonnel;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour retenues personnel.
 */
@Component
public class RetenuePersonnelMapper implements EntityMapper<RetenuePersonnel, RetenuePersonnelRequest, RetenuePersonnelResponse> {

    @Override
    public RetenuePersonnel toEntity(RetenuePersonnelRequest req) {
        RetenuePersonnel e = new RetenuePersonnel();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getRubriqueId() != null) {
            e.setRubriqueId(req.getRubriqueId());
        }
        if (req.getPeriodePaieId() != null) {
            e.setPeriodePaieId(req.getPeriodePaieId());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getMontant() != null) {
            e.setMontant(req.getMontant());
        }
        if (req.getTauxBase() != null) {
            e.setTauxBase(req.getTauxBase());
        }
        if (req.getEstRecurrente() != null) {
            e.setEstRecurrente(req.getEstRecurrente());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getDateApplication() != null) {
            e.setDateApplication(req.getDateApplication());
        }
        if (req.getMotif() != null) {
            e.setMotif(req.getMotif());
        }
        if (req.getReferenceDocument() != null) {
            e.setReferenceDocument(req.getReferenceDocument());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getValidePar() != null) {
            e.setValidePar(req.getValidePar());
        }
        return e;
    }

    @Override
    public void updateEntity(RetenuePersonnel e, RetenuePersonnelRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getRubriqueId() != null) {
            e.setRubriqueId(req.getRubriqueId());
        }
        e.setPeriodePaieId(req.getPeriodePaieId());
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getMontant() != null) {
            e.setMontant(req.getMontant());
        }
        e.setTauxBase(req.getTauxBase());
        if (req.getEstRecurrente() != null) {
            e.setEstRecurrente(req.getEstRecurrente());
        }
        e.setDeviseId(req.getDeviseId());
        if (req.getDateApplication() != null) {
            e.setDateApplication(req.getDateApplication());
        }
        e.setMotif(req.getMotif());
        e.setReferenceDocument(req.getReferenceDocument());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setValidePar(req.getValidePar());
    }

    @Override
    public RetenuePersonnelResponse toResponse(RetenuePersonnel e) {
        RetenuePersonnelResponse r = new RetenuePersonnelResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setEmployeId(e.getEmployeId());
        r.setRubriqueId(e.getRubriqueId());
        r.setPeriodePaieId(e.getPeriodePaieId());
        r.setLibelle(e.getLibelle());
        r.setMontant(e.getMontant());
        r.setTauxBase(e.getTauxBase());
        r.setEstRecurrente(e.getEstRecurrente());
        r.setDeviseId(e.getDeviseId());
        r.setDateApplication(e.getDateApplication());
        r.setMotif(e.getMotif());
        r.setReferenceDocument(e.getReferenceDocument());
        r.setStatut(e.getStatut());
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
    public OptionResponse toOption(RetenuePersonnel e) {
        return new OptionResponse(e.getId(), null, e.getLibelle());
    }

    @Override
    public void applyDefaults(RetenuePersonnel e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateApplication() == null) {
            e.setDateApplication(java.time.LocalDate.now());
        }
    }

    @Override
    public String statutOf(RetenuePersonnel e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(RetenuePersonnel e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "EN_ATTENTE";
    }

    @Override
    public Long entiteOf(RetenuePersonnel e) {
        return e.getEntiteId();
    }
}
