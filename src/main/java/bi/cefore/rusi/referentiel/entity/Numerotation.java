// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Numérotations — table `numerotations`.
 */
@Entity
@Table(name = "numerotations")
public class Numerotation extends BaseEntity {

    @Column(name = "entite_id")
    private Long entiteId;

    @Column(name = "exercice_comptable_id")
    private Long exerciceComptableId;

    @Column(name = "journal_id")
    private Long journalId;

    @Column(name = "type_document", nullable = false)
    private String typeDocument;

    @Column(name = "prefixe")
    private String prefixe;

    @Column(name = "suffixe")
    private String suffixe;

    @Column(name = "dernier_numero", nullable = false)
    private Long dernierNumero = Long.valueOf(0L);

    @Column(name = "longueur_numero", nullable = false)
    private Integer longueurNumero = Integer.valueOf(5);

    @Column(name = "format_numero")
    private String formatNumero;

    @Column(name = "actif", nullable = false)
    private Boolean actif = Boolean.TRUE;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getExerciceComptableId() {
        return exerciceComptableId;
    }

    public void setExerciceComptableId(Long exerciceComptableId) {
        this.exerciceComptableId = exerciceComptableId;
    }

    public Long getJournalId() {
        return journalId;
    }

    public void setJournalId(Long journalId) {
        this.journalId = journalId;
    }

    public String getTypeDocument() {
        return typeDocument;
    }

    public void setTypeDocument(String typeDocument) {
        this.typeDocument = typeDocument;
    }

    public String getPrefixe() {
        return prefixe;
    }

    public void setPrefixe(String prefixe) {
        this.prefixe = prefixe;
    }

    public String getSuffixe() {
        return suffixe;
    }

    public void setSuffixe(String suffixe) {
        this.suffixe = suffixe;
    }

    public Long getDernierNumero() {
        return dernierNumero;
    }

    public void setDernierNumero(Long dernierNumero) {
        this.dernierNumero = dernierNumero;
    }

    public Integer getLongueurNumero() {
        return longueurNumero;
    }

    public void setLongueurNumero(Integer longueurNumero) {
        this.longueurNumero = longueurNumero;
    }

    public String getFormatNumero() {
        return formatNumero;
    }

    public void setFormatNumero(String formatNumero) {
        this.formatNumero = formatNumero;
    }

    public Boolean getActif() {
        return actif;
    }

    public void setActif(Boolean actif) {
        this.actif = actif;
    }
}
