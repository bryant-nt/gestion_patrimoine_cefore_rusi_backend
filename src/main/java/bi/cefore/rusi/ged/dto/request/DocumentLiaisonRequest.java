// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ged.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour documents liaisons.
 */
public class DocumentLiaisonRequest {

    @NotNull(message = "Document est obligatoire")
    private Long documentId;

    @NotBlank(message = "Module source est obligatoire")
    @Size(max = 80)
    private String moduleSource;

    @NotBlank(message = "Table source est obligatoire")
    @Size(max = 100)
    private String tableSource;

    @NotNull(message = "Enregistrement est obligatoire")
    private Long enregistrementId;

    @Size(max = 50)
    private String typeLiaison;

    private String description;

    private Long liePar;

    public Long getDocumentId() {
        return documentId;
    }

    public void setDocumentId(Long documentId) {
        this.documentId = documentId;
    }

    public String getModuleSource() {
        return moduleSource;
    }

    public void setModuleSource(String moduleSource) {
        this.moduleSource = moduleSource;
    }

    public String getTableSource() {
        return tableSource;
    }

    public void setTableSource(String tableSource) {
        this.tableSource = tableSource;
    }

    public Long getEnregistrementId() {
        return enregistrementId;
    }

    public void setEnregistrementId(Long enregistrementId) {
        this.enregistrementId = enregistrementId;
    }

    public String getTypeLiaison() {
        return typeLiaison;
    }

    public void setTypeLiaison(String typeLiaison) {
        this.typeLiaison = typeLiaison;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getLiePar() {
        return liePar;
    }

    public void setLiePar(Long liePar) {
        this.liePar = liePar;
    }
}
