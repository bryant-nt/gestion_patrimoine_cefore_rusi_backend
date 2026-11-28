// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour évaluations fournisseurs.
 */
public class EvaluationFournisseurRequest {

    private Long entiteId;

    @NotNull(message = "Fournisseur est obligatoire")
    private Long fournisseurId;

    private Long commandeAchatId;

    private Long contratFournisseurId;

    @NotNull(message = "Date evaluation est obligatoire")
    private LocalDate dateEvaluation;

    private BigDecimal qualiteProduitsServices;

    private BigDecimal respectDelais;

    private BigDecimal respectConditions;

    private BigDecimal rapportQualitePrix;

    private BigDecimal noteGlobale;

    @Size(max = 30)
    private String appreciation;

    private String pointsForts;

    private String pointsFaibles;

    private String recommandations;

    private Long evaluePar;

    @Size(max = 30)
    private String statut;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getFournisseurId() {
        return fournisseurId;
    }

    public void setFournisseurId(Long fournisseurId) {
        this.fournisseurId = fournisseurId;
    }

    public Long getCommandeAchatId() {
        return commandeAchatId;
    }

    public void setCommandeAchatId(Long commandeAchatId) {
        this.commandeAchatId = commandeAchatId;
    }

    public Long getContratFournisseurId() {
        return contratFournisseurId;
    }

    public void setContratFournisseurId(Long contratFournisseurId) {
        this.contratFournisseurId = contratFournisseurId;
    }

    public LocalDate getDateEvaluation() {
        return dateEvaluation;
    }

    public void setDateEvaluation(LocalDate dateEvaluation) {
        this.dateEvaluation = dateEvaluation;
    }

    public BigDecimal getQualiteProduitsServices() {
        return qualiteProduitsServices;
    }

    public void setQualiteProduitsServices(BigDecimal qualiteProduitsServices) {
        this.qualiteProduitsServices = qualiteProduitsServices;
    }

    public BigDecimal getRespectDelais() {
        return respectDelais;
    }

    public void setRespectDelais(BigDecimal respectDelais) {
        this.respectDelais = respectDelais;
    }

    public BigDecimal getRespectConditions() {
        return respectConditions;
    }

    public void setRespectConditions(BigDecimal respectConditions) {
        this.respectConditions = respectConditions;
    }

    public BigDecimal getRapportQualitePrix() {
        return rapportQualitePrix;
    }

    public void setRapportQualitePrix(BigDecimal rapportQualitePrix) {
        this.rapportQualitePrix = rapportQualitePrix;
    }

    public BigDecimal getNoteGlobale() {
        return noteGlobale;
    }

    public void setNoteGlobale(BigDecimal noteGlobale) {
        this.noteGlobale = noteGlobale;
    }

    public String getAppreciation() {
        return appreciation;
    }

    public void setAppreciation(String appreciation) {
        this.appreciation = appreciation;
    }

    public String getPointsForts() {
        return pointsForts;
    }

    public void setPointsForts(String pointsForts) {
        this.pointsForts = pointsForts;
    }

    public String getPointsFaibles() {
        return pointsFaibles;
    }

    public void setPointsFaibles(String pointsFaibles) {
        this.pointsFaibles = pointsFaibles;
    }

    public String getRecommandations() {
        return recommandations;
    }

    public void setRecommandations(String recommandations) {
        this.recommandations = recommandations;
    }

    public Long getEvaluePar() {
        return evaluePar;
    }

    public void setEvaluePar(Long evaluePar) {
        this.evaluePar = evaluePar;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
