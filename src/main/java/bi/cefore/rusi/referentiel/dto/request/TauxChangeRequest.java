// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour taux change.
 */
public class TauxChangeRequest {

    private Long deviseSourceId;

    private Long deviseCibleId;

    @NotNull(message = "Taux est obligatoire")
    private BigDecimal taux;

    private LocalDate dateApplication;

    @Size(max = 100)
    private String sourceTaux;

    public Long getDeviseSourceId() {
        return deviseSourceId;
    }

    public void setDeviseSourceId(Long deviseSourceId) {
        this.deviseSourceId = deviseSourceId;
    }

    public Long getDeviseCibleId() {
        return deviseCibleId;
    }

    public void setDeviseCibleId(Long deviseCibleId) {
        this.deviseCibleId = deviseCibleId;
    }

    public BigDecimal getTaux() {
        return taux;
    }

    public void setTaux(BigDecimal taux) {
        this.taux = taux;
    }

    public LocalDate getDateApplication() {
        return dateApplication;
    }

    public void setDateApplication(LocalDate dateApplication) {
        this.dateApplication = dateApplication;
    }

    public String getSourceTaux() {
        return sourceTaux;
    }

    public void setSourceTaux(String sourceTaux) {
        this.sourceTaux = sourceTaux;
    }
}
