package bi.cefore.rusi.ged.service;

import bi.cefore.rusi.audit.service.AuditService;
import bi.cefore.rusi.config.StorageConfig;
import bi.cefore.rusi.referentiel.service.GenerateurNumeroService;
import bi.cefore.rusi.security.authorization.DataScopeService;
import bi.cefore.rusi.shared.context.RequestContext;
import bi.cefore.rusi.shared.exception.BusinessException;
import bi.cefore.rusi.shared.util.FileUtils;
import bi.cefore.rusi.shared.util.HashUtils;
import bi.cefore.rusi.shared.util.SecurityUtils;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

/**
 * GED : stockage sécurisé des fichiers (hors base), empreinte SHA-256, versions, liens vers les opérations
 * (pièce, facture, contrat, employé, projet…), contrôle des extensions/tailles par catégorie et journal de consultation.
 */
@Service
public class DocumentStorageService {

    private final JdbcTemplate jdbc;
    private final StorageConfig storage;
    private final GenerateurNumeroService numeros;
    private final AuditService audit;
    private final DataScopeService scope;
    private final RequestContext ctx;

    public DocumentStorageService(JdbcTemplate jdbc, StorageConfig storage, GenerateurNumeroService numeros, AuditService audit, DataScopeService scope,
                                  RequestContext ctx) {
        this.jdbc = jdbc;
        this.storage = storage;
        this.numeros = numeros;
        this.audit = audit;
        this.scope = scope;
        this.ctx = ctx;
    }

    /** Fichier prêt à être téléchargé. */
    public record Fichier(Path chemin, String nom, String typeMime) {
    }

    @Transactional
    public Map<String, Object> televerser(MultipartFile f, Long categorieId, String titre, String description, String table, Long enregistrementId) {
        Long entite = ctx.entiteId();
        scope.verifierEntite(entite);
        verifier(f, categorieId);
        String[] stocke = stocker(f, entite);
        String code = numeros.prochainNumero(entite, "documents");
        String nom = FileUtils.nomSur(f.getOriginalFilename());
        String conf = categorieId == null ? "INTERNE" : jdbc.queryForList("SELECT confidentialite_defaut FROM categories_documents WHERE id = ?", String.class, categorieId)
                .stream().findFirst().orElse("INTERNE");
        jdbc.update("INSERT INTO documents (entite_id, categorie_document_id, code_document, titre, description, nom_fichier, nom_fichier_stocke, extension, type_mime, "
                        + "taille_octets, chemin_stockage, empreinte_sha256, date_document, date_reception, confidentialite, version_courante, statut, cree_par, created_at) "
                        + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,CURDATE(),NOW(),?,1,'ACTIF',?,NOW())", entite, categorieId, code, titre == null || titre.isBlank() ? nom : titre,
                description, nom, stocke[0], FileUtils.extension(nom), f.getContentType(), f.getSize(), stocke[1], stocke[2], conf, SecurityUtils.utilisateurIdCourant());
        Long id = jdbc.queryForObject("SELECT id FROM documents WHERE entite_id = ? AND code_document = ?", Long.class, entite, code);
        jdbc.update("INSERT INTO documents_versions (document_id, numero_version, nom_fichier, nom_fichier_stocke, chemin_stockage, extension, type_mime, taille_octets, "
                        + "empreinte_sha256, motif_modification, est_version_courante, ajoute_par, created_at) VALUES (?,1,?,?,?,?,?,?,?,'Version initiale',TRUE,?,NOW())",
                id, nom, stocke[0], stocke[1], FileUtils.extension(nom), f.getContentType(), f.getSize(), stocke[2], SecurityUtils.utilisateurIdCourant());
        if (table != null && enregistrementId != null) {
            lier(id, table, enregistrementId, "JUSTIFICATIF", null);
        }
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("id", id);
        r.put("code", code);
        r.put("empreinte", stocke[2]);
        return r;
    }

    @Transactional
    public Map<String, Object> nouvelleVersion(Long documentId, MultipartFile f, String motif) {
        Map<String, Object> d = document(documentId);
        verifier(f, d.get("categorie_document_id") == null ? null : ((Number) d.get("categorie_document_id")).longValue());
        String[] stocke = stocker(f, ((Number) d.get("entite_id")).longValue());
        int v = ((Number) d.get("version_courante")).intValue() + 1;
        String nom = FileUtils.nomSur(f.getOriginalFilename());
        jdbc.update("UPDATE documents_versions SET est_version_courante = FALSE WHERE document_id = ?", documentId);
        jdbc.update("INSERT INTO documents_versions (document_id, numero_version, nom_fichier, nom_fichier_stocke, chemin_stockage, extension, type_mime, taille_octets, "
                        + "empreinte_sha256, motif_modification, est_version_courante, ajoute_par, created_at) VALUES (?,?,?,?,?,?,?,?,?,?,TRUE,?,NOW())", documentId, v, nom,
                stocke[0], stocke[1], FileUtils.extension(nom), f.getContentType(), f.getSize(), stocke[2], motif, SecurityUtils.utilisateurIdCourant());
        jdbc.update("UPDATE documents SET version_courante = ?, nom_fichier = ?, nom_fichier_stocke = ?, chemin_stockage = ?, extension = ?, type_mime = ?, taille_octets = ?, "
                        + "empreinte_sha256 = ?, updated_at = NOW() WHERE id = ?", v, nom, stocke[0], stocke[1], FileUtils.extension(nom), f.getContentType(), f.getSize(),
                stocke[2], documentId);
        Map<String, Object> r = new LinkedHashMap<>();
        r.put("version", v);
        r.put("empreinte", stocke[2]);
        return r;
    }

    public Fichier fichier(Long documentId, Integer version) {
        Map<String, Object> d = document(documentId);
        Map<String, Object> v = version == null
                ? jdbc.queryForMap("SELECT * FROM documents_versions WHERE document_id = ? AND est_version_courante = TRUE ORDER BY numero_version DESC LIMIT 1", documentId)
                : jdbc.queryForMap("SELECT * FROM documents_versions WHERE document_id = ? AND numero_version = ?", documentId, version);
        Path p = Path.of(String.valueOf(v.get("chemin_stockage")));
        if (!Files.exists(p)) {
            throw new BusinessException("FICHIER", "Fichier introuvable sur le stockage.");
        }
        audit.action("ged", "documents", documentId, ((Number) d.get("entite_id")).longValue(), "CONSULTATION",
                "Téléchargement de " + v.get("nom_fichier") + " (v" + v.get("numero_version") + ")");
        return new Fichier(p, String.valueOf(v.get("nom_fichier")), v.get("type_mime") == null ? "application/octet-stream" : String.valueOf(v.get("type_mime")));
    }

    @Transactional
    public void lier(Long documentId, String table, Long id, String type, String description) {
        Map<String, Object> d = document(documentId);
        jdbc.update("INSERT INTO documents_liaisons (document_id, module_source, table_source, enregistrement_id, type_liaison, description, lie_par, created_at) "
                + "VALUES (?,?,?,?,?,?,?,NOW())", d.get("id"), table.contains("_") ? table.substring(0, table.indexOf('_')) : table, table, id, type, description,
                SecurityUtils.utilisateurIdCourant());
    }

    public List<Map<String, Object>> documentsLies(String table, Long id) {
        return jdbc.queryForList("SELECT d.id, d.code_document, d.titre, d.nom_fichier, d.extension, d.taille_octets, d.version_courante, d.created_at, "
                + "l.type_liaison, l.id AS liaison_id FROM documents_liaisons l JOIN documents d ON d.id = l.document_id WHERE l.table_source = ? AND l.enregistrement_id = ? "
                + "AND l.deleted_at IS NULL AND d.deleted_at IS NULL ORDER BY d.created_at DESC", table, id);
    }

    public List<Map<String, Object>> versions(Long documentId) {
        document(documentId);
        return jdbc.queryForList("SELECT id, numero_version, nom_fichier, taille_octets, empreinte_sha256, motif_modification, est_version_courante, created_at "
                + "FROM documents_versions WHERE document_id = ? ORDER BY numero_version DESC", documentId);
    }

    private void verifier(MultipartFile f, Long categorieId) {
        if (f == null || f.isEmpty()) {
            throw new BusinessException("FICHIER", "Fichier vide.");
        }
        String ext = FileUtils.extension(f.getOriginalFilename());
        if (List.of("exe", "bat", "cmd", "sh", "js", "msi", "jar", "php").contains(ext)) {
            throw new BusinessException("FICHIER", "Type de fichier interdit : ." + ext);
        }
        if (categorieId != null) {
            Map<String, Object> c = jdbc.queryForMap("SELECT extension_autorisees, taille_maximale_octets FROM categories_documents WHERE id = ?", categorieId);
            if (c.get("extension_autorisees") != null && !String.valueOf(c.get("extension_autorisees")).isBlank()
                    && !Arrays.asList(String.valueOf(c.get("extension_autorisees")).toLowerCase().replace(" ", "").split(",")).contains(ext)) {
                throw new BusinessException("FICHIER", "Extension ." + ext + " non autorisée pour cette catégorie (" + c.get("extension_autorisees") + ").");
            }
            if (c.get("taille_maximale_octets") != null && f.getSize() > ((Number) c.get("taille_maximale_octets")).longValue()) {
                throw new BusinessException("FICHIER", "Fichier trop volumineux pour cette catégorie.");
            }
        }
    }

    /** Stocke le fichier : [nom stocké, chemin absolu, empreinte SHA-256]. */
    private String[] stocker(MultipartFile f, Long entite) {
        try {
            LocalDate d = LocalDate.now();
            Path dir = storage.racine().resolve(String.valueOf(entite)).resolve(String.valueOf(d.getYear())).resolve(String.format("%02d", d.getMonthValue()));
            Files.createDirectories(dir);
            String ext = FileUtils.extension(f.getOriginalFilename());
            String nom = UUID.randomUUID() + (ext.isEmpty() ? "" : "." + ext);
            Path cible = dir.resolve(nom).normalize();
            if (!cible.startsWith(storage.racine())) {
                throw new BusinessException("FICHIER", "Chemin de stockage invalide.");
            }
            f.transferTo(cible);
            String sha;
            try (InputStream in = Files.newInputStream(cible)) {
                sha = HashUtils.sha256(in);
            }
            return new String[] {nom, cible.toString(), sha};
        } catch (IOException e) {
            throw new BusinessException("FICHIER", "Enregistrement du fichier impossible : " + e.getMessage());
        }
    }

    private Map<String, Object> document(Long id) {
        List<Map<String, Object>> rs = jdbc.queryForList("SELECT * FROM documents WHERE id = ? AND deleted_at IS NULL", id);
        if (rs.isEmpty()) {
            throw new BusinessException("DOCUMENT", "Document introuvable.");
        }
        scope.verifierEntite(((Number) rs.get(0).get("entite_id")).longValue());
        return rs.get(0);
    }
}
