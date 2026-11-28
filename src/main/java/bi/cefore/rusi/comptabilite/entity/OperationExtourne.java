// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.entity;

import bi.cefore.rusi.shared.entity.BaseEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Opérations extourne — table `operations_extourne`.
 */
@Entity
@Table(name = "operations_extourne")
public class OperationExtourne extends BaseEntity {

    @Column(name = "piece_origine_id")
    private Long pieceOrigineId;

    @Column(name = "piece_extourne_id")
    private Long pieceExtourneId;

    @Column(name = "date_extourne", nullable = false)
    private LocalDate dateExtourne;

    @Column(name = "motif", nullable = false)
    private String motif;

    @Column(name = "utilisateur_id")
    private Long utilisateurId;

    @Column(name = "statut", nullable = false)
    private String statut = "ACTIF";

    public Long getPieceOrigineId() {
        return pieceOrigineId;
    }

    public void setPieceOrigineId(Long pieceOrigineId) {
        this.pieceOrigineId = pieceOrigineId;
    }

    public Long getPieceExtourneId() {
        return pieceExtourneId;
    }

    public void setPieceExtourneId(Long pieceExtourneId) {
        this.pieceExtourneId = pieceExtourneId;
    }

    public LocalDate getDateExtourne() {
        return dateExtourne;
    }

    public void setDateExtourne(LocalDate dateExtourne) {
        this.dateExtourne = dateExtourne;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public Long getUtilisateurId() {
        return utilisateurId;
    }

    public void setUtilisateurId(Long utilisateurId) {
        this.utilisateurId = utilisateurId;
    }

    public String getStatut() {
        return statut;
    }

    public void setStatut(String statut) {
        this.statut = statut;
    }
}
