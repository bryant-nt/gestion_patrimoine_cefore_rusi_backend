// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.workflow.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.workflow.dto.request.HistoriqueStatutRequest;
import bi.cefore.rusi.workflow.dto.response.HistoriqueStatutResponse;
import bi.cefore.rusi.workflow.entity.HistoriqueStatut;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour historique statuts.
 */
@Component
public class HistoriqueStatutMapper implements EntityMapper<HistoriqueStatut, HistoriqueStatutRequest, HistoriqueStatutResponse> {

    @Override
    public HistoriqueStatut toEntity(HistoriqueStatutRequest req) {
        HistoriqueStatut e = new HistoriqueStatut();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getModuleSource() != null) {
            e.setModuleSource(req.getModuleSource());
        }
        if (req.getTableSource() != null) {
            e.setTableSource(req.getTableSource());
        }
        if (req.getEnregistrementId() != null) {
            e.setEnregistrementId(req.getEnregistrementId());
        }
        if (req.getAncienStatut() != null) {
            e.setAncienStatut(req.getAncienStatut());
        }
        if (req.getNouveauStatut() != null) {
            e.setNouveauStatut(req.getNouveauStatut());
        }
        if (req.getMotif() != null) {
            e.setMotif(req.getMotif());
        }
        if (req.getModifiePar() != null) {
            e.setModifiePar(req.getModifiePar());
        }
        if (req.getDateModification() != null) {
            e.setDateModification(req.getDateModification());
        }
        if (req.getAdresseIp() != null) {
            e.setAdresseIp(req.getAdresseIp());
        }
        return e;
    }

    @Override
    public void updateEntity(HistoriqueStatut e, HistoriqueStatutRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getModuleSource() != null) {
            e.setModuleSource(req.getModuleSource());
        }
        if (req.getTableSource() != null) {
            e.setTableSource(req.getTableSource());
        }
        if (req.getEnregistrementId() != null) {
            e.setEnregistrementId(req.getEnregistrementId());
        }
        e.setAncienStatut(req.getAncienStatut());
        if (req.getNouveauStatut() != null) {
            e.setNouveauStatut(req.getNouveauStatut());
        }
        e.setMotif(req.getMotif());
        if (req.getModifiePar() != null) {
            e.setModifiePar(req.getModifiePar());
        }
        if (req.getDateModification() != null) {
            e.setDateModification(req.getDateModification());
        }
        e.setAdresseIp(req.getAdresseIp());
    }

    @Override
    public HistoriqueStatutResponse toResponse(HistoriqueStatut e) {
        HistoriqueStatutResponse r = new HistoriqueStatutResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setModuleSource(e.getModuleSource());
        r.setTableSource(e.getTableSource());
        r.setEnregistrementId(e.getEnregistrementId());
        r.setAncienStatut(e.getAncienStatut());
        r.setNouveauStatut(e.getNouveauStatut());
        r.setMotif(e.getMotif());
        r.setModifiePar(e.getModifiePar());
        r.setDateModification(e.getDateModification());
        r.setAdresseIp(e.getAdresseIp());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(HistoriqueStatut e) {
        return new OptionResponse(e.getId(), null, e.getModuleSource());
    }

    @Override
    public void applyDefaults(HistoriqueStatut e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getModifiePar() == null) {
            e.setModifiePar(ctx.utilisateurId());
        }
        if (e.getDateModification() == null) {
            e.setDateModification(LocalDateTime.now());
        }
    }

    @Override
    public Long entiteOf(HistoriqueStatut e) {
        return e.getEntiteId();
    }
}
