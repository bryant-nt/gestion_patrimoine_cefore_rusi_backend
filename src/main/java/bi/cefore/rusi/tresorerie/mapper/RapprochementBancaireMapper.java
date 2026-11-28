// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.tresorerie.dto.request.RapprochementBancaireRequest;
import bi.cefore.rusi.tresorerie.dto.response.RapprochementBancaireResponse;
import bi.cefore.rusi.tresorerie.entity.RapprochementBancaire;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour rapprochements bancaires.
 */
@Component
public class RapprochementBancaireMapper implements EntityMapper<RapprochementBancaire, RapprochementBancaireRequest, RapprochementBancaireResponse> {

    @Override
    public RapprochementBancaire toEntity(RapprochementBancaireRequest req) {
        RapprochementBancaire e = new RapprochementBancaire();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCompteBancaireId() != null) {
            e.setCompteBancaireId(req.getCompteBancaireId());
        }
        if (req.getReleveBancaireId() != null) {
            e.setReleveBancaireId(req.getReleveBancaireId());
        }
        if (req.getNumeroRapprochement() != null) {
            e.setNumeroRapprochement(req.getNumeroRapprochement());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getDateRapprochement() != null) {
            e.setDateRapprochement(req.getDateRapprochement());
        }
        if (req.getSoldeComptable() != null) {
            e.setSoldeComptable(req.getSoldeComptable());
        }
        if (req.getSoldeBancaire() != null) {
            e.setSoldeBancaire(req.getSoldeBancaire());
        }
        if (req.getEcart() != null) {
            e.setEcart(req.getEcart());
        }
        if (req.getTypeRapprochement() != null) {
            e.setTypeRapprochement(req.getTypeRapprochement());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getRapprochePar() != null) {
            e.setRapprochePar(req.getRapprochePar());
        }
        if (req.getValidePar() != null) {
            e.setValidePar(req.getValidePar());
        }
        if (req.getObservations() != null) {
            e.setObservations(req.getObservations());
        }
        return e;
    }

    @Override
    public void updateEntity(RapprochementBancaire e, RapprochementBancaireRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        e.setCompteBancaireId(req.getCompteBancaireId());
        e.setReleveBancaireId(req.getReleveBancaireId());
        if (req.getNumeroRapprochement() != null) {
            e.setNumeroRapprochement(req.getNumeroRapprochement());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getDateRapprochement() != null) {
            e.setDateRapprochement(req.getDateRapprochement());
        }
        if (req.getSoldeComptable() != null) {
            e.setSoldeComptable(req.getSoldeComptable());
        }
        if (req.getSoldeBancaire() != null) {
            e.setSoldeBancaire(req.getSoldeBancaire());
        }
        if (req.getEcart() != null) {
            e.setEcart(req.getEcart());
        }
        if (req.getTypeRapprochement() != null) {
            e.setTypeRapprochement(req.getTypeRapprochement());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setRapprochePar(req.getRapprochePar());
        e.setValidePar(req.getValidePar());
        e.setObservations(req.getObservations());
    }

    @Override
    public RapprochementBancaireResponse toResponse(RapprochementBancaire e) {
        RapprochementBancaireResponse r = new RapprochementBancaireResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCompteBancaireId(e.getCompteBancaireId());
        r.setReleveBancaireId(e.getReleveBancaireId());
        r.setNumeroRapprochement(e.getNumeroRapprochement());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setDateRapprochement(e.getDateRapprochement());
        r.setSoldeComptable(e.getSoldeComptable());
        r.setSoldeBancaire(e.getSoldeBancaire());
        r.setEcart(e.getEcart());
        r.setTypeRapprochement(e.getTypeRapprochement());
        r.setStatut(e.getStatut());
        r.setRapprochePar(e.getRapprochePar());
        r.setValidePar(e.getValidePar());
        r.setObservations(e.getObservations());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(RapprochementBancaire e) {
        return new OptionResponse(e.getId(), e.getNumeroRapprochement(), e.getNumeroRapprochement());
    }

    @Override
    public void applyDefaults(RapprochementBancaire e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateRapprochement() == null) {
            e.setDateRapprochement(LocalDateTime.now());
        }
        if (e.getRapprochePar() == null) {
            e.setRapprochePar(ctx.utilisateurId());
        }
        if (e.getNumeroRapprochement() == null || e.getNumeroRapprochement().isBlank()) {
            e.setNumeroRapprochement(ctx.prochainNumero("rapprochements_bancaires"));
        }
    }

    @Override
    public String statutOf(RapprochementBancaire e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(RapprochementBancaire e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(RapprochementBancaire e) {
        return e.getEntiteId();
    }
}
