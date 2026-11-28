// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.mapper;

import bi.cefore.rusi.rh.dto.request.EmployeRequest;
import bi.cefore.rusi.rh.dto.response.EmployeResponse;
import bi.cefore.rusi.rh.entity.Employe;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour employés.
 */
@Component
public class EmployeMapper implements EntityMapper<Employe, EmployeRequest, EmployeResponse> {

    @Override
    public Employe toEntity(EmployeRequest req) {
        Employe e = new Employe();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        if (req.getMatricule() != null) {
            e.setMatricule(req.getMatricule());
        }
        if (req.getNom() != null) {
            e.setNom(req.getNom());
        }
        if (req.getPrenom() != null) {
            e.setPrenom(req.getPrenom());
        }
        if (req.getNomComplet() != null) {
            e.setNomComplet(req.getNomComplet());
        }
        if (req.getSexe() != null) {
            e.setSexe(req.getSexe());
        }
        if (req.getDateNaissance() != null) {
            e.setDateNaissance(req.getDateNaissance());
        }
        if (req.getLieuNaissance() != null) {
            e.setLieuNaissance(req.getLieuNaissance());
        }
        if (req.getNationalite() != null) {
            e.setNationalite(req.getNationalite());
        }
        if (req.getAdresse() != null) {
            e.setAdresse(req.getAdresse());
        }
        if (req.getTelephone() != null) {
            e.setTelephone(req.getTelephone());
        }
        if (req.getEmailPersonnel() != null) {
            e.setEmailPersonnel(req.getEmailPersonnel());
        }
        if (req.getEmailProfessionnel() != null) {
            e.setEmailProfessionnel(req.getEmailProfessionnel());
        }
        if (req.getCategoriePersonnelId() != null) {
            e.setCategoriePersonnelId(req.getCategoriePersonnelId());
        }
        if (req.getFonctionPersonnelId() != null) {
            e.setFonctionPersonnelId(req.getFonctionPersonnelId());
        }
        if (req.getDateRecrutement() != null) {
            e.setDateRecrutement(req.getDateRecrutement());
        }
        if (req.getDatePriseService() != null) {
            e.setDatePriseService(req.getDatePriseService());
        }
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        if (req.getDateSortie() != null) {
            e.setDateSortie(req.getDateSortie());
        }
        if (req.getMotifSortie() != null) {
            e.setMotifSortie(req.getMotifSortie());
        }
        if (req.getPhoto() != null) {
            e.setPhoto(req.getPhoto());
        }
        if (req.getTiersId() != null) {
            e.setTiersId(req.getTiersId());
        }
        return e;
    }

    @Override
    public void updateEntity(Employe e, EmployeRequest req) {
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        e.setUtilisateurId(req.getUtilisateurId());
        if (req.getMatricule() != null) {
            e.setMatricule(req.getMatricule());
        }
        if (req.getNom() != null) {
            e.setNom(req.getNom());
        }
        if (req.getPrenom() != null) {
            e.setPrenom(req.getPrenom());
        }
        e.setNomComplet(req.getNomComplet());
        e.setSexe(req.getSexe());
        e.setDateNaissance(req.getDateNaissance());
        e.setLieuNaissance(req.getLieuNaissance());
        e.setNationalite(req.getNationalite());
        e.setAdresse(req.getAdresse());
        e.setTelephone(req.getTelephone());
        e.setEmailPersonnel(req.getEmailPersonnel());
        e.setEmailProfessionnel(req.getEmailProfessionnel());
        e.setCategoriePersonnelId(req.getCategoriePersonnelId());
        e.setFonctionPersonnelId(req.getFonctionPersonnelId());
        e.setDateRecrutement(req.getDateRecrutement());
        e.setDatePriseService(req.getDatePriseService());
        if (req.getStatut() != null) {
            e.setStatut(req.getStatut());
        }
        e.setDateSortie(req.getDateSortie());
        e.setMotifSortie(req.getMotifSortie());
        e.setPhoto(req.getPhoto());
        e.setTiersId(req.getTiersId());
    }

    @Override
    public EmployeResponse toResponse(Employe e) {
        EmployeResponse r = new EmployeResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setUtilisateurId(e.getUtilisateurId());
        r.setMatricule(e.getMatricule());
        r.setNom(e.getNom());
        r.setPrenom(e.getPrenom());
        r.setNomComplet(e.getNomComplet());
        r.setSexe(e.getSexe());
        r.setDateNaissance(e.getDateNaissance());
        r.setLieuNaissance(e.getLieuNaissance());
        r.setNationalite(e.getNationalite());
        r.setAdresse(e.getAdresse());
        r.setTelephone(e.getTelephone());
        r.setEmailPersonnel(e.getEmailPersonnel());
        r.setEmailProfessionnel(e.getEmailProfessionnel());
        r.setCategoriePersonnelId(e.getCategoriePersonnelId());
        r.setFonctionPersonnelId(e.getFonctionPersonnelId());
        r.setDateRecrutement(e.getDateRecrutement());
        r.setDatePriseService(e.getDatePriseService());
        r.setStatut(e.getStatut());
        r.setDateSortie(e.getDateSortie());
        r.setMotifSortie(e.getMotifSortie());
        r.setPhoto(e.getPhoto());
        r.setTiersId(e.getTiersId());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(Employe e) {
        return new OptionResponse(e.getId(), e.getMatricule(), (e.getPrenom() == null ? "" : e.getPrenom() + " ") + e.getNom());
    }

    @Override
    public void applyDefaults(Employe e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
    }

    @Override
    public String statutOf(Employe e) {
        return e.getStatut();
    }

    @Override
    public void statutTo(Employe e, String statut) {
        e.setStatut(statut);
    }

    @Override
    public String statutParDefaut() {
        return "ACTIF";
    }

    @Override
    public Long entiteOf(Employe e) {
        return e.getEntiteId();
    }
}
