// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

/**
 * Journaux comptables — table `journaux_comptables`.
 */
@Entity
@Table(name = "journaux_comptables")
public class JournalComptable extends BaseEntity {

    @Column(name = "entite_id")
    private Long entiteId;

    @Column(name = "code", nullable = false)
    private String code;

    @Column(name = "libelle", nullable = false)
    private String libelle;

    @Column(name = "type_journal", nullable = false)
    private String typeJournal;

    @Column(name = "compte_contrepartie_id")
    private Long compteContrepartieId;

    @Column(name = "numerotation_id")
    private Long numerotationId;

    @Column(name = "est_automatique", nullable = false)
    private Boolean estAutomatique = Boolean.FALSE;

    @Column(name = "est_actif", nullable = false)
    private Boolean estActif = Boolean.TRUE;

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

    public String getTypeJournal() {
        return typeJournal;
    }

    public void setTypeJournal(String typeJournal) {
        this.typeJournal = typeJournal;
    }

    public Long getCompteContrepartieId() {
        return compteContrepartieId;
    }

    public void setCompteContrepartieId(Long compteContrepartieId) {
        this.compteContrepartieId = compteContrepartieId;
    }

    public Long getNumerotationId() {
        return numerotationId;
    }

    public void setNumerotationId(Long numerotationId) {
        this.numerotationId = numerotationId;
    }

    public Boolean getEstAutomatique() {
        return estAutomatique;
    }

    public void setEstAutomatique(Boolean estAutomatique) {
        this.estAutomatique = estAutomatique;
    }

    public Boolean getEstActif() {
        return estActif;
    }

    public void setEstActif(Boolean estActif) {
        this.estActif = estActif;
    }
}
