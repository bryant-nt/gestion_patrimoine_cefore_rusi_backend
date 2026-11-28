// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.mapper;

import bi.cefore.rusi.rh.dto.request.HistoriqueContratRequest;
import bi.cefore.rusi.rh.dto.response.HistoriqueContratResponse;
import bi.cefore.rusi.rh.entity.HistoriqueContrat;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour historique contrats.
 */
@Component
public class HistoriqueContratMapper implements EntityMapper<HistoriqueContrat, HistoriqueContratRequest, HistoriqueContratResponse> {

    @Override
    public HistoriqueContrat toEntity(HistoriqueContratRequest req) {
        HistoriqueContrat e = new HistoriqueContrat();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getContratId() != null) {
            e.setContratId(req.getContratId());
        }
        if (req.getAncienStatut() != null) {
            e.setAncienStatut(req.getAncienStatut());
        }
        if (req.getNouveauStatut() != null) {
            e.setNouveauStatut(req.getNouveauStatut());
        }
        if (req.getAncienneDateFin() != null) {
            e.setAncienneDateFin(req.getAncienneDateFin());
        }
        if (req.getNouvelleDateFin() != null) {
            e.setNouvelleDateFin(req.getNouvelleDateFin());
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
        return e;
    }

    @Override
    public void updateEntity(HistoriqueContrat e, HistoriqueContratRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getContratId() != null) {
            e.setContratId(req.getContratId());
        }
        e.setAncienStatut(req.getAncienStatut());
        if (req.getNouveauStatut() != null) {
            e.setNouveauStatut(req.getNouveauStatut());
        }
        e.setAncienneDateFin(req.getAncienneDateFin());
        e.setNouvelleDateFin(req.getNouvelleDateFin());
        e.setMotif(req.getMotif());
        e.setModifiePar(req.getModifiePar());
        if (req.getDateModification() != null) {
            e.setDateModification(req.getDateModification());
        }
    }

    @Override
    public HistoriqueContratResponse toResponse(HistoriqueContrat e) {
        HistoriqueContratResponse r = new HistoriqueContratResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setContratId(e.getContratId());
        r.setAncienStatut(e.getAncienStatut());
        r.setNouveauStatut(e.getNouveauStatut());
        r.setAncienneDateFin(e.getAncienneDateFin());
        r.setNouvelleDateFin(e.getNouvelleDateFin());
        r.setMotif(e.getMotif());
        r.setModifiePar(e.getModifiePar());
        r.setDateModification(e.getDateModification());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(HistoriqueContrat e) {
        return new OptionResponse(e.getId(), null, e.getAncienStatut());
    }

    @Override
    public void applyDefaults(HistoriqueContrat e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateModification() == null) {
            e.setDateModification(LocalDateTime.now());
        }
    }

    @Override
    public Long entiteOf(HistoriqueContrat e) {
        return e.getEntiteId();
    }
}
