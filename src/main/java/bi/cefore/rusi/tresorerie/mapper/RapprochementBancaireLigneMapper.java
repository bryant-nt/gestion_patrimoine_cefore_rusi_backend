// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.tresorerie.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.tresorerie.dto.request.RapprochementBancaireLigneRequest;
import bi.cefore.rusi.tresorerie.dto.response.RapprochementBancaireLigneResponse;
import bi.cefore.rusi.tresorerie.entity.RapprochementBancaireLigne;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour rapprochements bancaires lignes.
 */
@Component
public class RapprochementBancaireLigneMapper implements EntityMapper<RapprochementBancaireLigne, RapprochementBancaireLigneRequest, RapprochementBancaireLigneResponse> {

    @Override
    public RapprochementBancaireLigne toEntity(RapprochementBancaireLigneRequest req) {
        RapprochementBancaireLigne e = new RapprochementBancaireLigne();
        if (req.getRapprochementBancaireId() != null) {
            e.setRapprochementBancaireId(req.getRapprochementBancaireId());
        }
        if (req.getOperationBancaireId() != null) {
            e.setOperationBancaireId(req.getOperationBancaireId());
        }
        if (req.getReleveBancaireLigneId() != null) {
            e.setReleveBancaireLigneId(req.getReleveBancaireLigneId());
        }
        if (req.getMontantRapproche() != null) {
            e.setMontantRapproche(req.getMontantRapproche());
        }
        if (req.getTypeCorrespondance() != null) {
            e.setTypeCorrespondance(req.getTypeCorrespondance());
        }
        if (req.getEcart() != null) {
            e.setEcart(req.getEcart());
        }
        if (req.getMotifEcart() != null) {
            e.setMotifEcart(req.getMotifEcart());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(RapprochementBancaireLigne e, RapprochementBancaireLigneRequest req) {
        e.setRapprochementBancaireId(req.getRapprochementBancaireId());
        e.setOperationBancaireId(req.getOperationBancaireId());
        e.setReleveBancaireLigneId(req.getReleveBancaireLigneId());
        if (req.getMontantRapproche() != null) {
            e.setMontantRapproche(req.getMontantRapproche());
        }
        if (req.getTypeCorrespondance() != null) {
            e.setTypeCorrespondance(req.getTypeCorrespondance());
        }
        if (req.getEcart() != null) {
            e.setEcart(req.getEcart());
        }
        e.setMotifEcart(req.getMotifEcart());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public RapprochementBancaireLigneResponse toResponse(RapprochementBancaireLigne e) {
        RapprochementBancaireLigneResponse r = new RapprochementBancaireLigneResponse();
        r.setId(e.getId());
        r.setRapprochementBancaireId(e.getRapprochementBancaireId());
        r.setOperationBancaireId(e.getOperationBancaireId());
        r.setReleveBancaireLigneId(e.getReleveBancaireLigneId());
        r.setMontantRapproche(e.getMontantRapproche());
        r.setTypeCorrespondance(e.getTypeCorrespondance());
        r.setEcart(e.getEcart());
        r.setMotifEcart(e.getMotifEcart());
        r.setStatut(e.getStatut());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(RapprochementBancaireLigne e) {
        return new OptionResponse(e.getId(), null, e.getTypeCorrespondance());
    }

    @Override
    public void applyDefaults(RapprochementBancaireLigne e, AutoFillContext ctx) {

    }

    @Override
    public String statutOf(RapprochementBancaireLigne e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(RapprochementBancaireLigne e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }
}
