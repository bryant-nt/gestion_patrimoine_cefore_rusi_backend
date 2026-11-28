// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Règles comptabilisation — table `regles_comptabilisation`.
 */
@Entity
@Table(name = "regles_comptabilisation")
public class RegleComptabilisation extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "source_module", nullable = false)
    private String sourceModule;

    @Column(name = "type_operation", nullable = false)
    private String typeOperation;

    @Column(name = "journal_id")
    private Long journalId;

    @Column(name = "description")
    private String description;

    @Column(name = "comptabilisation_automatique", nullable = false)
    private Boolean comptabilisationAutomatique = Boolean.FALSE;

    @Column(name = "statut", nullable = false)
    private String statut = "ACTIF";

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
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

    public String getSourceModule() {
        return sourceModule;
    }

    public void setSourceModule(String sourceModule) {
        this.sourceModule = sourceModule;
    }

    public String getTypeOperation() {
        return typeOperation;
    }

    public void setTypeOperation(String typeOperation) {
        this.typeOperation = typeOperation;
    }

    public Long getJournalId() {
        return journalId;
    }

    public void setJournalId(Long journalId) {
        this.journalId = journalId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Boolean getComptabilisationAutomatique() {
        return comptabilisationAutomatique;
    }

    public void setComptabilisationAutomatique(Boolean comptabilisationAutomatique) {
        this.comptabilisationAutomatique = comptabilisationAutomatique;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
