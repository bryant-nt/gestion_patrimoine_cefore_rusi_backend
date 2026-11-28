package bi.cefore.rusi.shared.security;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/**
 * Chiffrement AES-256-GCM des colonnes sensibles (numéros de compte bancaires, IBAN).
 * La clé est hors base (variable d'environnement CEFORE_ENCRYPTION_KEY).
 */
@Converter
public class ChiffrementConverter implements AttributeConverter<String, String> {

    private static final String PREFIXE = "ENC:";
    private static final SecureRandom RANDOM = new SecureRandom();
    private static volatile byte[] cle;

    public static void definirCle(byte[] k) {
        cle = k;
    }

    @Override
    public String convertToDatabaseColumn(String clair) {
        if (clair == null || clair.isEmpty() || cle == null) {
            return clair;
        }
        try {
            byte[] iv = new byte[12];
            RANDOM.nextBytes(iv);
            Cipher c = Cipher.getInstance("AES/GCM/NoPadding");
            c.init(Cipher.ENCRYPT_MODE, new SecretKeySpec(cle, "AES"), new GCMParameterSpec(128, iv));
            byte[] ct = c.doFinal(clair.getBytes(StandardCharsets.UTF_8));
            ByteBuffer bb = ByteBuffer.allocate(iv.length + ct.length);
            bb.put(iv).put(ct);
            return PREFIXE + Base64.getEncoder().encodeToString(bb.array());
        } catch (Exception e) {
            throw new IllegalStateException("Chiffrement impossible", e);
        }
    }

    @Override
    public String convertToEntityAttribute(String stocke) {
        if (stocke == null || !stocke.startsWith(PREFIXE) || cle == null) {
            return stocke;
        }
        try {
            byte[] all = Base64.getDecoder().decode(stocke.substring(PREFIXE.length()));
            Cipher c = Cipher.getInstance("AES/GCM/NoPadding");
            c.init(Cipher.DECRYPT_MODE, new SecretKeySpec(cle, "AES"), new GCMParameterSpec(128, all, 0, 12));
            byte[] pt = c.doFinal(all, 12, all.length - 12);
            return new String(pt, StandardCharsets.UTF_8);
        } catch (Exception e) {
            return "********";
        }
    }
}
