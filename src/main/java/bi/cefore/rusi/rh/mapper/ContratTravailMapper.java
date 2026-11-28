// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.mapper;

import bi.cefore.rusi.rh.dto.request.ContratTravailRequest;
import bi.cefore.rusi.rh.dto.response.ContratTravailResponse;
import bi.cefore.rusi.rh.entity.ContratTravail;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour contrats travail.
 */
@Component
public class ContratTravailMapper implements EntityMapper<ContratTravail, ContratTravailRequest, ContratTravailResponse> {

    @Override
    public ContratTravail toEntity(ContratTravailRequest req) {
        ContratTravail e = new ContratTravail();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getTypeContratId() != null) {
            e.setTypeContratId(req.getTypeContratId());
        }
        if (req.getNumeroContrat() != null) {
            e.setNumeroContrat(req.getNumeroContrat());
        }
        if (req.getDateSignature() != null) {
            e.setDateSignature(req.getDateSignature());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getDureeMois() != null) {
            e.setDureeMois(req.getDureeMois());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getObjetContrat() != null) {
            e.setObjetContrat(req.getObjetContrat());
        }
        if (req.getLieuTravail() != null) {
            e.setLieuTravail(req.getLieuTravail());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getFichierContrat() != null) {
            e.setFichierContrat(req.getFichierContrat());
        }
        if (req.getSigneParEmployeur() != null) {
            e.setSigneParEmployeur(req.getSigneParEmployeur());
        }
        if (req.getSigneParEmploye() != null) {
            e.setSigneParEmploye(req.getSigneParEmploye());
        }
        if (req.getCreePar() != null) {
            e.setCreePar(req.getCreePar());
        }
        if (req.getApprouvePar() != null) {
            e.setApprouvePar(req.getApprouvePar());
        }
        if (req.getDateApprobation() != null) {
            e.setDateApprobation(req.getDateApprobation());
        }
        return e;
    }

    @Override
    public void updateEntity(ContratTravail e, ContratTravailRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getTypeContratId() != null) {
            e.setTypeContratId(req.getTypeContratId());
        }
        if (req.getNumeroContrat() != null) {
            e.setNumeroContrat(req.getNumeroContrat());
        }
        e.setDateSignature(req.getDateSignature());
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        e.setDateFin(req.getDateFin());
        e.setDureeMois(req.getDureeMois());
        e.setDeviseId(req.getDeviseId());
        e.setObjetContrat(req.getObjetContrat());
        e.setLieuTravail(req.getLieuTravail());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setFichierContrat(req.getFichierContrat());
        if (req.getSigneParEmployeur() != null) {
            e.setSigneParEmployeur(req.getSigneParEmployeur());
        }
        if (req.getSigneParEmploye() != null) {
            e.setSigneParEmploye(req.getSigneParEmploye());
        }
        e.setCreePar(req.getCreePar());
        e.setApprouvePar(req.getApprouvePar());
        e.setDateApprobation(req.getDateApprobation());
    }

    @Override
    public ContratTravailResponse toResponse(ContratTravail e) {
        ContratTravailResponse r = new ContratTravailResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setEmployeId(e.getEmployeId());
        r.setTypeContratId(e.getTypeContratId());
        r.setNumeroContrat(e.getNumeroContrat());
        r.setDateSignature(e.getDateSignature());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setDureeMois(e.getDureeMois());
        r.setDeviseId(e.getDeviseId());
        r.setObjetContrat(e.getObjetContrat());
        r.setLieuTravail(e.getLieuTravail());
        r.setStatut(e.getStatut());
        r.setFichierContrat(e.getFichierContrat());
        r.setSigneParEmployeur(e.getSigneParEmployeur());
        r.setSigneParEmploye(e.getSigneParEmploye());
        r.setCreePar(e.getCreePar());
        r.setApprouvePar(e.getApprouvePar());
        r.setDateApprobation(e.getDateApprobation());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(ContratTravail e) {
        return new OptionResponse(e.getId(), e.getNumeroContrat(), e.getNumeroContrat());
    }

    @Override
    public void applyDefaults(ContratTravail e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getCreePar() == null) {
            e.setCreePar(ctx.utilisateurId());
        }
        if (e.getNumeroContrat() == null || e.getNumeroContrat().isBlank()) {
            e.setNumeroContrat(ctx.prochainNumero("contrats_travail"));
        }
    }

    @Override
    public String statutOf(ContratTravail e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(ContratTravail e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(ContratTravail e) {
        return e.getEntiteId();
    }
}
