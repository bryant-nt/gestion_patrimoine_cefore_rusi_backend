package bi.cefore.rusi.reporting.service;

import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

/**
 * Génération d'états PDF tabulaires (grand livre, balance, journaux, bulletins, états budgétaires…).
 */
@Service
public class PdfReportService {

    private static final Color ENTETE = new Color(15, 76, 92);
    private static final Color ZEBRE = new Color(242, 246, 248);

    /**
     * Colonne d'un état : clé dans la ligne, intitulé, alignement numérique.
     */
    public record Colonne(String cle, String titre, boolean numerique, float largeur) {
        public static Colonne texte(String cle, String titre, float largeur) {
            return new Colonne(cle, titre, false, largeur);
        }

        public static Colonne montant(String cle, String titre) {
            return new Colonne(cle, titre, true, 1.4f);
        }
    }

    public byte[] tableau(String titre, String sousTitre, List<Colonne> colonnes, List<Map<String, Object>> lignes, boolean paysage) {
        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Document doc = new Document(paysage ? PageSize.A4.rotate() : PageSize.A4, 24, 24, 28, 28);
            PdfWriter.getInstance(doc, out);
            doc.open();
            Paragraph t = new Paragraph("CEFORE-RUSI — " + titre, FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14, ENTETE));
            t.setSpacingAfter(4);
            doc.add(t);
            if (sousTitre != null) {
                doc.add(new Paragraph(sousTitre, FontFactory.getFont(FontFactory.HELVETICA, 9)));
            }
            Paragraph g = new Paragraph("Édité le " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")),
                    FontFactory.getFont(FontFactory.HELVETICA, 8, Color.GRAY));
            g.setSpacingAfter(8);
            doc.add(g);
            float[] w = new float[colonnes.size()];
            for (int i = 0; i < w.length; i++) {
                w[i] = colonnes.get(i).largeur();
            }
            PdfPTable table = new PdfPTable(w);
            table.setWidthPercentage(100);
            table.setHeaderRows(1);
            Font fh = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, Color.WHITE);
            Font fc = FontFactory.getFont(FontFactory.HELVETICA, 7.5f);
            for (Colonne c : colonnes) {
                PdfPCell cell = new PdfPCell(new Phrase(c.titre(), fh));
                cell.setBackgroundColor(ENTETE);
                cell.setPadding(4);
                cell.setHorizontalAlignment(c.numerique() ? Element.ALIGN_RIGHT : Element.ALIGN_LEFT);
                table.addCell(cell);
            }
            int i = 0;
            for (Map<String, Object> l : lignes) {
                boolean total = Boolean.TRUE.equals(l.get("_total"));
                for (Colonne c : colonnes) {
                    PdfPCell cell = new PdfPCell(new Phrase(format(l.get(c.cle()), c.numerique()),
                            total ? FontFactory.getFont(FontFactory.HELVETICA_BOLD, 7.5f) : fc));
                    cell.setPadding(3);
                    cell.setHorizontalAlignment(c.numerique() ? Element.ALIGN_RIGHT : Element.ALIGN_LEFT);
                    if (total) {
                        cell.setBackgroundColor(new Color(220, 232, 236));
                    } else if (i % 2 == 1) {
                        cell.setBackgroundColor(ZEBRE);
                    }
                    table.addCell(cell);
                }
                i++;
            }
            doc.add(table);
            doc.close();
            return out.toByteArray();
        } catch (Exception e) {
            throw new IllegalStateException("Génération PDF impossible", e);
        }
    }

    public ResponseEntity<byte[]> reponse(byte[] pdf, String nom) {
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + nom + ".pdf\"")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }

    static String format(Object v, boolean num) {
        if (v == null) {
            return "";
        }
        if (num && (v instanceof Number)) {
            DecimalFormat df = new DecimalFormat("#,##0.##", DecimalFormatSymbols.getInstance(Locale.FRANCE));
            return df.format(v instanceof BigDecimal ? (BigDecimal) v : new BigDecimal(String.valueOf(v)));
        }
        return String.valueOf(v);
    }
}
