// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ventes.mapper;

import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.ventes.dto.request.CatalogueServiceRequest;
import bi.cefore.rusi.ventes.dto.response.CatalogueServiceResponse;
import bi.cefore.rusi.ventes.entity.CatalogueService;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour catalogues services.
 */
@Component
public class CatalogueServiceMapper implements EntityMapper<CatalogueService, CatalogueServiceRequest, CatalogueServiceResponse> {

    @Override
    public CatalogueService toEntity(CatalogueServiceRequest req) {
        CatalogueService e = new CatalogueService();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getDescription() != null) {
            e.setDescription(req.getDescription());
        }
        if (req.getCategorie() != null) {
            e.setCategorie(req.getCategorie());
        }
        if (req.getPrixUnitaire() != null) {
            e.setPrixUnitaire(req.getPrixUnitaire());
        }
        if (req.getDeviseId() != null) {
            e.setDeviseId(req.getDeviseId());
        }
        if (req.getUniteMesureId() != null) {
            e.setUniteMesureId(req.getUniteMesureId());
        }
        if (req.getCompteComptableId() != null) {
            e.setCompteComptableId(req.getCompteComptableId());
        }
        if (req.getTauxTaxeId() != null) {
            e.setTauxTaxeId(req.getTauxTaxeId());
        }
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
        if (req.getDateDebutValidite() != null) {
            e.setDateDebutValidite(req.getDateDebutValidite());
        }
        if (req.getDateFinValidite() != null) {
            e.setDateFinValidite(req.getDateFinValidite());
        }
        return e;
    }

    @Override
    public void updateEntity(CatalogueService e, CatalogueServiceRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getCode() != null) {
            e.setCode(req.getCode());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        e.setDescription(req.getDescription());
        e.setCategorie(req.getCategorie());
        if (req.getPrixUnitaire() != null) {
            e.setPrixUnitaire(req.getPrixUnitaire());
        }
        e.setDeviseId(req.getDeviseId());
        e.setUniteMesureId(req.getUniteMesureId());
        e.setCompteComptableId(req.getCompteComptableId());
        e.setTauxTaxeId(req.getTauxTaxeId());
        if (req.getEstActif() != null) {
            e.setEstActif(req.getEstActif());
        }
        e.setDateDebutValidite(req.getDateDebutValidite());
        e.setDateFinValidite(req.getDateFinValidite());
    }

    @Override
    public CatalogueServiceResponse toResponse(CatalogueService e) {
        CatalogueServiceResponse r = new CatalogueServiceResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setCode(e.getCode());
        r.setLibelle(e.getLibelle());
        r.setDescription(e.getDescription());
        r.setCategorie(e.getCategorie());
        r.setPrixUnitaire(e.getPrixUnitaire());
        r.setDeviseId(e.getDeviseId());
        r.setUniteMesureId(e.getUniteMesureId());
        r.setCompteComptableId(e.getCompteComptableId());
        r.setTauxTaxeId(e.getTauxTaxeId());
        r.setEstActif(e.getEstActif());
        r.setDateDebutValidite(e.getDateDebutValidite());
        r.setDateFinValidite(e.getDateFinValidite());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(CatalogueService e) {
        return new OptionResponse(e.getId(), e.getCode(), e.getLibelle());
    }

    @Override
    public void applyDefaults(CatalogueService e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public Long entiteOf(CatalogueService e) {
        return e.getEntiteId();
    }
}
