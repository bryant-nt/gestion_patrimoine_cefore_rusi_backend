// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.tresorerie.dto.request.ReleveBancaireRequest;
import bi.cefore.rusi.tresorerie.dto.response.ReleveBancaireResponse;
import bi.cefore.rusi.tresorerie.entity.ReleveBancaire;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour relevés bancaires.
 */
@Component
public class ReleveBancaireMapper implements EntityMapper<ReleveBancaire, ReleveBancaireRequest, ReleveBancaireResponse> {

    @Override
    public ReleveBancaire toEntity(ReleveBancaireRequest req) {
        ReleveBancaire e = new ReleveBancaire();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCompteBancaireId() != null) {
            e.setCompteBancaireId(req.getCompteBancaireId());
        }
        if (req.getNumeroReleve() != null) {
            e.setNumeroReleve(req.getNumeroReleve());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getDateReception() != null) {
            e.setDateReception(req.getDateReception());
        }
        if (req.getSoldeInitial() != null) {
            e.setSoldeInitial(req.getSoldeInitial());
        }
        if (req.getTotalDebits() != null) {
            e.setTotalDebits(req.getTotalDebits());
        }
        if (req.getTotalCredits() != null) {
            e.setTotalCredits(req.getTotalCredits());
        }
        if (req.getSoldeFinal() != null) {
            e.setSoldeFinal(req.getSoldeFinal());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getNomFichier() != null) {
            e.setNomFichier(req.getNomFichier());
        }
        if (req.getEmpreinteFichier() != null) {
            e.setEmpreinteFichier(req.getEmpreinteFichier());
        }
        if (req.getFormatImport() != null) {
            e.setFormatImport(req.getFormatImport());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getImportePar() != null) {
            e.setImportePar(req.getImportePar());
        }
        return e;
    }

    @Override
    public void updateEntity(ReleveBancaire e, ReleveBancaireRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        e.setCompteBancaireId(req.getCompteBancaireId());
        e.setNumeroReleve(req.getNumeroReleve());
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        e.setDateReception(req.getDateReception());
        if (req.getSoldeInitial() != null) {
            e.setSoldeInitial(req.getSoldeInitial());
        }
        if (req.getTotalDebits() != null) {
            e.setTotalDebits(req.getTotalDebits());
        }
        if (req.getTotalCredits() != null) {
            e.setTotalCredits(req.getTotalCredits());
        }
        if (req.getSoldeFinal() != null) {
            e.setSoldeFinal(req.getSoldeFinal());
        }
        e.setDeviseId(req.getDeviseId());
        e.setNomFichier(req.getNomFichier());
        e.setEmpreinteFichier(req.getEmpreinteFichier());
        e.setFormatImport(req.getFormatImport());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setImportePar(req.getImportePar());
    }

    @Override
    public ReleveBancaireResponse toResponse(ReleveBancaire e) {
        ReleveBancaireResponse r = new ReleveBancaireResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCompteBancaireId(e.getCompteBancaireId());
        r.setNumeroReleve(e.getNumeroReleve());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setDateReception(e.getDateReception());
        r.setSoldeInitial(e.getSoldeInitial());
        r.setTotalDebits(e.getTotalDebits());
        r.setTotalCredits(e.getTotalCredits());
        r.setSoldeFinal(e.getSoldeFinal());
        r.setDeviseId(e.getDeviseId());
        r.setNomFichier(e.getNomFichier());
        r.setEmpreinteFichier(e.getEmpreinteFichier());
        r.setFormatImport(e.getFormatImport());
        r.setStatut(e.getStatut());
        r.setImportePar(e.getImportePar());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(ReleveBancaire e) {
        return new OptionResponse(e.getId(), e.getNumeroReleve(), e.getNumeroReleve());
    }

    @Override
    public void applyDefaults(ReleveBancaire e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getImportePar() == null) {
            e.setImportePar(ctx.utilisateurId());
        }
    }

    @Override
    public String statutOf(ReleveBancaire e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(ReleveBancaire e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(ReleveBancaire e) {
        return e.getEntiteId();
    }
}
