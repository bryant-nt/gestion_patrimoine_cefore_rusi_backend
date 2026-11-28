// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Lettrages — table `lettrages`.
 */
@Entity
@Table(name = "lettrages")
public class Lettrage extends BaseEntity {

    @Column(name = "entite_id")
    private Long entiteId;

    @Column(name = "compte_comptable_id")
    private Long compteComptableId;

    @Column(name = "code_lettrage", nullable = false)
    private String codeLettrage;

    @Column(name = "date_lettrage", nullable = false)
    private LocalDate dateLettrage;

    @Column(name = "type_lettrage", nullable = false)
    private String typeLettrage;

    @Column(name = "statut", nullable = false)
    private String statut = "ACTIF";

    @Column(name = "utilisateur_id")
    private Long utilisateurId;

    public Long getEntiteId() {
        return entiteId;
    }

    public void setEntiteId(Long entiteId) {
        this.entiteId = entiteId;
    }

    public Long getCompteComptableId() {
        return compteComptableId;
    }

    public void setCompteComptableId(Long compteComptableId) {
        this.compteComptableId = compteComptableId;
    }

    public String getCodeLettrage() {
        return codeLettrage;
    }

    public void setCodeLettrage(String codeLettrage) {
        this.codeLettrage = codeLettrage;
    }

    public LocalDate getDateLettrage() {
        return dateLettrage;
    }

    public void setDateLettrage(LocalDate dateLettrage) {
        this.dateLettrage = dateLettrage;
    }

    public String getTypeLettrage() {
        return typeLettrage;
    }

    public void setTypeLettrage(String typeLettrage) {
        this.typeLettrage = typeLettrage;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }

    public Long getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(Long utilisateurId) {
        this.utilisateurId = utilisateurId;
    }
}
