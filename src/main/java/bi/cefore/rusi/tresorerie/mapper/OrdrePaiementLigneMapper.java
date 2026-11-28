// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.tresorerie.dto.request.OrdrePaiementLigneRequest;
import bi.cefore.rusi.tresorerie.dto.response.OrdrePaiementLigneResponse;
import bi.cefore.rusi.tresorerie.entity.OrdrePaiementLigne;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour ordres paiement lignes.
 */
@Component
public class OrdrePaiementLigneMapper implements EntityMapper<OrdrePaiementLigne, OrdrePaiementLigneRequest, OrdrePaiementLigneResponse> {

    @Override
    public OrdrePaiementLigne toEntity(OrdrePaiementLigneRequest req) {
        OrdrePaiementLigne e = new OrdrePaiementLigne();
        if (req.getOrdrePaiementId() != null) {
            e.setOrdrePaiementId(req.getOrdrePaiementId());
        }
        if (req.getTiersId() != null) {
            e.setTiersId(req.getTiersId());
        }
        if (req.getLigneBudgetaireId() != null) {
            e.setLigneBudgetaireId(req.getLigneBudgetaireId());
        }
        if (req.getCompteComptableId() != null) {
            e.setCompteComptableId(req.getCompteComptableId());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getMontant() != null) {
            e.setMontant(req.getMontant());
        }
        if (req.getReference() != null) {
            e.setReference(req.getReference());
        }
        if (req.getOrdreLigne() != null) {
            e.setOrdreLigne(req.getOrdreLigne());
        }
        return e;
    }

    @Override
    public void updateEntity(OrdrePaiementLigne e, OrdrePaiementLigneRequest req) {
        e.setOrdrePaiementId(req.getOrdrePaiementId());
        e.setTiersId(req.getTiersId());
        e.setLigneBudgetaireId(req.getLigneBudgetaireId());
        e.setCompteComptableId(req.getCompteComptableId());
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getMontant() != null) {
            e.setMontant(req.getMontant());
        }
        e.setReference(req.getReference());
        if (req.getOrdreLigne() != null) {
            e.setOrdreLigne(req.getOrdreLigne());
        }
    }

    @Override
    public OrdrePaiementLigneResponse toResponse(OrdrePaiementLigne e) {
        OrdrePaiementLigneResponse r = new OrdrePaiementLigneResponse();
        r.setId(e.getId());
        r.setOrdrePaiementId(e.getOrdrePaiementId());
        r.setTiersId(e.getTiersId());
        r.setLigneBudgetaireId(e.getLigneBudgetaireId());
        r.setCompteComptableId(e.getCompteComptableId());
        r.setLibelle(e.getLibelle());
        r.setMontant(e.getMontant());
        r.setReference(e.getReference());
        r.setOrdreLigne(e.getOrdreLigne());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(OrdrePaiementLigne e) {
        return new OptionResponse(e.getId(), e.getReference(), e.getLibelle());
    }

    @Override
    public void applyDefaults(OrdrePaiementLigne e, AutoFillContext ctx) {

    }
}
