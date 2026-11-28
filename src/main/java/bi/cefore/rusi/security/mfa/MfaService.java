package bi.cefore.rusi.security.mfa;

import bi.cefore.rusi.shared.util.HashUtils;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.springframework.stereotype.Service;

/**
 * Authentification multifacteur TOTP (RFC 6238) compatible Google Authenticator / Microsoft Authenticator.
 */
@Service
public class MfaService {

    private static final String BASE32 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567";

    public String genererSecret() {
        byte[] b = new byte[20];
        HashUtils.random().nextBytes(b);
        return encoderBase32(b);
    }

    public String uriOtpAuth(String compte, String secret) {
        return "otpauth://totp/CEFORE-RUSI:" + URLEncoder.encode(compte, StandardCharsets.UTF_8) + "?secret=" + secret
                + "&issuer=CEFORE-RUSI&digits=6&period=30";
    }

    public boolean verifier(String secret, String code) {
        if (secret == null || code == null || !code.matches("\\d{6}")) {
            return false;
        }
        long t = System.currentTimeMillis() / 30000L;
        for (long d = -1; d <= 1; d++) {
            if (code.equals(calculer(secret, t + d))) {
                return true;
            }
        }
        return false;
    }

    String calculer(String secret, long compteur) {
        try {
            byte[] cle = decoderBase32(secret);
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(new SecretKeySpec(cle, "HmacSHA1"));
            byte[] h = mac.doFinal(ByteBuffer.allocate(8).putLong(compteur).array());
            int o = h[h.length - 1] & 0xf;
            int bin = ((h[o] & 0x7f) << 24) | ((h[o + 1] & 0xff) << 16) | ((h[o + 2] & 0xff) << 8) | (h[o + 3] & 0xff);
            return String.format("%06d", bin % 1_000_000);
        } catch (Exception e) {
            throw new IllegalStateException(e);
        }
    }

    static String encoderBase32(byte[] data) {
        StringBuilder sb = new StringBuilder();
        int buffer = 0;
        int bits = 0;
        for (byte b : data) {
            buffer = (buffer << 8) | (b & 0xff);
            bits += 8;
            while (bits >= 5) {
                sb.append(BASE32.charAt((buffer >> (bits - 5)) & 31));
                bits -= 5;
            }
        }
        if (bits > 0) {
            sb.append(BASE32.charAt((buffer << (5 - bits)) & 31));
        }
        return sb.toString();
    }

    static byte[] decoderBase32(String s) {
        String in = s.replace("=", "").toUpperCase();
        ByteBuffer out = ByteBuffer.allocate(in.length() * 5 / 8);
        int buffer = 0;
        int bits = 0;
        for (char c : in.toCharArray()) {
            int v = BASE32.indexOf(c);
            if (v < 0) {
                continue;
            }
            buffer = (buffer << 5) | v;
            bits += 5;
            if (bits >= 8) {
                out.put((byte) ((buffer >> (bits - 8)) & 0xff));
                bits -= 8;
            }
        }
        byte[] r = new byte[out.position()];
        out.flip();
        out.get(r);
        return r;
    }
}
