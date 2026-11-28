// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.patrimoine.mapper;

import bi.cefore.rusi.patrimoine.dto.request.MaintenanceImmobilisationRequest;
import bi.cefore.rusi.patrimoine.dto.response.MaintenanceImmobilisationResponse;
import bi.cefore.rusi.patrimoine.entity.MaintenanceImmobilisation;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour maintenances immobilisations.
 */
@Component
public class MaintenanceImmobilisationMapper implements EntityMapper<MaintenanceImmobilisation, MaintenanceImmobilisationRequest, MaintenanceImmobilisationResponse> {

    @Override
    public MaintenanceImmobilisation toEntity(MaintenanceImmobilisationRequest req) {
        MaintenanceImmobilisation e = new MaintenanceImmobilisation();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getImmobilisationId() != null) {
            e.setImmobilisationId(req.getImmobilisationId());
        }
        if (req.getFournisseurId() != null) {
            e.setFournisseurId(req.getFournisseurId());
        }
        if (req.getNumeroMaintenance() != null) {
            e.setNumeroMaintenance(req.getNumeroMaintenance());
        }
        if (req.getTypeMaintenance() != null) {
            e.setTypeMaintenance(req.getTypeMaintenance());
        }
        if (req.getDateDemande() != null) {
            e.setDateDemande(req.getDateDemande());
        }
        if (req.getDateDebut() != null) {
            e.setDateDebut(req.getDateDebut());
        }
        if (req.getDateFin() != null) {
            e.setDateFin(req.getDateFin());
        }
        if (req.getDescriptionProbleme() != null) {
            e.setDescriptionProbleme(req.getDescriptionProbleme());
        }
        if (req.getTravauxEffectues() != null) {
            e.setTravauxEffectues(req.getTravauxEffectues());
        }
        if (req.getCoutMaintenance() != null) {
            e.setCoutMaintenance(req.getCoutMaintenance());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getResponsableId() != null) {
            e.setResponsableId(req.getResponsableId());
        }
        if (req.getTechnicien() != null) {
            e.setTechnicien(req.getTechnicien());
        }
        if (req.getProchaineMaintenance() != null) {
            e.setProchaineMaintenance(req.getProchaineMaintenance());
        }
        if (req.getPieceComptableId() != null) {
            e.setPieceComptableId(req.getPieceComptableId());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getObservation() != null) {
            e.setObservation(req.getObservation());
        }
        return e;
    }

    @Override
    public void updateEntity(MaintenanceImmobilisation e, MaintenanceImmobilisationRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getImmobilisationId() != null) {
            e.setImmobilisationId(req.getImmobilisationId());
        }
        e.setFournisseurId(req.getFournisseurId());
        if (req.getNumeroMaintenance() != null) {
            e.setNumeroMaintenance(req.getNumeroMaintenance());
        }
        if (req.getTypeMaintenance() != null) {
            e.setTypeMaintenance(req.getTypeMaintenance());
        }
        if (req.getDateDemande() != null) {
            e.setDateDemande(req.getDateDemande());
        }
        e.setDateDebut(req.getDateDebut());
        e.setDateFin(req.getDateFin());
        e.setDescriptionProbleme(req.getDescriptionProbleme());
        e.setTravauxEffectues(req.getTravauxEffectues());
        if (req.getCoutMaintenance() != null) {
            e.setCoutMaintenance(req.getCoutMaintenance());
        }
        e.setDeviseId(req.getDeviseId());
        e.setResponsableId(req.getResponsableId());
        e.setTechnicien(req.getTechnicien());
        e.setProchaineMaintenance(req.getProchaineMaintenance());
        e.setPieceComptableId(req.getPieceComptableId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setObservation(req.getObservation());
    }

    @Override
    public MaintenanceImmobilisationResponse toResponse(MaintenanceImmobilisation e) {
        MaintenanceImmobilisationResponse r = new MaintenanceImmobilisationResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setImmobilisationId(e.getImmobilisationId());
        r.setFournisseurId(e.getFournisseurId());
        r.setNumeroMaintenance(e.getNumeroMaintenance());
        r.setTypeMaintenance(e.getTypeMaintenance());
        r.setDateDemande(e.getDateDemande());
        r.setDateDebut(e.getDateDebut());
        r.setDateFin(e.getDateFin());
        r.setDescriptionProbleme(e.getDescriptionProbleme());
        r.setTravauxEffectues(e.getTravauxEffectues());
        r.setCoutMaintenance(e.getCoutMaintenance());
        r.setDeviseId(e.getDeviseId());
        r.setResponsableId(e.getResponsableId());
        r.setTechnicien(e.getTechnicien());
        r.setProchaineMaintenance(e.getProchaineMaintenance());
        r.setPieceComptableId(e.getPieceComptableId());
        r.setStatut(e.getStatut());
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
    public OptionResponse toOption(MaintenanceImmobilisation e) {
        return new OptionResponse(e.getId(), e.getNumeroMaintenance(), e.getNumeroMaintenance());
    }

    @Override
    public void applyDefaults(MaintenanceImmobilisation e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateDemande() == null) {
            e.setDateDemande(java.time.LocalDate.now());
        }
        if (e.getNumeroMaintenance() == null || e.getNumeroMaintenance().isBlank()) {
            e.setNumeroMaintenance(ctx.prochainNumero("maintenances_immobilisations"));
        }
    }

    @Override
    public String statutOf(MaintenanceImmobilisation e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(MaintenanceImmobilisation e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "BROUILLON";
    }

    @Override
    public Long entiteOf(MaintenanceImmobilisation e) {
        return e.getEntiteId();
    }
}
