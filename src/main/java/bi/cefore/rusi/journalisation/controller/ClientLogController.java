package bi.cefore.rusi.journalisation.controller;

import bi.cefore.rusi.journalisation.dto.request.ClientLogRequest;
import bi.cefore.rusi.journalisation.service.JournalisationService;
import bi.cefore.rusi.security.authorization.PermissionChecker;
import bi.cefore.rusi.shared.context.RequestContext;
import bi.cefore.rusi.shared.exception.BusinessException;
import bi.cefore.rusi.shared.response.ApiResponse;
import bi.cefore.rusi.shared.util.JsonUtils;
import bi.cefore.rusi.shared.util.SecurityUtils;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Réception des journaux du frontend (POST /api/v1/journaux/client) : authentification,
 * limitation de débit (60 / minute / utilisateur), taille maximale et niveau minimal.
 */
@RestController
@RequestMapping("/api/v1/journaux")
@Tag(name = "Journaux applicatifs — Frontend")
public class ClientLogController {

    private static final int LIMITE_PAR_MINUTE = 60;
    private final JournalisationService journal;
    private final PermissionChecker perm;
    private final RequestContext ctx;
    private final Map<Long, long[]> compteurs = new ConcurrentHashMap<>();

    public ClientLogController(JournalisationService journal, PermissionChecker perm, RequestContext ctx) {
        this.journal = journal;
        this.perm = perm;
        this.ctx = ctx;
    }

    @PostMapping("/client")
    public ApiResponse<Void> recevoir(@Valid @RequestBody ClientLogRequest req) {
        perm.exigerAuthentification();
        Long uid = SecurityUtils.utilisateurIdCourant();
        long minute = System.currentTimeMillis() / 60000L;
        long[] c = compteurs.compute(uid, (k, v) -> v == null || v[0] != minute ? new long[] {minute, 1} : new long[] {minute, v[1] + 1});
        if (c[1] > LIMITE_PAR_MINUTE) {
            throw new BusinessException("LIMITE", "Trop de journaux envoyés : réessayez dans une minute.");
        }
        JournalisationService.Entree e = new JournalisationService.Entree();
        e.source = "FRONTEND";
        e.niveau = req.getNiveau() == null ? "ERROR" : req.getNiveau();
        e.composant = req.getComposant() == null ? "angular" : req.getComposant();
        e.module = "frontend";
        e.evenement = req.getEvenement() == null ? "ERREUR_UI" : req.getEvenement();
        e.message = req.getMessage();
        e.stackTrace = req.getStackTrace();
        e.url = req.getRoute();
        e.correlationId = req.getCorrelationId();
        e.version = req.getVersion();
        e.utilisateurId = uid;
        e.entiteId = SecurityUtils.entiteIdCourante();
        e.adresseIp = ctx.adresseIp();
        e.userAgent = ctx.userAgent();
        e.contexteJson = req.getContexte() == null ? null : JsonUtils.normaliser(req.getContexte());
        journal.ecrireAsync(e);
        return ApiResponse.ok(null);
    }
}
