// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.referentiel.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour numérotations.
 */
public class NumerotationRequest {

    private Long entiteId;

    private Long exerciceComptableId;

    private Long journalId;

    @NotBlank(message = "Type document est obligatoire")
    @Size(max = 50)
    private String typeDocument;

    @Size(max = 30)
    private String prefixe;

    @Size(max = 30)
    private String suffixe;

    private Long dernierNumero;

    private Integer longueurNumero;

    @Size(max = 100)
    private String formatNumero;

    private Boolean actif;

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
