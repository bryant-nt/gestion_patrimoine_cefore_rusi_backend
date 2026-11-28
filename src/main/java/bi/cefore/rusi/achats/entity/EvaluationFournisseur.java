// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.achats.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Évaluations fournisseurs — table `evaluations_fournisseurs`.
 */
@Entity
@Table(name = "evaluations_fournisseurs")
public class EvaluationFournisseur extends BaseEntity {

    @Column(name = "entite_id", nullable = false)
    private Long entiteId;

    @Column(name = "fournisseur_id", nullable = false)
    private Long fournisseurId;

    @Column(name = "commande_achat_id")
    private Long commandeAchatId;

    @Column(name = "contrat_fournisseur_id")
    private Long contratFournisseurId;

    @Column(name = "date_evaluation", nullable = false)
    private LocalDate dateEvaluation;

    @Column(name = "qualite_produits_services")
    private BigDecimal qualiteProduitsServices;

    @Column(name = "respect_delais")
    private BigDecimal respectDelais;

    @Column(name = "respect_conditions")
    private BigDecimal respectConditions;

    @Column(name = "rapport_qualite_prix")
    private BigDecimal rapportQualitePrix;

    @Column(name = "note_globale")
    private BigDecimal noteGlobale;

    @Column(name = "appreciation")
    private String appreciation;

    @Column(name = "points_forts")
    private String pointsForts;

    @Column(name = "points_faibles")
    private String pointsFaibles;

    @Column(name = "recommandations")
    private String recommandations;

    @Column(name = "evalue_par", nullable = false)
    private Long evaluePar;

    @Column(name = "statut", nullable = false)
    private String statut = "BROUILLON";

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getFournisseurId() {
        return fournisseurId;
    }

    public void setFournisseurId(Long fournisseurId) {
        this.fournisseurId = fournisseurId;
    }

    public Long getCommandeAchatId() {
        return commandeAchatId;
    }

    public void setCommandeAchatId(Long commandeAchatId) {
        this.commandeAchatId = commandeAchatId;
    }

    public Long getContratFournisseurId() {
        return contratFournisseurId;
    }

    public void setContratFournisseurId(Long contratFournisseurId) {
        this.contratFournisseurId = contratFournisseurId;
    }

    public LocalDate getDateEvaluation() {
        return dateEvaluation;
    }

    public void setDateEvaluation(LocalDate dateEvaluation) {
        this.dateEvaluation = dateEvaluation;
    }

    public BigDecimal getQualiteProduitsServices() {
        return qualiteProduitsServices;
    }

    public void setQualiteProduitsServices(BigDecimal qualiteProduitsServices) {
        this.qualiteProduitsServices = qualiteProduitsServices;
    }

    public BigDecimal getRespectDelais() {
        return respectDelais;
    }

    public void setRespectDelais(BigDecimal respectDelais) {
        this.respectDelais = respectDelais;
    }

    public BigDecimal getRespectConditions() {
        return respectConditions;
    }

    public void setRespectConditions(BigDecimal respectConditions) {
        this.respectConditions = respectConditions;
    }

    public BigDecimal getRapportQualitePrix() {
        return rapportQualitePrix;
    }

    public void setRapportQualitePrix(BigDecimal rapportQualitePrix) {
        this.rapportQualitePrix = rapportQualitePrix;
    }

    public BigDecimal getNoteGlobale() {
        return noteGlobale;
    }

    public void setNoteGlobale(BigDecimal noteGlobale) {
        this.noteGlobale = noteGlobale;
    }

    public String getAppreciation() {
        return appreciation;
    }

    public void setAppreciation(String appreciation) {
        this.appreciation = appreciation;
    }

    public String getPointsForts() {
        return pointsForts;
    }

    public void setPointsForts(String pointsForts) {
        this.pointsForts = pointsForts;
    }

    public String getPointsFaibles() {
        return pointsFaibles;
    }

    public void setPointsFaibles(String pointsFaibles) {
        this.pointsFaibles = pointsFaibles;
    }

    public String getRecommandations() {
        return recommandations;
    }

    public void setRecommandations(String recommandations) {
        this.recommandations = recommandations;
    }

    public Long getEvaluePar() {
        return evaluePar;
    }

    public void setEvaluePar(Long evaluePar) {
        this.evaluePar = evaluePar;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
