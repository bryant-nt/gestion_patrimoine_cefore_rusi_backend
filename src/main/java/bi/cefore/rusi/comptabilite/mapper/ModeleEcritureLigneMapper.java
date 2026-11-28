// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.mapper;

import bi.cefore.rusi.comptabilite.dto.request.ModeleEcritureLigneRequest;
import bi.cefore.rusi.comptabilite.dto.response.ModeleEcritureLigneResponse;
import bi.cefore.rusi.comptabilite.entity.ModeleEcritureLigne;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour modèles écritures lignes.
 */
@Component
public class ModeleEcritureLigneMapper implements EntityMapper<ModeleEcritureLigne, ModeleEcritureLigneRequest, ModeleEcritureLigneResponse> {

    @Override
    public ModeleEcritureLigne toEntity(ModeleEcritureLigneRequest req) {
        ModeleEcritureLigne e = new ModeleEcritureLigne();
        if (req.getModeleEcritureId() != null) {
            e.setModeleEcritureId(req.getModeleEcritureId());
        }
        if (req.getCompteComptableId() != null) {
            e.setCompteComptableId(req.getCompteComptableId());
        }
        if (req.getSens() != null) {
            e.setSens(req.getSens());
        }
        if (req.getFormuleMontant() != null) {
            e.setFormuleMontant(req.getFormuleMontant());
        }
        if (req.getLibelle() != null) {
            e.setLibelle(req.getLibelle());
        }
        if (req.getOrdreLigne() != null) {
            e.setOrdreLigne(req.getOrdreLigne());
        }
        return e;
    }

    @Override
    public void updateEntity(ModeleEcritureLigne e, ModeleEcritureLigneRequest req) {
        e.setModeleEcritureId(req.getModeleEcritureId());
        e.setCompteComptableId(req.getCompteComptableId());
        if (req.getSens() != null) {
            e.setSens(req.getSens());
        }
        e.setFormuleMontant(req.getFormuleMontant());
        e.setLibelle(req.getLibelle());
        if (req.getOrdreLigne() != null) {
            e.setOrdreLigne(req.getOrdreLigne());
        }
    }

    @Override
    public ModeleEcritureLigneResponse toResponse(ModeleEcritureLigne e) {
        ModeleEcritureLigneResponse r = new ModeleEcritureLigneResponse();
        r.setId(e.getId());
        r.setModeleEcritureId(e.getModeleEcritureId());
        r.setCompteComptableId(e.getCompteComptableId());
        r.setSens(e.getSens());
        r.setFormuleMontant(e.getFormuleMontant());
        r.setLibelle(e.getLibelle());
        r.setOrdreLigne(e.getOrdreLigne());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(ModeleEcritureLigne e) {
        return new OptionResponse(e.getId(), null, e.getLibelle());
    }

    @Override
    public void applyDefaults(ModeleEcritureLigne e, AutoFillContext ctx) {

    }
}
