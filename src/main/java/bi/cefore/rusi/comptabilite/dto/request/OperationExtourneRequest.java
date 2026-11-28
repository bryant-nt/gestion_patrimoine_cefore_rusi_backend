// @generated par l'outil de génération CEFORE-RUSI à partir du dictionnaire de données — ne pas modifier à la main
package bi.cefore.rusi.comptabilite.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Données reçues du frontend pour opérations extourne.
 */
public class OperationExtourneRequest {

    private Long pieceOrigineId;

    private Long pieceExtourneId;

    @NotNull(message = "Date extourne est obligatoire")
    private LocalDate dateExtourne;

    @NotBlank(message = "Motif est obligatoire")
    private String motif;

    private Long utilisateurId;

    @Size(max = 30)
    private String statut;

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
