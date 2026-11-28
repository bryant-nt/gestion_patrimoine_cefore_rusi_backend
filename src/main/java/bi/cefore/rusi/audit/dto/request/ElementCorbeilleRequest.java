// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.audit.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour éléments corbeille.
 */
public class ElementCorbeilleRequest {

    private Long entiteId;

    @NotBlank(message = "Module est obligatoire")
    @Size(max = 100)
    private String module;

    @NotBlank(message = "Table origine est obligatoire")
    @Size(max = 100)
    private String tableOrigine;

    @NotNull(message = "Enregistrement est obligatoire")
    private Long enregistrementId;

    private String donneesArchivees;

    private String motifSuppression;

    private Long supprimePar;

    private LocalDateTime dateSuppression;

    private Long restaurePar;

    private LocalDateTime dateRestauration;

    @Pattern(regexp = "SUPPRIME|RESTAURE|PURGE", message = "Valeurs autorisées : SUPPRIME, RESTAURE, PURGE")
    private String statut;

    private LocalDateTime datePurgePrevue;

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
}
