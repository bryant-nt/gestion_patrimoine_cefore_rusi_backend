// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.declaration.mapper;

import bi.cefore.rusi.declaration.dto.request.EcheanceDeclarativeRequest;
import bi.cefore.rusi.declaration.dto.response.EcheanceDeclarativeResponse;
import bi.cefore.rusi.declaration.entity.EcheanceDeclarative;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour échéances déclaratives.
 */
@Component
public class EcheanceDeclarativeMapper implements EntityMapper<EcheanceDeclarative, EcheanceDeclarativeRequest, EcheanceDeclarativeResponse> {

    @Override
    public EcheanceDeclarative toEntity(EcheanceDeclarativeRequest req) {
        EcheanceDeclarative e = new EcheanceDeclarative();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getOrganismeId() != null) {
            e.setOrganismeId(req.getOrganismeId());
        }
        if (req.getDeclarationFiscaleId() != null) {
            e.setDeclarationFiscaleId(req.getDeclarationFiscaleId());
        }
        if (req.getDeclarationSocialeId() != null) {
            e.setDeclarationSocialeId(req.getDeclarationSocialeId());
        }
        if (req.getCodeObligation() != null) {
            e.setCodeObligation(req.getCodeObligation());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypeDeclaration() != null) {
            e.setTypeDeclaration(req.getTypeDeclaration());
        }
        if (req.getPeriodicite() != null) {
            e.setPeriodicite(req.getPeriodicite());
        }
        if (req.getPeriodeDebut() != null) {
            e.setPeriodeDebut(req.getPeriodeDebut());
        }
        if (req.getPeriodeFin() != null) {
            e.setPeriodeFin(req.getPeriodeFin());
        }
        if (req.getDateEcheance() != null) {
            e.setDateEcheance(req.getDateEcheance());
        }
        if (req.getDateRealisation() != null) {
            e.setDateRealisation(req.getDateRealisation());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getRappelActive() != null) {
            e.setRappelActive(req.getRappelActive());
        }
        if (req.getJoursAvantRappel() != null) {
            e.setJoursAvantRappel(req.getJoursAvantRappel());
        }
        if (req.getResponsableId() != null) {
            e.setResponsableId(req.getResponsableId());
        }
        if (req.getObservations() != null) {
            e.setObservations(req.getObservations());
        }
        return e;
    }

    @Override
    public void updateEntity(EcheanceDeclarative e, EcheanceDeclarativeRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getOrganismeId() != null) {
            e.setOrganismeId(req.getOrganismeId());
        }
        e.setDeclarationFiscaleId(req.getDeclarationFiscaleId());
        e.setDeclarationSocialeId(req.getDeclarationSocialeId());
        if (req.getCodeObligation() != null) {
            e.setCodeObligation(req.getCodeObligation());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getTypeDeclaration() != null) {
            e.setTypeDeclaration(req.getTypeDeclaration());
        }
        if (req.getPeriodicite() != null) {
            e.setPeriodicite(req.getPeriodicite());
        }
        e.setPeriodeDebut(req.getPeriodeDebut());
        e.setPeriodeFin(req.getPeriodeFin());
        if (req.getDateEcheance() != null) {
            e.setDateEcheance(req.getDateEcheance());
        }
        e.setDateRealisation(req.getDateRealisation());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getRappelActive() != null) {
            e.setRappelActive(req.getRappelActive());
        }
        if (req.getJoursAvantRappel() != null) {
            e.setJoursAvantRappel(req.getJoursAvantRappel());
        }
        e.setResponsableId(req.getResponsableId());
        e.setObservations(req.getObservations());
    }

    @Override
    public EcheanceDeclarativeResponse toResponse(EcheanceDeclarative e) {
        EcheanceDeclarativeResponse r = new EcheanceDeclarativeResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setOrganismeId(e.getOrganismeId());
        r.setDeclarationFiscaleId(e.getDeclarationFiscaleId());
        r.setDeclarationSocialeId(e.getDeclarationSocialeId());
        r.setCodeObligation(e.getCodeObligation());
        r.setLibelle(e.getLibelle());
        r.setTypeDeclaration(e.getTypeDeclaration());
        r.setPeriodicite(e.getPeriodicite());
        r.setPeriodeDebut(e.getPeriodeDebut());
        r.setPeriodeFin(e.getPeriodeFin());
        r.setDateEcheance(e.getDateEcheance());
        r.setDateRealisation(e.getDateRealisation());
        r.setStatut(e.getStatut());
        r.setRappelActive(e.getRappelActive());
        r.setJoursAvantRappel(e.getJoursAvantRappel());
        r.setResponsableId(e.getResponsableId());
        r.setObservations(e.getObservations());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(EcheanceDeclarative e) {
        return new OptionResponse(e.getId(), null, e.getLibelle());
    }

    @Override
    public void applyDefaults(EcheanceDeclarative e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(EcheanceDeclarative e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(EcheanceDeclarative e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "A_VENIR";
    }

    @Override
    public Long entiteOf(EcheanceDeclarative e) {
        return e.getEntiteId();
    }
}
