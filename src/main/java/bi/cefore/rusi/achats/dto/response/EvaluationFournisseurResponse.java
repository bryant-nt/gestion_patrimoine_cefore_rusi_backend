// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour évaluations fournisseurs.
 */
public class EvaluationFournisseurResponse {

    private Long id;
    private Long entiteId;
    private Long fournisseurId;
    private Long commandeAchatId;
    private Long contratFournisseurId;
    private LocalDate dateEvaluation;
    private BigDecimal qualiteProduitsServices;
    private BigDecimal respectDelais;
    private BigDecimal respectConditions;
    private BigDecimal rapportQualitePrix;
    private BigDecimal noteGlobale;
    private String appreciation;
    private String pointsForts;
    private String pointsFaibles;
    private String recommandations;
    private Long evaluePar;
    private String statut;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long createdBy;
    private Long updatedBy;
    private Long version;
    private LocalDateTime deletedAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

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

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public Long getUpdatedBy() {
        return updatedBy;
    }

    public void setUpdatedBy(Long updatedBy) {
        this.updatedBy = updatedBy;
    }

    public Long getVersion() {
        return version;
    }

    public void setVersion(Long version) {
        this.version = version;
    }

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

    public void setDeletedAt(LocalDateTime deletedAt) {
        this.deletedAt = deletedAt;
    }
}
