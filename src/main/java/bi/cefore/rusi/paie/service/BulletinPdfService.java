package bi.cefore.rusi.paie.service;

import bi.cefore.rusi.security.authorization.DataScopeService;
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
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

/**
 * Bulletin de paie au format PDF (gains, retenues, cotisations patronales, net à payer, coût employeur).
 */
@Service
public class BulletinPdfService {

    private static final Color BLEU = new Color(15, 76, 92);
    private final JdbcTemplate jdbc;
    private final DataScopeService scope;

    public BulletinPdfService(JdbcTemplate jdbc, DataScopeService scope) {
        this.jdbc = jdbc;
        this.scope = scope;
    }

    public byte[] generer(Long bulletinId) {
        Map<String, Object> b = jdbc.queryForMap("SELECT b.*, e.matricule, e.nom, e.prenom, e.email_professionnel, p.libelle AS periode, en.nom AS entite, "
                + "d.code AS devise, fp.libelle AS fonction FROM bulletins_paie b JOIN employes e ON e.id = b.employe_id JOIN periodes_paie p ON p.id = b.periode_paie_id "
                + "JOIN entites en ON en.id = b.entite_id LEFT JOIN devises d ON d.id = b.devise_id LEFT JOIN fonctions_personnel fp ON fp.id = e.fonction_personnel_id "
                + "WHERE b.id = ?", bulletinId);
        scope.verifierEntite(((Number) b.get("entite_id")).longValue());
        List<Map<String, Object>> lignes = jdbc.queryForList("SELECT * FROM bulletins_paie_lignes WHERE bulletin_paie_id = ? AND deleted_at IS NULL "
                + "ORDER BY ordre_affichage, id", bulletinId);
        try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Document doc = new Document(PageSize.A4, 36, 36, 36, 36);
            PdfWriter.getInstance(doc, out);
            doc.open();
            doc.add(new Paragraph(String.valueOf(b.get("entite")), FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14, BLEU)));
            doc.add(new Paragraph("BULLETIN DE PAIE — " + b.get("periode"), FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12)));
            Paragraph id = new Paragraph("N° " + b.get("numero_bulletin") + "   |   Matricule " + b.get("matricule") + "   |   " + b.get("nom") + " "
                    + b.get("prenom") + (b.get("fonction") == null ? "" : "   |   " + b.get("fonction")), FontFactory.getFont(FontFactory.HELVETICA, 9));
            id.setSpacingAfter(12);
            doc.add(id);
            PdfPTable t = new PdfPTable(new float[] {4f, 1.4f, 1f, 1.5f, 1.5f, 1.5f});
            t.setWidthPercentage(100);
            String[] h = {"Rubrique", "Base", "Taux", "Gains", "Retenues", "Part patronale"};
            for (String s : h) {
                PdfPCell c = new PdfPCell(new Phrase(s, FontFactory.getFont(FontFactory.HELVETICA_BOLD, 8, Color.WHITE)));
                c.setBackgroundColor(BLEU);
                c.setPadding(4);
                t.addCell(c);
            }
            BigDecimal patronal = BigDecimal.ZERO;
            Font f = FontFactory.getFont(FontFactory.HELVETICA, 8);
            for (Map<String, Object> l : lignes) {
                String n = String.valueOf(l.get("nature"));
                BigDecimal m = (BigDecimal) l.get("montant");
                cell(t, String.valueOf(l.get("libelle")), f, false);
                cell(t, fmt(l.get("base_calcul")), f, true);
                cell(t, l.get("taux") == null ? "" : fmt(l.get("taux")) + " %", f, true);
                cell(t, "GAIN".equals(n) ? fmt(m) : "", f, true);
                cell(t, "RETENUE".equals(n) ? fmt(m) : "", f, true);
                cell(t, "COTISATION_PATRONALE".equals(n) ? fmt(m) : "", f, true);
                if ("COTISATION_PATRONALE".equals(n)) {
                    patronal = patronal.add(m);
                }
            }
            doc.add(t);
            PdfPTable s = new PdfPTable(new float[] {3f, 2f});
            s.setWidthPercentage(55);
            s.setSpacingBefore(14);
            Font fb = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 9);
            ligne(s, "Salaire brut", b.get("salaire_brut"), fb);
            ligne(s, "Cotisations salariales", b.get("total_cotisations_salariales"), f);
            ligne(s, "Impôt (IPR)", b.get("total_impots"), f);
            ligne(s, "Autres retenues", b.get("total_autres_retenues"), f);
            ligne(s, "NET À PAYER (" + b.get("devise") + ")", b.get("salaire_net"), FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11, BLEU));
            ligne(s, "Charges patronales", patronal, f);
            ligne(s, "Coût total employeur", ((BigDecimal) b.get("salaire_brut")).add(patronal), fb);
            doc.add(s);
            Paragraph note = new Paragraph("Jours travaillés : " + fmt(b.get("jours_travailles")) + " — Document généré par l'ERP CEFORE-RUSI. "
                    + "Conservez ce bulletin sans limitation de durée.", FontFactory.getFont(FontFactory.HELVETICA, 7, Color.GRAY));
            note.setSpacingBefore(20);
            doc.add(note);
            doc.close();
            return out.toByteArray();
        } catch (Exception e) {
            throw new IllegalStateException("Bulletin PDF impossible", e);
        }
    }

    private static void cell(PdfPTable t, String v, Font f, boolean droite) {
        PdfPCell c = new PdfPCell(new Phrase(v, f));
        c.setPadding(3);
        c.setHorizontalAlignment(droite ? Element.ALIGN_RIGHT : Element.ALIGN_LEFT);
        t.addCell(c);
    }

    private static void ligne(PdfPTable t, String lib, Object v, Font f) {
        cell(t, lib, f, false);
        cell(t, fmt(v), f, true);
    }

    private static String fmt(Object v) {
        if (v == null) {
            return "";
        }
        return new DecimalFormat("#,##0.##", DecimalFormatSymbols.getInstance(Locale.FRANCE)).format(new BigDecimal(String.valueOf(v)));
    }
}
