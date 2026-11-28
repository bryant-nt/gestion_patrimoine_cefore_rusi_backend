// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.mapper;

import bi.cefore.rusi.rh.dto.request.DemandeCongeRequest;
import bi.cefore.rusi.rh.dto.response.DemandeCongeResponse;
import bi.cefore.rusi.rh.entity.DemandeConge;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour demandes congés.
 */
@Component
public class DemandeCongeMapper implements EntityMapper<DemandeConge, DemandeCongeRequest, DemandeCongeResponse> {

    @Override
    public DemandeConge toEntity(DemandeCongeRequest req) {
        DemandeConge e = new DemandeConge();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        if (req.getCongeId() != null) {
            e.setCongeId(req.getCongeId());
        }
        if (req.getNumeroDemande() != null) {
            e.setNumeroDemande(req.getNumeroDemande());
        }
        if (req.getTypeConge() != null) {
            e.setTypeConge(req.getTypeConge());
        }
        if (req.getDateDemande() != null) {
            e.setDateDemande(req.getDateDemande());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getNombreJours() != null) {
            e.setNombreJours(req.getNombreJours());
        }
        if (req.getMotif() != null) {
            e.setMotif(req.getMotif());
        }
        if (req.getAdressePendantConge() != null) {
            e.setAdressePendantConge(req.getAdressePendantConge());
        }
        if (req.getTelephoneContact() != null) {
            e.setTelephoneContact(req.getTelephoneContact());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getSoumisLe() != null) {
            e.setSoumisLe(req.getSoumisLe());
        }
        if (req.getApprouvePar() != null) {
            e.setApprouvePar(req.getApprouvePar());
        }
        if (req.getDateApprobation() != null) {
            e.setDateApprobation(req.getDateApprobation());
        }
        if (req.getMotifRejet() != null) {
            e.setMotifRejet(req.getMotifRejet());
        }
        return e;
    }

    @Override
    public void updateEntity(DemandeConge e, DemandeCongeRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getEmployeId() != null) {
            e.setEmployeId(req.getEmployeId());
        }
        e.setCongeId(req.getCongeId());
        if (req.getNumeroDemande() != null) {
            e.setNumeroDemande(req.getNumeroDemande());
        }
        if (req.getTypeConge() != null) {
            e.setTypeConge(req.getTypeConge());
        }
        if (req.getDateDemande() != null) {
            e.setDateDemande(req.getDateDemande());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getNombreJours() != null) {
            e.setNombreJours(req.getNombreJours());
        }
        e.setMotif(req.getMotif());
        e.setAdressePendantConge(req.getAdressePendantConge());
        e.setTelephoneContact(req.getTelephoneContact());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setSoumisLe(req.getSoumisLe());
        e.setApprouvePar(req.getApprouvePar());
        e.setDateApprobation(req.getDateApprobation());
        e.setMotifRejet(req.getMotifRejet());
    }

    @Override
    public DemandeCongeResponse toResponse(DemandeConge e) {
        DemandeCongeResponse r = new DemandeCongeResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setEmployeId(e.getEmployeId());
        r.setCongeId(e.getCongeId());
        r.setNumeroDemande(e.getNumeroDemande());
        r.setTypeConge(e.getTypeConge());
        r.setDateDemande(e.getDateDemande());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setNombreJours(e.getNombreJours());
        r.setMotif(e.getMotif());
        r.setAdressePendantConge(e.getAdressePendantConge());
        r.setTelephoneContact(e.getTelephoneContact());
        r.setStatut(e.getStatut());
        r.setSoumisLe(e.getSoumisLe());
        r.setApprouvePar(e.getApprouvePar());
        r.setDateApprobation(e.getDateApprobation());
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
    public OptionResponse toOption(DemandeConge e) {
        return new OptionResponse(e.getId(), e.getNumeroDemande(), e.getNumeroDemande());
    }

    @Override
    public void applyDefaults(DemandeConge e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateDemande() == null) {
            e.setDateDemande(java.time.LocalDate.now());
        }
        if (e.getNumeroDemande() == null || e.getNumeroDemande().isBlank()) {
            e.setNumeroDemande(ctx.prochainNumero("demandes_conges"));
        }
    }

    @Override
    public String statutOf(DemandeConge e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(DemandeConge e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(DemandeConge e) {
        return e.getEntiteId();
    }
}
