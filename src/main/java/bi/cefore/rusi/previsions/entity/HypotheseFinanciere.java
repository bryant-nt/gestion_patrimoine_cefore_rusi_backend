// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.previsions.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Hypothèses financières — table `hypotheses_financieres`.
 */
@Entity
@Table(name = "hypotheses_financieres")
public class HypotheseFinanciere extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "projet_prevision_id")
    private Long projetPrevisionId;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "description")
    private String description;

    @Column(name = "type_hypothese", nullable = false)
    private String typeHypothese;

    @Column(name = "valeur", nullable = false)
    private BigDecimal valeur;

    @Column(name = "unite")
    private String unite;

    @Column(name = "devise_id")
    private Long deviseId;

    @Column(name = "date_debut_application")
    private LocalDate dateDebutApplication;

    @Column(name = "date_fin_application")
    private LocalDate dateFinApplication;

    @Column(name = "source_information")
    private String sourceInformation;

    @Column(name = "est_validee", nullable = false)
    private Boolean estValidee = Boolean.FALSE;

    @Column(name = "validee_par")
    private Long valideePar;

    @Column(name = "numero_version", nullable = false)
    private Integer numeroVersion = Integer.valueOf(1);

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getProjetPrevisionId() {
        return projetPrevisionId;
    }

    public void setProjetPrevisionId(Long projetPrevisionId) {
        this.projetPrevisionId = projetPrevisionId;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getTypeHypothese() {
        return typeHypothese;
    }

    public void setTypeHypothese(String typeHypothese) {
        this.typeHypothese = typeHypothese;
    }

    public BigDecimal getValeur() {
        return valeur;
    }

    public void setValeur(BigDecimal valeur) {
        this.valeur = valeur;
    }

    public String getUnite() {
        return unite;
    }

    public void setUnite(String unite) {
        this.unite = unite;
    }

    public Long getDeviseId() {
        return deviseId;
    }

    public void setDeviseId(Long deviseId) {
        this.deviseId = deviseId;
    }

    public LocalDate getDateDebutApplication() {
        return dateDebutApplication;
    }

    public void setDateDebutApplication(LocalDate dateDebutApplication) {
        this.dateDebutApplication = dateDebutApplication;
    }

    public LocalDate getDateFinApplication() {
        return dateFinApplication;
    }

    public void setDateFinApplication(LocalDate dateFinApplication) {
        this.dateFinApplication = dateFinApplication;
    }

    public String getSourceInformation() {
        return sourceInformation;
    }

    public void setSourceInformation(String sourceInformation) {
        this.sourceInformation = sourceInformation;
    }

    public Boolean getEstValidee() {
        return estValidee;
    }

    public void setEstValidee(Boolean estValidee) {
        this.estValidee = estValidee;
    }

    public Long getValideePar() {
        return valideePar;
    }

    public void setValideePar(Long valideePar) {
        this.valideePar = valideePar;
    }

    public Integer getNumeroVersion() {
        return numeroVersion;
    }

    public void setNumeroVersion(Integer numeroVersion) {
        this.numeroVersion = numeroVersion;
    }
}
