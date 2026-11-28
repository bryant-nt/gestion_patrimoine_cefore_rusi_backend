// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.mapper;

import bi.cefore.rusi.referentiel.dto.request.CompteBancaireRequest;
import bi.cefore.rusi.referentiel.dto.response.CompteBancaireResponse;
import bi.cefore.rusi.referentiel.entity.CompteBancaire;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.shared.util.MasqueUtils;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour comptes bancaires.
 */
@Component
public class CompteBancaireMapper implements EntityMapper<CompteBancaire, CompteBancaireRequest, CompteBancaireResponse> {

    @Override
    public CompteBancaire toEntity(CompteBancaireRequest req) {
        CompteBancaire e = new CompteBancaire();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getBanqueId() != null) {
            e.setBanqueId(req.getBanqueId());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getJournalComptableId() != null) {
            e.setJournalComptableId(req.getJournalComptableId());
        }
        if (req.getCompteComptableId() != null) {
            e.setCompteComptableId(req.getCompteComptableId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getNumeroCompte() != null && !MasqueUtils.estMasque(req.getNumeroCompte())) {
            e.setNumeroCompte(req.getNumeroCompte());
        }
        if (req.getTitulaire() != null) {
            e.setTitulaire(req.getTitulaire());
        }
        if (req.getSoldeInitial() != null) {
            e.setSoldeInitial(req.getSoldeInitial());
        }
        if (req.getDateSoldeInitial() != null) {
            e.setDateSoldeInitial(req.getDateSoldeInitial());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getNumeroMasque() != null) {
            e.setNumeroMasque(req.getNumeroMasque());
        }
        return e;
    }

    @Override
    public void updateEntity(CompteBancaire e, CompteBancaireRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        e.setBanqueId(req.getBanqueId());
        e.setDeviseId(req.getDeviseId());
        e.setJournalComptableId(req.getJournalComptableId());
        e.setCompteComptableId(req.getCompteComptableId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getNumeroCompte() != null && !MasqueUtils.estMasque(req.getNumeroCompte())) {
            e.setNumeroCompte(req.getNumeroCompte());
        }
        e.setTitulaire(req.getTitulaire());
        if (req.getSoldeInitial() != null) {
            e.setSoldeInitial(req.getSoldeInitial());
        }
        e.setDateSoldeInitial(req.getDateSoldeInitial());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setNumeroMasque(req.getNumeroMasque());
    }

    @Override
    public CompteBancaireResponse toResponse(CompteBancaire e) {
        CompteBancaireResponse r = new CompteBancaireResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setBanqueId(e.getBanqueId());
        r.setDeviseId(e.getDeviseId());
        r.setJournalComptableId(e.getJournalComptableId());
        r.setCompteComptableId(e.getCompteComptableId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setNumeroCompte(MasqueUtils.masquer(e.getNumeroCompte()));
        r.setTitulaire(e.getTitulaire());
        r.setSoldeInitial(e.getSoldeInitial());
        r.setDateSoldeInitial(e.getDateSoldeInitial());
        r.setStatut(e.getStatut());
        r.setNumeroMasque(e.getNumeroMasque());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(CompteBancaire e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(CompteBancaire e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getNumeroCompte() == null || e.getNumeroCompte().isBlank()) {
            e.setNumeroCompte(ctx.prochainNumero("comptes_bancaires"));
        }
    }

    @Override
    public String statutOf(CompteBancaire e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(CompteBancaire e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }

    @Override
    public Long entiteOf(CompteBancaire e) {
        return e.getEntiteId();
    }
}
