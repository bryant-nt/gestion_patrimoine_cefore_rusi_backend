// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.journalisation.mapper;

import bi.cefore.rusi.journalisation.dto.request.JournalApplicatifRequest;
import bi.cefore.rusi.journalisation.dto.response.JournalApplicatifResponse;
import bi.cefore.rusi.journalisation.entity.JournalApplicatif;
import bi.cefore.rusi.shared.crud.AutoFillContext;
import bi.cefore.rusi.shared.crud.EntityMapper;
import bi.cefore.rusi.shared.response.OptionResponse;
import bi.cefore.rusi.shared.util.JsonUtils;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

/**
 * Conversion entité ↔ DTO pour journaux applicatifs.
 */
@Component
public class JournalApplicatifMapper implements EntityMapper<JournalApplicatif, JournalApplicatifRequest, JournalApplicatifResponse> {

    @Override
    public JournalApplicatif toEntity(JournalApplicatifRequest req) {
        JournalApplicatif e = new JournalApplicatif();
        if (req.getEntiteId() != null) {
            e.setEntiteId(req.getEntiteId());
        }
        if (req.getUtilisateurId() != null) {
            e.setUtilisateurId(req.getUtilisateurId());
        }
        if (req.getNiveau() != null) {
            e.setNiveau(req.getNiveau());
        }
        if (req.getComposant() != null) {
            e.setComposant(req.getComposant());
        }
        if (req.getModule() != null) {
            e.setModule(req.getModule());
        }
        if (req.getEvenement() != null) {
            e.setEvenement(req.getEvenement());
        }
        if (req.getMessage() != null) {
            e.setMessage(req.getMessage());
        }
        if (req.getExceptionClasse() != null) {
            e.setExceptionClasse(req.getExceptionClasse());
        }
        if (req.getExceptionMessage() != null) {
            e.setExceptionMessage(req.getExceptionMessage());
        }
        if (req.getStackTrace() != null) {
            e.setStackTrace(req.getStackTrace());
        }
        if (req.getAdresseIp() != null) {
            e.setAdresseIp(req.getAdresseIp());
        }
        if (req.getIdentifiantCorrelation() != null) {
            e.setIdentifiantCorrelation(req.getIdentifiantCorrelation());
        }
        if (JsonUtils.normaliser(req.getDonneesContexte()) != null) {
            e.setDonneesContexte(JsonUtils.normaliser(req.getDonneesContexte()));
        }
        if (req.getDateEvenement() != null) {
            e.setDateEvenement(req.getDateEvenement());
        }
        if (req.getSource() != null) {
            e.setSource(req.getSource());
        }
        if (req.getMethodeHttp() != null) {
            e.setMethodeHttp(req.getMethodeHttp());
        }
        if (req.getUrlChemin() != null) {
            e.setUrlChemin(req.getUrlChemin());
        }
        if (req.getStatutHttp() != null) {
            e.setStatutHttp(req.getStatutHttp());
        }
        if (req.getDureeMs() != null) {
            e.setDureeMs(req.getDureeMs());
        }
        if (req.getUserAgent() != null) {
            e.setUserAgent(req.getUserAgent());
        }
        if (req.getSessionUtilisateurId() != null) {
            e.setSessionUtilisateurId(req.getSessionUtilisateurId());
        }
        if (req.getVersionApplication() != null) {
            e.setVersionApplication(req.getVersionApplication());
        }
        if (req.getEnvironnement() != null) {
            e.setEnvironnement(req.getEnvironnement());
        }
        return e;
    }

    @Override
    public void updateEntity(JournalApplicatif e, JournalApplicatifRequest req) {
        e.setEntiteId(req.getEntiteId());
        e.setUtilisateurId(req.getUtilisateurId());
        if (req.getNiveau() != null) {
            e.setNiveau(req.getNiveau());
        }
        if (req.getComposant() != null) {
            e.setComposant(req.getComposant());
        }
        e.setModule(req.getModule());
        if (req.getEvenement() != null) {
            e.setEvenement(req.getEvenement());
        }
        if (req.getMessage() != null) {
            e.setMessage(req.getMessage());
        }
        e.setExceptionClasse(req.getExceptionClasse());
        e.setExceptionMessage(req.getExceptionMessage());
        e.setStackTrace(req.getStackTrace());
        e.setAdresseIp(req.getAdresseIp());
        e.setIdentifiantCorrelation(req.getIdentifiantCorrelation());
        e.setDonneesContexte(JsonUtils.normaliser(req.getDonneesContexte()));
        if (req.getDateEvenement() != null) {
            e.setDateEvenement(req.getDateEvenement());
        }
        if (req.getSource() != null) {
            e.setSource(req.getSource());
        }
        e.setMethodeHttp(req.getMethodeHttp());
        e.setUrlChemin(req.getUrlChemin());
        e.setStatutHttp(req.getStatutHttp());
        e.setDureeMs(req.getDureeMs());
        e.setUserAgent(req.getUserAgent());
        e.setSessionUtilisateurId(req.getSessionUtilisateurId());
        e.setVersionApplication(req.getVersionApplication());
        e.setEnvironnement(req.getEnvironnement());
    }

    @Override
    public JournalApplicatifResponse toResponse(JournalApplicatif e) {
        JournalApplicatifResponse r = new JournalApplicatifResponse();
        r.setId(e.getId());
        r.setEntiteId(e.getEntiteId());
        r.setUtilisateurId(e.getUtilisateurId());
        r.setNiveau(e.getNiveau());
        r.setComposant(e.getComposant());
        r.setModule(e.getModule());
        r.setEvenement(e.getEvenement());
        r.setMessage(e.getMessage());
        r.setExceptionClasse(e.getExceptionClasse());
        r.setExceptionMessage(e.getExceptionMessage());
        r.setStackTrace(e.getStackTrace());
        r.setAdresseIp(e.getAdresseIp());
        r.setIdentifiantCorrelation(e.getIdentifiantCorrelation());
        r.setDonneesContexte(e.getDonneesContexte());
        r.setDateEvenement(e.getDateEvenement());
        r.setSource(e.getSource());
        r.setMethodeHttp(e.getMethodeHttp());
        r.setUrlChemin(e.getUrlChemin());
        r.setStatutHttp(e.getStatutHttp());
        r.setDureeMs(e.getDureeMs());
        r.setUserAgent(e.getUserAgent());
        r.setSessionUtilisateurId(e.getSessionUtilisateurId());
        r.setVersionApplication(e.getVersionApplication());
        r.setEnvironnement(e.getEnvironnement());
        r.setCreatedAt(e.getCreatedAt());
        r.setUpdatedAt(e.getUpdatedAt());
        r.setCreatedBy(e.getCreatedBy());
        r.setUpdatedBy(e.getUpdatedBy());
        r.setVersion(e.getVersion());
        r.setDeletedAt(e.getDeletedAt());
        return r;
    }

    @Override
    public OptionResponse toOption(JournalApplicatif e) {
        return new OptionResponse(e.getId(), null, e.getNiveau());
    }

    @Override
    public void applyDefaults(JournalApplicatif e, AutoFillContext ctx) {
        if (e.getEntiteId() == null) {
            e.setEntiteId(ctx.entiteId());
        }
        if (e.getDateEvenement() == null) {
            e.setDateEvenement(LocalDateTime.now());
        }
    }

    @Override
    public Long entiteOf(JournalApplicatif e) {
        return e.getEntiteId();
    }
}
