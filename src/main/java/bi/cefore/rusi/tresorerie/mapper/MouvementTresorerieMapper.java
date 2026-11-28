// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.tresorerie.dto.request.MouvementTresorerieRequest;
import bi.cefore.rusi.tresorerie.dto.response.MouvementTresorerieResponse;
import bi.cefore.rusi.tresorerie.entity.MouvementTresorerie;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour mouvements trésorerie.
 */
@Component
public class MouvementTresorerieMapper implements EntityMapper<MouvementTresorerie, MouvementTresorerieRequest, MouvementTresorerieResponse> {

    @Override
    public MouvementTresorerie toEntity(MouvementTresorerieRequest req) {
        MouvementTresorerie e = new MouvementTresorerie();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCompteBancaireId() != null) {
            e.setCompteBancaireId(req.getCompteBancaireId());
        }
        if (req.getCaisseId() != null) {
            e.setCaisseId(req.getCaisseId());
        }
        if (req.getPaiementId() != null) {
            e.setPaiementId(req.getPaiementId());
        }
        if (req.getTypeMouvement() != null) {
            e.setTypeMouvement(req.getTypeMouvement());
        }
        if (req.getSens() != null) {
            e.setSens(req.getSens());
        }
        if (req.getDateMouvement() != null) {
            e.setDateMouvement(req.getDateMouvement());
        }
        if (req.getMontant() != null) {
            e.setMontant(req.getMontant());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getReference() != null) {
            e.setReference(req.getReference());
        }
        if (req.getSoldeApres() != null) {
            e.setSoldeApres(req.getSoldeApres());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getPieceComptableId() != null) {
            e.setPieceComptableId(req.getPieceComptableId());
        }
        return e;
    }

    @Override
    public void updateEntity(MouvementTresorerie e, MouvementTresorerieRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        e.setCompteBancaireId(req.getCompteBancaireId());
        e.setCaisseId(req.getCaisseId());
        e.setPaiementId(req.getPaiementId());
        if (req.getTypeMouvement() != null) {
            e.setTypeMouvement(req.getTypeMouvement());
        }
        if (req.getSens() != null) {
            e.setSens(req.getSens());
        }
        if (req.getDateMouvement() != null) {
            e.setDateMouvement(req.getDateMouvement());
        }
        if (req.getMontant() != null) {
            e.setMontant(req.getMontant());
        }
        e.setDeviseId(req.getDeviseId());
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setReference(req.getReference());
        e.setSoldeApres(req.getSoldeApres());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setPieceComptableId(req.getPieceComptableId());
    }

    @Override
    public MouvementTresorerieResponse toResponse(MouvementTresorerie e) {
        MouvementTresorerieResponse r = new MouvementTresorerieResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCompteBancaireId(e.getCompteBancaireId());
        r.setCaisseId(e.getCaisseId());
        r.setPaiementId(e.getPaiementId());
        r.setTypeMouvement(e.getTypeMouvement());
        r.setSens(e.getSens());
        r.setDateMouvement(e.getDateMouvement());
        r.setMontant(e.getMontant());
        r.setDeviseId(e.getDeviseId());
        r.setLibelle(e.getLibelle());
        r.setReference(e.getReference());
        r.setSoldeApres(e.getSoldeApres());
        r.setStatut(e.getStatut());
        r.setPieceComptableId(e.getPieceComptableId());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(MouvementTresorerie e) {
        return new OptionResponse(e.getId(), e.getReference(), e.getLibelle());
    }

    @Override
    public void applyDefaults(MouvementTresorerie e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateMouvement() == null) {
            e.setDateMouvement(LocalDateTime.now());
        }
    }

    @Override
    public String statutOf(MouvementTresorerie e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(MouvementTresorerie e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }

    @Override
    public Long entiteOf(MouvementTresorerie e) {
        return e.getEntiteId();
    }
}
