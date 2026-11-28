// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.mapper;

import bi.cefore.rusi.paie.dto.request.PrimePersonnelRequest;
import bi.cefore.rusi.paie.dto.response.PrimePersonnelResponse;
import bi.cefore.rusi.paie.entity.PrimePersonnel;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour primes personnel.
 */
@Component
public class PrimePersonnelMapper implements EntityMapper<PrimePersonnel, PrimePersonnelRequest, PrimePersonnelResponse> {

    @Override
    public PrimePersonnel toEntity(PrimePersonnelRequest req) {
        PrimePersonnel e = new PrimePersonnel();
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
        if (req.getTypePrime() != null) {
            e.setTypePrime(req.getTypePrime());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getMontant() != null) {
            e.setMontant(req.getMontant());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getDateAttribution() != null) {
            e.setDateAttribution(req.getDateAttribution());
        }
        if (req.getMotif() != null) {
            e.setMotif(req.getMotif());
        }
        if (req.getReferenceDecision() != null) {
            e.setReferenceDecision(req.getReferenceDecision());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getApprouvePar() != null) {
            e.setApprouvePar(req.getApprouvePar());
        }
        return e;
    }

    @Override
    public void updateEntity(PrimePersonnel e, PrimePersonnelRequest req) {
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
        if (req.getTypePrime() != null) {
            e.setTypePrime(req.getTypePrime());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getMontant() != null) {
            e.setMontant(req.getMontant());
        }
        e.setDeviseId(req.getDeviseId());
        if (req.getDateAttribution() != null) {
            e.setDateAttribution(req.getDateAttribution());
        }
        e.setMotif(req.getMotif());
        e.setReferenceDecision(req.getReferenceDecision());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setApprouvePar(req.getApprouvePar());
    }

    @Override
    public PrimePersonnelResponse toResponse(PrimePersonnel e) {
        PrimePersonnelResponse r = new PrimePersonnelResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setEmployeId(e.getEmployeId());
        r.setRubriqueId(e.getRubriqueId());
        r.setPeriodePaieId(e.getPeriodePaieId());
        r.setTypePrime(e.getTypePrime());
        r.setLibelle(e.getLibelle());
        r.setMontant(e.getMontant());
        r.setDeviseId(e.getDeviseId());
        r.setDateAttribution(e.getDateAttribution());
        r.setMotif(e.getMotif());
        r.setReferenceDecision(e.getReferenceDecision());
        r.setStatut(e.getStatut());
        r.setApprouvePar(e.getApprouvePar());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(PrimePersonnel e) {
        return new OptionResponse(e.getId(), null, e.getLibelle());
    }

    @Override
    public void applyDefaults(PrimePersonnel e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateAttribution() == null) {
            e.setDateAttribution(java.time.LocalDate.now());
        }
    }

    @Override
    public String statutOf(PrimePersonnel e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(PrimePersonnel e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "PROPOSEE";
    }

    @Override
    public Long entiteOf(PrimePersonnel e) {
        return e.getEntiteId();
    }
}
