package bi.cefore.rusi.comptabilite.enums;

/**
 * Cycle de vie d'une pièce comptable (cahier §8.4).
 */
public enum StatutPieceComptable {
    BROUILLON, SOUMISE, CONTROLEE, APPROUVEE, COMPTABILISEE, REJETEE, EXTOURNEE, ARCHIVEE;

    public boolean estModifiable() {
        return this == BROUILLON || this == REJETEE;
    }

    public boolean estDefinitive() {
        return this == COMPTABILISEE || this == EXTOURNEE || this == ARCHIVEE;
    }
}
