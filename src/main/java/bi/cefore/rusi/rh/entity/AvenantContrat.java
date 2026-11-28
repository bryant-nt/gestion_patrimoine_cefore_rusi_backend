// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.rh.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Avenants contrats — table `avenants_contrats`.
 */
@Entity
@Table(name = "avenants_contrats")
public class AvenantContrat extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "contrat_id", nullable = false)
    private Long contratId;

    @Column(name = "numero_avenant", nullable = false)
    private String numeroAvenant;

    @Column(name = "date_signature")
    private LocalDate dateSignature;

    @Column(name = "date_effet", nullable = false)
    private LocalDate dateEffet;

    @Column(name = "nouvel_intitule_poste")
    private String nouvelIntitulePoste;

    @Column(name = "nouveau_salaire_base")
    private BigDecimal nouveauSalaireBase;

    @Column(name = "nouvelle_date_fin")
    private LocalDate nouvelleDateFin;

    @Column(name = "motif", nullable = false)
    private String motif;

    @Column(name = "document_avenant")
    private String documentAvenant;

    @Column(name = "statut", nullable = false)
    private String statut = "BROUILLON";

    @Column(name = "approuve_par")
    private Long approuvePar;

    @Column(name = "date_approbation")
    private LocalDateTime dateApprobation;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getContratId() {
        return contratId;
    }

    public void setContratId(Long contratId) {
        this.contratId = contratId;
    }

    public String getNumeroAvenant() {
        return numeroAvenant;
    }

    public void setNumeroAvenant(String numeroAvenant) {
        this.numeroAvenant = numeroAvenant;
    }

    public LocalDate getDateSignature() {
        return dateSignature;
    }

    public void setDateSignature(LocalDate dateSignature) {
        this.dateSignature = dateSignature;
    }

    public LocalDate getDateEffet() {
        return dateEffet;
    }

    public void setDateEffet(LocalDate dateEffet) {
        this.dateEffet = dateEffet;
    }

    public String getNouvelIntitulePoste() {
        return nouvelIntitulePoste;
    }

    public void setNouvelIntitulePoste(String nouvelIntitulePoste) {
        this.nouvelIntitulePoste = nouvelIntitulePoste;
    }

    public BigDecimal getNouveauSalaireBase() {
        return nouveauSalaireBase;
    }

    public void setNouveauSalaireBase(BigDecimal nouveauSalaireBase) {
        this.nouveauSalaireBase = nouveauSalaireBase;
    }

    public LocalDate getNouvelleDateFin() {
        return nouvelleDateFin;
    }

    public void setNouvelleDateFin(LocalDate nouvelleDateFin) {
        this.nouvelleDateFin = nouvelleDateFin;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public String getDocumentAvenant() {
        return documentAvenant;
    }

    public void setDocumentAvenant(String documentAvenant) {
        this.documentAvenant = documentAvenant;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getApprouvePar() {
        return approuvePar;
    }

    public void setApprouvePar(Long approuvePar) {
        this.approuvePar = approuvePar;
    }

    public LocalDateTime getDateApprobation() {
        return dateApprobation;
    }

    public void setDateApprobation(LocalDateTime dateApprobation) {
        this.dateApprobation = dateApprobation;
    }
}
