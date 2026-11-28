// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.audit.dto.response;

import java.time.LocalDateTime;

/**
 * Données renvoyées au frontend pour éléments corbeille.
 */
public class ElementCorbeilleResponse {

    private Long id;
    private Long entiteId;
    private String module;
    private String tableOrigine;
    private Long enregistrementId;
    private String donneesArchivees;
    private String motifSuppression;
    private Long supprimePar;
    private LocalDateTime dateSuppression;
    private Long restaurePar;
    private LocalDateTime dateRestauration;
    private String statut;
    private LocalDateTime datePurgePrevue;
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

    public String getModule() {
        return module;
    }

    public void setModule(String module) {
        this.module = module;
    }

    public String getTableOrigine() {
        return tableOrigine;
    }

    public void setTableOrigine(String tableOrigine) {
        this.tableOrigine = tableOrigine;
    }

    public Long getEnregistrementId() {
        return enregistrementId;
    }

    public void setEnregistrementId(Long enregistrementId) {
        this.enregistrementId = enregistrementId;
    }

    public String getDonneesArchivees() {
        return donneesArchivees;
    }

    public void setDonneesArchivees(String donneesArchivees) {
        this.donneesArchivees = donneesArchivees;
    }

    public String getMotifSuppression() {
        return motifSuppression;
    }

    public void setMotifSuppression(String motifSuppression) {
        this.motifSuppression = motifSuppression;
    }

    public Long getSupprimePar() {
        return supprimePar;
    }

    public void setSupprimePar(Long supprimePar) {
        this.supprimePar = supprimePar;
    }

    public LocalDateTime getDateSuppression() {
        return dateSuppression;
    }

    public void setDateSuppression(LocalDateTime dateSuppression) {
        this.dateSuppression = dateSuppression;
    }

    public Long getRestaurePar() {
        return restaurePar;
    }

    public void setRestaurePar(Long restaurePar) {
        this.restaurePar = restaurePar;
    }

    public LocalDateTime getDateRestauration() {
        return dateRestauration;
    }

    public void setDateRestauration(LocalDateTime dateRestauration) {
        this.dateRestauration = dateRestauration;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public LocalDateTime getDatePurgePrevue() {
        return datePurgePrevue;
    }

    public void setDatePurgePrevue(LocalDateTime datePurgePrevue) {
        this.datePurgePrevue = datePurgePrevue;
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
