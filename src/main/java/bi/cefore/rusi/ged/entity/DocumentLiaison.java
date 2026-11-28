// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.ged.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Documents liaisons — table `documents_liaisons`.
 */
@Entity
@Table(name = "documents_liaisons")
public class DocumentLiaison extends BaseEntity {

    @Column(name = "document_id", nullable = false)
    private Long documentId;

    @Column(name = "module_source", nullable = false)
    private String moduleSource;

    @Column(name = "table_source", nullable = false)
    private String tableSource;

    @Column(name = "enregistrement_id", nullable = false)
    private Long enregistrementId;

    @Column(name = "type_liaison")
    private String typeLiaison;

    @Column(name = "description")
    private String description;

    @Column(name = "lie_par")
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
