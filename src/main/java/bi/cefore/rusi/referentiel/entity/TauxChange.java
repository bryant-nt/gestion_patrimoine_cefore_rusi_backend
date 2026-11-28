// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Taux change — table `taux_change`.
 */
@Entity
@Table(name = "taux_change")
public class TauxChange extends BaseEntity {

    @Column(name = "devise_source_id")
    private Long deviseSourceId;

    @Column(name = "devise_cible_id")
    private Long deviseCibleId;

    @Column(name = "taux", nullable = false)
    private BigDecimal taux;

    @Column(name = "date_application", nullable = false)
    private LocalDate dateApplication;

    @Column(name = "source_taux")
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
