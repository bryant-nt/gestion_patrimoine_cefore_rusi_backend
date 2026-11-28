// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.mapper;

import bi.cefore.rusi.comptabilite.dto.request.CompteComptableRequest;
import bi.cefore.rusi.comptabilite.dto.response.CompteComptableResponse;
import bi.cefore.rusi.comptabilite.entity.CompteComptable;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour comptes comptables.
 */
@Component
public class CompteComptableMapper implements EntityMapper<CompteComptable, CompteComptableRequest, CompteComptableResponse> {

    @Override
    public CompteComptable toEntity(CompteComptableRequest req) {
        CompteComptable e = new CompteComptable();
        if (req.getPlanComptableId() != null) {
            e.setPlanComptableId(req.getPlanComptableId());
        }
        if (req.getCompteParentId() != null) {
            e.setCompteParentId(req.getCompteParentId());
        }
        if (req.getNumeroCompte() != null) {
            e.setNumeroCompte(req.getNumeroCompte());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getClasse() != null) {
            e.setClasse(req.getClasse());
        }
        if (req.getTypeCompte() != null) {
            e.setTypeCompte(req.getTypeCompte());
        }
        if (req.getNatureSolde() != null) {
            e.setNatureSolde(req.getNatureSolde());
        }
        if (req.getAccepteEcriture() != null) {
            e.setAccepteEcriture(req.getAccepteEcriture());
        }
        if (req.getExigeTiers() != null) {
            e.setExigeTiers(req.getExigeTiers());
        }
        if (req.getExigeAnalytique() != null) {
            e.setExigeAnalytique(req.getExigeAnalytique());
        }
        if (req.getEstCollectif() != null) {
            e.setEstCollectif(req.getEstCollectif());
        }
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
        return e;
    }

    @Override
    public void updateEntity(CompteComptable e, CompteComptableRequest req) {
        e.setPlanComptableId(req.getPlanComptableId());
        e.setCompteParentId(req.getCompteParentId());
        if (req.getNumeroCompte() != null) {
            e.setNumeroCompte(req.getNumeroCompte());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getClasse() != null) {
            e.setClasse(req.getClasse());
        }
        if (req.getTypeCompte() != null) {
            e.setTypeCompte(req.getTypeCompte());
        }
        e.setNatureSolde(req.getNatureSolde());
        if (req.getAccepteEcriture() != null) {
            e.setAccepteEcriture(req.getAccepteEcriture());
        }
        if (req.getExigeTiers() != null) {
            e.setExigeTiers(req.getExigeTiers());
        }
        if (req.getExigeAnalytique() != null) {
            e.setExigeAnalytique(req.getExigeAnalytique());
        }
        if (req.getEstCollectif() != null) {
            e.setEstCollectif(req.getEstCollectif());
        }
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
    }

    @Override
    public CompteComptableResponse toResponse(CompteComptable e) {
        CompteComptableResponse r = new CompteComptableResponse();
        r.setId(e.getId());
        r.setPlanComptableId(e.getPlanComptableId());
        r.setCompteParentId(e.getCompteParentId());
        r.setNumeroCompte(e.getNumeroCompte());
        r.setLibelle(e.getLibelle());
        r.setClasse(e.getClasse());
        r.setTypeCompte(e.getTypeCompte());
        r.setNatureSolde(e.getNatureSolde());
        r.setAccepteEcriture(e.getAccepteEcriture());
        r.setExigeTiers(e.getExigeTiers());
        r.setExigeAnalytique(e.getExigeAnalytique());
        r.setEstCollectif(e.getEstCollectif());
        r.setEstActif(e.getEstActif());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(CompteComptable e) {
        return new OptionResponse(e.getId(), e.getNumeroCompte(), e.getLibelle());
    }

    @Override
    public void applyDefaults(CompteComptable e, AutoFillContext ctx) {
        if (e.getNumeroCompte() == null || e.getNumeroCompte().isBlank()) {
            e.setNumeroCompte(ctx.prochainNumero("comptes_comptables"));
        }
    }
}
