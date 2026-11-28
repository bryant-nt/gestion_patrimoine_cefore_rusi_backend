// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour générations comptables.
 */
public class GenerationComptableRequest {

    private Long entiteId;

    private Long regleComptabilisationId;

    @NotBlank(message = "Source module est obligatoire")
    @Size(max = 50)
    private String sourceModule;

    @NotBlank(message = "Source table est obligatoire")
    @Size(max = 80)
    private String sourceTable;

    @NotNull(message = "Source est obligatoire")
    private Long sourceId;

    private Long pieceComptableId;

    private LocalDateTime dateGeneration;

    @Size(max = 30)
    private String statut;

    private String message;

    private Long generePar;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getRegleComptabilisationId() {
        return regleComptabilisationId;
    }

    public void setRegleComptabilisationId(Long regleComptabilisationId) {
        this.regleComptabilisationId = regleComptabilisationId;
    }

    public String getSourceModule() {
        return sourceModule;
    }

    public void setSourceModule(String sourceModule) {
        this.sourceModule = sourceModule;
    }

    public String getSourceTable() {
        return sourceTable;
    }

    public void setSourceTable(String sourceTable) {
        this.sourceTable = sourceTable;
    }

    public Long getSourceId() {
        return sourceId;
    }

    public void setSourceId(Long sourceId) {
        this.sourceId = sourceId;
    }

    public Long getPieceComptableId() {
        return pieceComptableId;
    }

    public void setPieceComptableId(Long pieceComptableId) {
        this.pieceComptableId = pieceComptableId;
    }

    public LocalDateTime getDateGeneration() {
        return dateGeneration;
    }

    public void setDateGeneration(LocalDateTime dateGeneration) {
        this.dateGeneration = dateGeneration;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Long getGenerePar() {
        return generePar;
    }

    public void setGenerePar(Long generePar) {
        this.generePar = generePar;
    }
}
