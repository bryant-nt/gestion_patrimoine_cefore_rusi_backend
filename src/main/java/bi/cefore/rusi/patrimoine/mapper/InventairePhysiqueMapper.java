// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.mapper;

import bi.cefore.rusi.patrimoine.dto.request.InventairePhysiqueRequest;
import bi.cefore.rusi.patrimoine.dto.response.InventairePhysiqueResponse;
import bi.cefore.rusi.patrimoine.entity.InventairePhysique;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour inventaires physiques.
 */
@Component
public class InventairePhysiqueMapper implements EntityMapper<InventairePhysique, InventairePhysiqueRequest, InventairePhysiqueResponse> {

    @Override
    public InventairePhysique toEntity(InventairePhysiqueRequest req) {
        InventairePhysique e = new InventairePhysique();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        if (req.getNumeroInventaire() != null) {
            e.setNumeroInventaire(req.getNumeroInventaire());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypeInventaire() != null) {
            e.setTypeInventaire(req.getTypeInventaire());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getDateReference() != null) {
            e.setDateReference(req.getDateReference());
        }
        if (req.getResponsableId() != null) {
            e.setResponsableId(req.getResponsableId());
        }
        if (req.getControleurId() != null) {
            e.setControleurId(req.getControleurId());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getTotalBiensTheoriques() != null) {
            e.setTotalBiensTheoriques(req.getTotalBiensTheoriques());
        }
        if (req.getTotalBiensConstates() != null) {
            e.setTotalBiensConstates(req.getTotalBiensConstates());
        }
        if (req.getTotalBiensAbsents() != null) {
            e.setTotalBiensAbsents(req.getTotalBiensAbsents());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        return e;
    }

    @Override
    public void updateEntity(InventairePhysique e, InventairePhysiqueRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getExerciceComptableId() != null) {
            e.setExerciceComptableId(req.getExerciceComptableId());
        }
        if (req.getNumeroInventaire() != null) {
            e.setNumeroInventaire(req.getNumeroInventaire());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypeInventaire() != null) {
            e.setTypeInventaire(req.getTypeInventaire());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        e.setDateFin(req.getDateFin());
        if (req.getDateReference() != null) {
            e.setDateReference(req.getDateReference());
        }
        if (req.getResponsableId() != null) {
            e.setResponsableId(req.getResponsableId());
        }
        e.setControleurId(req.getControleurId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getTotalBiensTheoriques() != null) {
            e.setTotalBiensTheoriques(req.getTotalBiensTheoriques());
        }
        if (req.getTotalBiensConstates() != null) {
            e.setTotalBiensConstates(req.getTotalBiensConstates());
        }
        if (req.getTotalBiensAbsents() != null) {
            e.setTotalBiensAbsents(req.getTotalBiensAbsents());
        }
        e.setObservation(req.getObservation());
    }

    @Override
    public InventairePhysiqueResponse toResponse(InventairePhysique e) {
        InventairePhysiqueResponse r = new InventairePhysiqueResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setExerciceComptableId(e.getExerciceComptableId());
        r.setNumeroInventaire(e.getNumeroInventaire());
        r.setLibelle(e.getLibelle());
        r.setTypeInventaire(e.getTypeInventaire());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setDateReference(e.getDateReference());
        r.setResponsableId(e.getResponsableId());
        r.setControleurId(e.getControleurId());
        r.setStatut(e.getStatut());
        r.setTotalBiensTheoriques(e.getTotalBiensTheoriques());
        r.setTotalBiensConstates(e.getTotalBiensConstates());
        r.setTotalBiensAbsents(e.getTotalBiensAbsents());
        r.setObservation(e.getObservation());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(InventairePhysique e) {
        return new OptionResponse(e.getId(), e.getNumeroInventaire(), e.getLibelle());
    }

    @Override
    public void applyDefaults(InventairePhysique e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getExerciceComptableId() == null) {
            e.setExerciceComptableId(ctx.exerciceComptableId());
        }
        if (e.getNumeroInventaire() == null || e.getNumeroInventaire().isBlank()) {
            e.setNumeroInventaire(ctx.prochainNumero("inventaires_physiques"));
        }
    }

    @Override
    public String statutOf(InventairePhysique e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(InventairePhysique e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(InventairePhysique e) {
        return e.getEntiteId();
    }
}
