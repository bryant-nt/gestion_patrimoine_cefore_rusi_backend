package bi.cefore.rusi.signature.service;

import bi.cefore.rusi.config.ApplicationProperties;
import bi.cefore.rusi.security.authorization.DataScopeService;
import bi.cefore.rusi.shared.context.RequestContext;
import bi.cefore.rusi.shared.exception.BusinessException;
import bi.cefore.rusi.shared.util.HashUtils;
import bi.cefore.rusi.shared.util.JsonUtils;
import bi.cefore.rusi.shared.util.SecurityUtils;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.HexFormat;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Signature électronique applicative : identité du signataire, version exacte du document, empreinte SHA-256,
 * scellement HMAC, preuve et horodatage UTC ; vérification d'intégrité. Une signature juridiquement qualifiée
 * nécessitera un prestataire reconnu (cahier §9.1) : le champ prestataire_signature est prévu à cet effet.
 */
@Service
public class SignatureOperationService {

    private final JdbcTemplate jdbc;
    private final ApplicationProperties props;
    private final DataScopeService scope;
    private final RequestContext ctx;

    public SignatureOperationService(JdbcTemplate jdbc, ApplicationProperties props, DataScopeService scope, RequestContext ctx) {
        this.jdbc = jdbc;
        this.props = props;
        this.scope = scope;
        this.ctx = ctx;
    }

    @Transactional
    public Map<String, Object> signer(Long documentId, String motif) {
        Map<String, Object> d = jdbc.queryForMap("SELECT * FROM documents WHERE id = ? AND deleted_at IS NULL", documentId);
        Long entite = ((Number) d.get("entite_id")).longValue();
        scope.verifierEntite(entite);
        Long user = SecurityUtils.utilisateurIdCourant();
        List<Long> sig = jdbc.queryForList("SELECT id FROM signataires WHERE utilisateur_id = ? AND entite_id = ? AND est_actif = TRUE AND deleted_at IS NULL "
                + "AND (date_fin_validite IS NULL OR date_fin_validite >= CURDATE()) ORDER BY id LIMIT 1", Long.class, user, entite);
        if (sig.isEmpty()) {
            throw new BusinessException("SIGNATAIRE", "Vous n'êtes pas déclaré comme signataire habilité pour cette entité.");
        }
        Map<String, Object> v = jdbc.queryForMap("SELECT * FROM documents_versions WHERE document_id = ? AND est_version_courante = TRUE ORDER BY numero_version DESC LIMIT 1",
                documentId);
        String empreinte = empreinteFichier(String.valueOf(v.get("chemin_stockage")));
        if (!empreinte.equals(v.get("empreinte_sha256"))) {
            throw new BusinessException("INTEGRITE", "Le fichier a été altéré depuis son dépôt : signature refusée.");
        }
        Instant now = Instant.now();
        String sceau = hmac(empreinte + "|" + user + "|" + now.toEpochMilli());
        String ref = "SIG-" + documentId + "-" + now.toEpochMilli();
        jdbc.update("INSERT INTO signatures_electroniques (entite_id, document_id, document_version_id, signataire_id, reference_signature, type_signature, "
                        + "algorithme_signature, empreinte_document, empreinte_signature, prestataire_signature, date_demande, date_signature, statut, created_at) "
                        + "VALUES (?,?,?,?,?,'APPLICATIVE','HMAC-SHA256',?,?,'CEFORE-RUSI',NOW(),?,'SIGNEE',NOW())", entite, documentId, v.get("id"), sig.get(0), ref,
                empreinte, sceau, LocalDateTime.ofInstant(now, ZoneOffset.UTC));
        Long sid = jdbc.queryForObject("SELECT id FROM signatures_electroniques WHERE reference_signature = ?", Long.class, ref);
        Map<String, Object> preuve = new LinkedHashMap<>();
        preuve.put("utilisateurId", user);
        preuve.put("utilisateur", SecurityUtils.nomUtilisateurCourant());
        preuve.put("adresseIp", ctx.adresseIp());
        preuve.put("userAgent", ctx.userAgent());
        preuve.put("motif", motif);
        preuve.put("versionDocument", v.get("numero_version"));
        preuve.put("horodatageUtc", now.toString());
        jdbc.update("INSERT INTO preuves_signature (signature_electronique_id, type_preuve, reference_preuve, description, empreinte_sha256, donnees_validation, "
                + "date_generation, prestataire, created_at) VALUES (?,'JOURNAL_SIGNATURE',?,?,?,?,NOW(),'CEFORE-RUSI',NOW())", sid, ref, motif, empreinte, JsonUtils.versJson(preuve));
        jdbc.update("INSERT INTO horodatages_signature (signature_electronique_id, reference_horodatage, date_heure_utc, fuseau_horaire, autorite_horodatage, "
                + "empreinte_document, algorithme, statut_validation, created_at) VALUES (?,?,?,'UTC','CEFORE-RUSI',?,'SHA-256','VALIDE',NOW())", sid, "TS-" + ref,
                LocalDateTime.ofInstant(now, ZoneOffset.UTC), empreinte);
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("signatureId", sid);
        r.put("reference", ref);
        r.put("empreinte", empreinte);
        return r;
    }

    public Map<String, Object> verifier(Long signatureId) {
        Map<String, Object> s = jdbc.queryForMap("SELECT s.*, v.chemin_stockage, sg.utilisateur_id FROM signatures_electroniques s "
                + "JOIN documents_versions v ON v.id = s.document_version_id JOIN signataires sg ON sg.id = s.signataire_id WHERE s.id = ?", signatureId);
        scope.verifierEntite(((Number) s.get("entite_id")).longValue());
        String empreinte = empreinteFichier(String.valueOf(s.get("chemin_stockage")));
        boolean documentIntact = empreinte.equals(s.get("empreinte_document"));
        LocalDateTime t = (LocalDateTime) (s.get("date_signature") instanceof java.sql.Timestamp ? ((java.sql.Timestamp) s.get("date_signature")).toLocalDateTime()
                : s.get("date_signature"));
        boolean sceauValide = t != null && hmac(s.get("empreinte_document") + "|" + s.get("utilisateur_id") + "|" + t.toInstant(ZoneOffset.UTC).toEpochMilli())
                .equals(s.get("empreinte_signature"));
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("reference", s.get("reference_signature"));
        r.put("documentIntact", documentIntact);
        r.put("sceauValide", sceauValide);
        r.put("valide", documentIntact && sceauValide);
        r.put("dateSignature", s.get("date_signature"));
        return r;
    }

    private String hmac(String data) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(props.getJwt().getSecret().getBytes(StandardCharsets.UTF_8), "HmacSHA256"));
            return HexFormat.of().formatHex(mac.doFinal(data.getBytes(StandardCharsets.UTF_8)));
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    private static String empreinteFichier(String chemin) {
        try (InputStream in = Files.newInputStream(Path.of(chemin))) {
            return HashUtils.sha256(in);
        } catch (Exception e) {
            throw new BusinessException("FICHIER", "Fichier signé introuvable.");
        }
    }
}
