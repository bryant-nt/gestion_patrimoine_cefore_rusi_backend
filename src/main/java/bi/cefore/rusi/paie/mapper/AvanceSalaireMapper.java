// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.mapper;

import bi.cefore.rusi.paie.dto.request.AvanceSalaireRequest;
import bi.cefore.rusi.paie.dto.response.AvanceSalaireResponse;
import bi.cefore.rusi.paie.entity.AvanceSalaire;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour avances salaire.
 */
@Component
public class AvanceSalaireMapper implements EntityMapper<AvanceSalaire, AvanceSalaireRequest, AvanceSalaireResponse> {

    @Override
    public AvanceSalaire toEntity(AvanceSalaireRequest req) {
        AvanceSalaire e = new AvanceSalaire();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getNumeroAvance() != null) {
            e.setNumeroAvance(req.getNumeroAvance());
        }
        if (req.getDateDemande() != null) {
            e.setDateDemande(req.getDateDemande());
        }
        if (req.getMontantDemande() != null) {
            e.setMontantDemande(req.getMontantDemande());
        }
        if (req.getMontantAccorde() != null) {
            e.setMontantAccorde(req.getMontantAccorde());
        }
        if (req.getMontantRembourse() != null) {
            e.setMontantRembourse(req.getMontantRembourse());
        }
        if (req.getMontantRestant() != null) {
            e.setMontantRestant(req.getMontantRestant());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getMotif() != null) {
            e.setMotif(req.getMotif());
        }
        if (req.getNombreEcheances() != null) {
            e.setNombreEcheances(req.getNombreEcheances());
        }
        if (req.getPeriodeDebutRemboursementId() != null) {
            e.setPeriodeDebutRemboursementId(req.getPeriodeDebutRemboursementId());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getApprouvePar() != null) {
            e.setApprouvePar(req.getApprouvePar());
        }
        if (req.getDateDecaissement() != null) {
            e.setDateDecaissement(req.getDateDecaissement());
        }
        return e;
    }

    @Override
    public void updateEntity(AvanceSalaire e, AvanceSalaireRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getNumeroAvance() != null) {
            e.setNumeroAvance(req.getNumeroAvance());
        }
        if (req.getDateDemande() != null) {
            e.setDateDemande(req.getDateDemande());
        }
        if (req.getMontantDemande() != null) {
            e.setMontantDemande(req.getMontantDemande());
        }
        e.setMontantAccorde(req.getMontantAccorde());
        if (req.getMontantRembourse() != null) {
            e.setMontantRembourse(req.getMontantRembourse());
        }
        e.setMontantRestant(req.getMontantRestant());
        e.setDeviseId(req.getDeviseId());
        e.setMotif(req.getMotif());
        e.setNombreEcheances(req.getNombreEcheances());
        e.setPeriodeDebutRemboursementId(req.getPeriodeDebutRemboursementId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setApprouvePar(req.getApprouvePar());
        e.setDateDecaissement(req.getDateDecaissement());
    }

    @Override
    public AvanceSalaireResponse toResponse(AvanceSalaire e) {
        AvanceSalaireResponse r = new AvanceSalaireResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setEmployeId(e.getEmployeId());
        r.setNumeroAvance(e.getNumeroAvance());
        r.setDateDemande(e.getDateDemande());
        r.setMontantDemande(e.getMontantDemande());
        r.setMontantAccorde(e.getMontantAccorde());
        r.setMontantRembourse(e.getMontantRembourse());
        r.setMontantRestant(e.getMontantRestant());
        r.setDeviseId(e.getDeviseId());
        r.setMotif(e.getMotif());
        r.setNombreEcheances(e.getNombreEcheances());
        r.setPeriodeDebutRemboursementId(e.getPeriodeDebutRemboursementId());
        r.setStatut(e.getStatut());
        r.setApprouvePar(e.getApprouvePar());
        r.setDateDecaissement(e.getDateDecaissement());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(AvanceSalaire e) {
        return new OptionResponse(e.getId(), e.getNumeroAvance(), e.getNumeroAvance());
    }

    @Override
    public void applyDefaults(AvanceSalaire e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateDemande() == null) {
            e.setDateDemande(java.time.LocalDate.now());
        }
        if (e.getNumeroAvance() == null || e.getNumeroAvance().isBlank()) {
            e.setNumeroAvance(ctx.prochainNumero("avances_salaire"));
        }
    }

    @Override
    public String statutOf(AvanceSalaire e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(AvanceSalaire e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "DEMANDEE";
    }

    @Override
    public Long entiteOf(AvanceSalaire e) {
        return e.getEntiteId();
    }
}
