// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.paie.mapper;

import bi.cefore.rusi.paie.dto.request.PretPersonnelRequest;
import bi.cefore.rusi.paie.dto.response.PretPersonnelResponse;
import bi.cefore.rusi.paie.entity.PretPersonnel;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour prêts personnel.
 */
@Component
public class PretPersonnelMapper implements EntityMapper<PretPersonnel, PretPersonnelRequest, PretPersonnelResponse> {

    @Override
    public PretPersonnel toEntity(PretPersonnelRequest req) {
        PretPersonnel e = new PretPersonnel();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getNumeroPret() != null) {
            e.setNumeroPret(req.getNumeroPret());
        }
        if (req.getDateDemande() != null) {
            e.setDateDemande(req.getDateDemande());
        }
        if (req.getDateAccord() != null) {
            e.setDateAccord(req.getDateAccord());
        }
        if (req.getMontantDemande() != null) {
            e.setMontantDemande(req.getMontantDemande());
        }
        if (req.getMontantAccorde() != null) {
            e.setMontantAccorde(req.getMontantAccorde());
        }
        if (req.getTauxInteret() != null) {
            e.setTauxInteret(req.getTauxInteret());
        }
        if (req.getMontantInterets() != null) {
            e.setMontantInterets(req.getMontantInterets());
        }
        if (req.getMontantTotal() != null) {
            e.setMontantTotal(req.getMontantTotal());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getNombreEcheances() != null) {
            e.setNombreEcheances(req.getNombreEcheances());
        }
        if (req.getDatePremiereEcheance() != null) {
            e.setDatePremiereEcheance(req.getDatePremiereEcheance());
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
    public void updateEntity(PretPersonnel e, PretPersonnelRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getNumeroPret() != null) {
            e.setNumeroPret(req.getNumeroPret());
        }
        if (req.getDateDemande() != null) {
            e.setDateDemande(req.getDateDemande());
        }
        e.setDateAccord(req.getDateAccord());
        if (req.getMontantDemande() != null) {
            e.setMontantDemande(req.getMontantDemande());
        }
        e.setMontantAccorde(req.getMontantAccorde());
        if (req.getTauxInteret() != null) {
            e.setTauxInteret(req.getTauxInteret());
        }
        if (req.getMontantInterets() != null) {
            e.setMontantInterets(req.getMontantInterets());
        }
        e.setMontantTotal(req.getMontantTotal());
        e.setDeviseId(req.getDeviseId());
        if (req.getNombreEcheances() != null) {
            e.setNombreEcheances(req.getNombreEcheances());
        }
        e.setDatePremiereEcheance(req.getDatePremiereEcheance());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setApprouvePar(req.getApprouvePar());
    }

    @Override
    public PretPersonnelResponse toResponse(PretPersonnel e) {
        PretPersonnelResponse r = new PretPersonnelResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setEmployeId(e.getEmployeId());
        r.setNumeroPret(e.getNumeroPret());
        r.setDateDemande(e.getDateDemande());
        r.setDateAccord(e.getDateAccord());
        r.setMontantDemande(e.getMontantDemande());
        r.setMontantAccorde(e.getMontantAccorde());
        r.setTauxInteret(e.getTauxInteret());
        r.setMontantInterets(e.getMontantInterets());
        r.setMontantTotal(e.getMontantTotal());
        r.setDeviseId(e.getDeviseId());
        r.setNombreEcheances(e.getNombreEcheances());
        r.setDatePremiereEcheance(e.getDatePremiereEcheance());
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
    public OptionResponse toOption(PretPersonnel e) {
        return new OptionResponse(e.getId(), e.getNumeroPret(), e.getNumeroPret());
    }

    @Override
    public void applyDefaults(PretPersonnel e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateDemande() == null) {
            e.setDateDemande(java.time.LocalDate.now());
        }
        if (e.getNumeroPret() == null || e.getNumeroPret().isBlank()) {
            e.setNumeroPret(ctx.prochainNumero("prets_personnel"));
        }
    }

    @Override
    public String statutOf(PretPersonnel e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(PretPersonnel e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "DEMANDE";
    }

    @Override
    public Long entiteOf(PretPersonnel e) {
        return e.getEntiteId();
    }
}
