// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.budget.mapper;

import bi.cefore.rusi.budget.dto.request.ClassificationEconomiqueRequest;
import bi.cefore.rusi.budget.dto.response.ClassificationEconomiqueResponse;
import bi.cefore.rusi.budget.entity.ClassificationEconomique;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour classifications économiques.
 */
@Component
public class ClassificationEconomiqueMapper implements EntityMapper<ClassificationEconomique, ClassificationEconomiqueRequest, ClassificationEconomiqueResponse> {

    @Override
    public ClassificationEconomique toEntity(ClassificationEconomiqueRequest req) {
        ClassificationEconomique e = new ClassificationEconomique();
        if (req.getClassificationParentId() != null) {
            e.setClassificationParentId(req.getClassificationParentId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getNiveau() != null) {
            e.setNiveau(req.getNiveau());
        }
        if (req.getTypeClassification() != null) {
            e.setTypeClassification(req.getTypeClassification());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getCompteComptableId() != null) {
            e.setCompteComptableId(req.getCompteComptableId());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        return e;
    }

    @Override
    public void updateEntity(ClassificationEconomique e, ClassificationEconomiqueRequest req) {
        e.setClassificationParentId(req.getClassificationParentId());
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getNiveau() != null) {
            e.setNiveau(req.getNiveau());
        }
        e.setTypeClassification(req.getTypeClassification());
        e.setDescription(req.getDescription());
        e.setCompteComptableId(req.getCompteComptableId());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
    }

    @Override
    public ClassificationEconomiqueResponse toResponse(ClassificationEconomique e) {
        ClassificationEconomiqueResponse r = new ClassificationEconomiqueResponse();
        r.setId(e.getId());
        r.setClassificationParentId(e.getClassificationParentId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setNiveau(e.getNiveau());
        r.setTypeClassification(e.getTypeClassification());
        r.setDescription(e.getDescription());
        r.setCompteComptableId(e.getCompteComptableId());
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
    public OptionResponse toOption(ClassificationEconomique e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(ClassificationEconomique e, AutoFillContext ctx) {

    }

    @Override
    public String statutOf(ClassificationEconomique e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(ClassificationEconomique e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }
}
