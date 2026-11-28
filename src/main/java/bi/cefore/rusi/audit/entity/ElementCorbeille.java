// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.audit.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Éléments corbeille — table `elements_corbeille`.
 */
@Entity
@Table(name = "elements_corbeille")
public class ElementCorbeille extends BaseEntity {

    @Column(name = "entite_id")
    private Long entiteId;

    @Column(name = "module", nullable = false)
    private String module;

    @Column(name = "table_origine", nullable = false)
    private String tableOrigine;

    @Column(name = "enregistrement_id", nullable = false)
    private Long enregistrementId;

    @Column(name = "donnees_archivees", columnDefinition = "json")
    private String donneesArchivees;

    @Column(name = "motif_suppression")
    private String motifSuppression;

    @Column(name = "supprime_par")
    private Long supprimePar;

    @Column(name = "date_suppression", nullable = false)
    private LocalDateTime dateSuppression;

    @Column(name = "restaure_par")
    private Long restaurePar;

    @Column(name = "date_restauration")
    private LocalDateTime dateRestauration;

    @Column(name = "statut", nullable = false)
    private String statut = "SUPPRIME";

    @Column(name = "date_purge_prevue")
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
