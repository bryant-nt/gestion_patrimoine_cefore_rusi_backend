// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.mapper;

import bi.cefore.rusi.rh.dto.request.AvenantContratRequest;
import bi.cefore.rusi.rh.dto.response.AvenantContratResponse;
import bi.cefore.rusi.rh.entity.AvenantContrat;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour avenants contrats.
 */
@Component
public class AvenantContratMapper implements EntityMapper<AvenantContrat, AvenantContratRequest, AvenantContratResponse> {

    @Override
    public AvenantContrat toEntity(AvenantContratRequest req) {
        AvenantContrat e = new AvenantContrat();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getContratId() != null) {
            e.setContratId(req.getContratId());
        }
        if (req.getNumeroAvenant() != null) {
            e.setNumeroAvenant(req.getNumeroAvenant());
        }
        if (req.getDateSignature() != null) {
            e.setDateSignature(req.getDateSignature());
        }
        if (req.getDateEffet() != null) {
            e.setDateEffet(req.getDateEffet());
        }
        if (req.getNouvelIntitulePoste() != null) {
            e.setNouvelIntitulePoste(req.getNouvelIntitulePoste());
        }
        if (req.getNouveauSalaireBase() != null) {
            e.setNouveauSalaireBase(req.getNouveauSalaireBase());
        }
        if (req.getNouvelleDateFin() != null) {
            e.setNouvelleDateFin(req.getNouvelleDateFin());
        }
        if (req.getMotif() != null) {
            e.setMotif(req.getMotif());
        }
        if (req.getDocumentAvenant() != null) {
            e.setDocumentAvenant(req.getDocumentAvenant());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getApprouvePar() != null) {
            e.setApprouvePar(req.getApprouvePar());
        }
        if (req.getDateApprobation() != null) {
            e.setDateApprobation(req.getDateApprobation());
        }
        return e;
    }

    @Override
    public void updateEntity(AvenantContrat e, AvenantContratRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getContratId() != null) {
            e.setContratId(req.getContratId());
        }
        if (req.getNumeroAvenant() != null) {
            e.setNumeroAvenant(req.getNumeroAvenant());
        }
        e.setDateSignature(req.getDateSignature());
        if (req.getDateEffet() != null) {
            e.setDateEffet(req.getDateEffet());
        }
        e.setNouvelIntitulePoste(req.getNouvelIntitulePoste());
        e.setNouveauSalaireBase(req.getNouveauSalaireBase());
        e.setNouvelleDateFin(req.getNouvelleDateFin());
        if (req.getMotif() != null) {
            e.setMotif(req.getMotif());
        }
        e.setDocumentAvenant(req.getDocumentAvenant());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setApprouvePar(req.getApprouvePar());
        e.setDateApprobation(req.getDateApprobation());
    }

    @Override
    public AvenantContratResponse toResponse(AvenantContrat e) {
        AvenantContratResponse r = new AvenantContratResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setContratId(e.getContratId());
        r.setNumeroAvenant(e.getNumeroAvenant());
        r.setDateSignature(e.getDateSignature());
        r.setDateEffet(e.getDateEffet());
        r.setNouvelIntitulePoste(e.getNouvelIntitulePoste());
        r.setNouveauSalaireBase(e.getNouveauSalaireBase());
        r.setNouvelleDateFin(e.getNouvelleDateFin());
        r.setMotif(e.getMotif());
        r.setDocumentAvenant(e.getDocumentAvenant());
        r.setStatut(e.getStatut());
        r.setApprouvePar(e.getApprouvePar());
        r.setDateApprobation(e.getDateApprobation());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(AvenantContrat e) {
        return new OptionResponse(e.getId(), e.getNumeroAvenant(), e.getNumeroAvenant());
    }

    @Override
    public void applyDefaults(AvenantContrat e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getNumeroAvenant() == null || e.getNumeroAvenant().isBlank()) {
            e.setNumeroAvenant(ctx.prochainNumero("avenants_contrats"));
        }
    }

    @Override
    public String statutOf(AvenantContrat e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(AvenantContrat e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(AvenantContrat e) {
        return e.getEntiteId();
    }
}
