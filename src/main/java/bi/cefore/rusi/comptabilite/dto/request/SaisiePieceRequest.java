package bi.cefore.rusi.comptabilite.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Saisie d'une pièce comptable multi-lignes (saisie par journal, comme dans Sage).
 */
public record SaisiePieceRequest(
        Long id,
        @NotNull(message = "Le journal est obligatoire") Long journalId,
        @NotNull(message = "La date est obligatoire") LocalDate datePiece,
        @NotBlank(message = "Le libellé est obligatoire") @Size(max = 255) String libelle,
        @Size(max = 100) String referenceExterne,
        @Size(max = 50) String typePiece,
        Long deviseId,
        LocalDate dateEcheance,
        @Valid @NotNull List<Ligne> lignes) {

    /**
     * Ligne d'écriture.
     */
    public record Ligne(
            @NotNull(message = "Le compte est obligatoire") Long compteComptableId,
            Long tiersId,
            @Size(max = 255) String libelle,
            BigDecimal debit,
            BigDecimal credit,
            Long projetId,
            Long centreCoutId,
            Long axeAnalytiqueId,
            LocalDate dateEcheance,
            @Size(max = 100) String reference,
            Long deviseId,
            BigDecimal montantDevise,
            BigDecimal tauxChange,
            BigDecimal quantite) {
    }
}
