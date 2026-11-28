// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.mapper;

import bi.cefore.rusi.rh.dto.request.AbsenceRequest;
import bi.cefore.rusi.rh.dto.response.AbsenceResponse;
import bi.cefore.rusi.rh.entity.Absence;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour absences.
 */
@Component
public class AbsenceMapper implements EntityMapper<Absence, AbsenceRequest, AbsenceResponse> {

    @Override
    public Absence toEntity(AbsenceRequest req) {
        Absence e = new Absence();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getTypeAbsenceId() != null) {
            e.setTypeAbsenceId(req.getTypeAbsenceId());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getDureeJours() != null) {
            e.setDureeJours(req.getDureeJours());
        }
        if (req.getDureeHeures() != null) {
            e.setDureeHeures(req.getDureeHeures());
        }
        if (req.getMotif() != null) {
            e.setMotif(req.getMotif());
        }
        if (req.getJustificatif() != null) {
            e.setJustificatif(req.getJustificatif());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getDeclarePar() != null) {
            e.setDeclarePar(req.getDeclarePar());
        }
        if (req.getValidePar() != null) {
            e.setValidePar(req.getValidePar());
        }
        if (req.getDateValidation() != null) {
            e.setDateValidation(req.getDateValidation());
        }
        return e;
    }

    @Override
    public void updateEntity(Absence e, AbsenceRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getTypeAbsenceId() != null) {
            e.setTypeAbsenceId(req.getTypeAbsenceId());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        e.setDureeJours(req.getDureeJours());
        e.setDureeHeures(req.getDureeHeures());
        e.setMotif(req.getMotif());
        e.setJustificatif(req.getJustificatif());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setDeclarePar(req.getDeclarePar());
        e.setValidePar(req.getValidePar());
        e.setDateValidation(req.getDateValidation());
    }

    @Override
    public AbsenceResponse toResponse(Absence e) {
        AbsenceResponse r = new AbsenceResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setEmployeId(e.getEmployeId());
        r.setTypeAbsenceId(e.getTypeAbsenceId());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setDureeJours(e.getDureeJours());
        r.setDureeHeures(e.getDureeHeures());
        r.setMotif(e.getMotif());
        r.setJustificatif(e.getJustificatif());
        r.setStatut(e.getStatut());
        r.setDeclarePar(e.getDeclarePar());
        r.setValidePar(e.getValidePar());
        r.setDateValidation(e.getDateValidation());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(Absence e) {
        return new OptionResponse(e.getId(), null, e.getMotif());
    }

    @Override
    public void applyDefaults(Absence e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateDebut() == null) {
            e.setDateDebut(LocalDateTime.now());
        }
        if (e.getDateFin() == null) {
            e.setDateFin(LocalDateTime.now());
        }
        if (e.getDeclarePar() == null) {
            e.setDeclarePar(ctx.utilisateurId());
        }
    }

    @Override
    public String statutOf(Absence e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(Absence e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "EN_ATTENTE";
    }

    @Override
    public Long entiteOf(Absence e) {
        return e.getEntiteId();
    }
}
