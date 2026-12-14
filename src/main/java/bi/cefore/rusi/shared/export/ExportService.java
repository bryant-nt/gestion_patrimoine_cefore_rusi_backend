package bi.cefore.rusi.shared.export;

import bi.cefore.rusi.shared.util.JsonUtils;
import com.fasterxml.jackson.core.type.TypeReference;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.PrintSetup;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

/**
 * Exports génériques CSV et Excel (XLSX) de listes et d'états.
 */
@Service
public class ExportService {

    private static final TypeReference<LinkedHashMap<String, Object>> MAP = new TypeReference<LinkedHashMap<String, Object>>() {
    };

    private final JdbcTemplate jdbc;

    public ExportService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    /** Colonne demandée par l'écran : nom du champ, libellé, type, table de la clé étrangère. */
    private record Colonne(String nom, String libelle, String type, String fk) {
    }

    /**
     * Export lisible d'une liste : seulement les colonnes affichées à l'écran, avec leur libellé, les clés étrangères
     * remplacées par « code — libellé », dates et montants formatés, titre, ligne de totaux, filtres Excel.
     * Format de {@code colonnes} : champ|libellé|type|tableFk;champ|libellé|type|tableFk…
     */
    public ResponseEntity<byte[]> reponseMiseEnForme(List<?> rows, String format, String nom, String titre, String colonnes) {
        List<Map<String, Object>> brutes = enLignes(rows);
        List<Colonne> cols = new ArrayList<>();
        for (String c : colonnes.split(";")) {
            String[] x = c.split("\\|", -1);
            if (x.length >= 1 && !x[0].isBlank() && !"id".equals(x[0])) {
                cols.add(new Colonne(x[0], x.length > 1 && !x[1].isBlank() ? x[1] : x[0], x.length > 2 ? x[2] : "string",
                        x.length > 3 && x[3].matches("[a-z_]+") ? x[3] : null));
            }
        }
        // mouvements (sens + montant) : deux colonnes Entrée / Sortie, pour des totaux qui ont un sens
        boolean avecSens = !brutes.isEmpty() && brutes.get(0).containsKey("sens") && brutes.get(0).containsKey("montant");
        for (int i = 0; avecSens && i < cols.size(); i++) {
            if ("montant".equals(cols.get(i).nom())) {
                cols.set(i, new Colonne("__entree", "Entrée", "decimal", null));
                cols.add(i + 1, new Colonne("__sortie", "Sortie", "decimal", null));
                cols.removeIf(c -> "sens".equals(c.nom()));
                for (Map<String, Object> l : brutes) {
                    boolean entree = "ENTREE".equalsIgnoreCase(String.valueOf(l.get("sens")));
                    l.put("__entree", entree ? l.get("montant") : null);
                    l.put("__sortie", entree ? null : l.get("montant"));
                }
                break;
            }
        }
        Map<String, Map<Long, String>> fks = new LinkedHashMap<>();
        for (Colonne c : cols) {
            if (c.fk() != null) {
                List<Long> ids = new ArrayList<>();
                for (Map<String, Object> l : brutes) {
                    Object v = l.get(c.nom());
                    if (v instanceof Number) {
                        ids.add(((Number) v).longValue());
                    }
                }
                fks.put(c.nom(), libellesFk(c.fk(), ids));
            }
        }
        String t = titre == null || titre.isBlank() ? nom : titre;
        String fichier = nom + "_" + LocalDate.now();
        if ("csv".equalsIgnoreCase(format)) {
            List<Map<String, Object>> lignes = new ArrayList<>();
            for (Map<String, Object> l : brutes) {
                Map<String, Object> m = new LinkedHashMap<>();
                for (Colonne c : cols) {
                    Object v = valeur(c, l.get(c.nom()), fks);
                    m.put(c.libelle(), v instanceof java.time.temporal.TemporalAccessor ? texteDate(v) : v);
                }
                lignes.add(m);
            }
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fichier + ".csv\"")
                    .contentType(MediaType.parseMediaType("text/csv; charset=UTF-8"))
                    .body(csv(lignes));
        }
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fichier + ".xlsx\"")
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(xlsxMisEnForme(brutes, cols, fks, t));
    }

    private Object valeur(Colonne c, Object v, Map<String, Map<Long, String>> fks) {
        if (v == null) {
            return null;
        }
        if (c.fk() != null && v instanceof Number) {
            return fks.getOrDefault(c.nom(), Map.of()).getOrDefault(((Number) v).longValue(), String.valueOf(v));
        }
        if (v instanceof Boolean) {
            return (Boolean) v ? "Oui" : "Non";
        }
        if (("date".equals(c.type()) || "datetime".equals(c.type())) && v instanceof String) {
            String s = (String) v;
            try {
                return s.length() > 10 ? java.time.LocalDateTime.parse(s.length() > 19 ? s.substring(0, 19) : s) : LocalDate.parse(s);
            } catch (RuntimeException e) {
                return s;
            }
        }
        String nomMin = c.nom().toLowerCase();
        boolean codeLibre = nomMin.contains("code") || nomMin.contains("reference") || nomMin.contains("numero");
        if (v instanceof String && ("enum".equals(c.type()) || (!codeLibre && ((String) v).length() >= 5 && ((String) v).matches("[A-Z]+(_[A-Z]+)*")))) {
            String s = ((String) v).replace('_', ' ').toLowerCase();
            return s.isEmpty() ? s : Character.toUpperCase(s.charAt(0)) + s.substring(1);
        }
        return v;
    }

    private static String texteDate(Object v) {
        if (v instanceof java.time.LocalDateTime) {
            return ((java.time.LocalDateTime) v).format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"));
        }
        return ((LocalDate) v).format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));
    }

    /** « code — libellé » des enregistrements référencés (la table est validée : lettres minuscules et _ uniquement). */
    private Map<Long, String> libellesFk(String table, List<Long> ids) {
        Map<Long, String> out = new java.util.HashMap<>();
        if (ids.isEmpty()) {
            return out;
        }
        List<String> colsTable = jdbc.queryForList("SELECT column_name FROM information_schema.columns WHERE table_schema = DATABASE() AND table_name = ?",
                String.class, table);
        if (colsTable.isEmpty()) {
            return out;
        }
        java.util.Set<String> ct = new java.util.HashSet<>();
        for (String c : colsTable) {
            ct.add(c.toLowerCase());
        }
        String code = premier(ct, "comptes_auxiliaires", "code", "numero_compte", "numero_piece", "numero", "matricule", "code_auxiliaire");
        String lib = premier(ct, "libelle", "denomination", "intitule", "nom", "designation", "raison_sociale", "objet");
        if ("tiers".equals(table)) {
            code = ct.contains("comptes_auxiliaires") ? "COALESCE(comptes_auxiliaires, code)" : "code";
            lib = "COALESCE(NULLIF(denomination, ''), nom)";
        } else if (ct.contains("nom") && ct.contains("prenom") && !ct.contains("libelle")) {
            lib = "CONCAT(nom, ' ', COALESCE(prenom, ''))";
        }
        if (code == null && lib == null) {
            return out;
        }
        String sel = (code == null ? "''" : code) + " AS c, " + (lib == null ? "''" : lib) + " AS l";
        List<Long> uniques = new ArrayList<>(new java.util.LinkedHashSet<>(ids));
        for (int i = 0; i < uniques.size(); i += 500) {
            List<Long> lot = uniques.subList(i, Math.min(i + 500, uniques.size()));
            String in = String.join(",", java.util.Collections.nCopies(lot.size(), "?"));
            for (Map<String, Object> r : jdbc.queryForList("SELECT id, " + sel + " FROM " + table + " WHERE id IN (" + in + ")", lot.toArray())) {
                String c = r.get("c") == null ? "" : String.valueOf(r.get("c")).trim();
                String l = r.get("l") == null ? "" : String.valueOf(r.get("l")).trim();
                out.put(((Number) r.get("id")).longValue(), c.isEmpty() ? l : (l.isEmpty() || l.equals(c) ? c : c + " — " + l));
            }
        }
        return out;
    }

    private static String premier(java.util.Set<String> colonnes, String... candidats) {
        for (String c : candidats) {
            if (colonnes.contains(c)) {
                return c;
            }
        }
        return null;
    }

    private byte[] xlsxMisEnForme(List<Map<String, Object>> brutes, List<Colonne> cols, Map<String, Map<Long, String>> fks, String titre) {
        try (XSSFWorkbook wb = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            String nomFeuille = titre.replaceAll("[\\\\/?*\\[\\]:]", " ");
            Sheet sh = wb.createSheet(nomFeuille.length() > 30 ? nomFeuille.substring(0, 30) : nomFeuille);
            DataFormat df = wb.createDataFormat();

            Font fTitre = wb.createFont();
            fTitre.setBold(true);
            fTitre.setFontHeightInPoints((short) 15);
            fTitre.setColor(IndexedColors.DARK_BLUE.getIndex());
            CellStyle sTitre = wb.createCellStyle();
            sTitre.setFont(fTitre);
            Font fSous = wb.createFont();
            fSous.setItalic(true);
            fSous.setColor(IndexedColors.GREY_50_PERCENT.getIndex());
            CellStyle sSous = wb.createCellStyle();
            sSous.setFont(fSous);

            Font fEntete = wb.createFont();
            fEntete.setBold(true);
            fEntete.setColor(IndexedColors.WHITE.getIndex());
            CellStyle sEntete = wb.createCellStyle();
            sEntete.setFont(fEntete);
            sEntete.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
            sEntete.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            sEntete.setAlignment(HorizontalAlignment.CENTER);
            sEntete.setVerticalAlignment(VerticalAlignment.CENTER);
            sEntete.setWrapText(true);
            bordures(sEntete);

            CellStyle[] sTexte = new CellStyle[2];
            CellStyle[] sMontant = new CellStyle[2];
            CellStyle[] sEntier = new CellStyle[2];
            CellStyle[] sDate = new CellStyle[2];
            CellStyle[] sDateHeure = new CellStyle[2];
            for (int z = 0; z < 2; z++) {
                sTexte[z] = zebre(wb, z);
                sTexte[z].setVerticalAlignment(VerticalAlignment.TOP);
                sTexte[z].setWrapText(true);
                sMontant[z] = zebre(wb, z);
                sMontant[z].setDataFormat(df.getFormat("#,##0.00;[Red]-#,##0.00"));
                sEntier[z] = zebre(wb, z);
                sEntier[z].setDataFormat(df.getFormat("#,##0"));
                sDate[z] = zebre(wb, z);
                sDate[z].setDataFormat(df.getFormat("dd/mm/yyyy"));
                sDate[z].setAlignment(HorizontalAlignment.CENTER);
                sDateHeure[z] = zebre(wb, z);
                sDateHeure[z].setDataFormat(df.getFormat("dd/mm/yyyy hh:mm"));
                sDateHeure[z].setAlignment(HorizontalAlignment.CENTER);
            }
            Font fTotal = wb.createFont();
            fTotal.setBold(true);
            CellStyle sTotal = wb.createCellStyle();
            sTotal.setFont(fTotal);
            sTotal.setFillForegroundColor(IndexedColors.PALE_BLUE.getIndex());
            sTotal.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            sTotal.setDataFormat(df.getFormat("#,##0.00;[Red]-#,##0.00"));
            bordures(sTotal);
            sTotal.setBorderTop(BorderStyle.MEDIUM);

            int n = Math.max(cols.size(), 1);
            Row r0 = sh.createRow(0);
            r0.setHeightInPoints(24);
            Cell ct = r0.createCell(0);
            ct.setCellValue(titre);
            ct.setCellStyle(sTitre);
            Cell cs = sh.createRow(1).createCell(0);
            cs.setCellValue("Édité le " + java.time.LocalDateTime.now().format(java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy à HH:mm"))
                    + " — " + brutes.size() + " ligne(s)");
            cs.setCellStyle(sSous);
            if (n > 1) {
                sh.addMergedRegion(new CellRangeAddress(0, 0, 0, n - 1));
                sh.addMergedRegion(new CellRangeAddress(1, 1, 0, n - 1));
            }
            int hr = 3;
            Row h = sh.createRow(hr);
            h.setHeightInPoints(30);
            for (int i = 0; i < cols.size(); i++) {
                Cell c = h.createCell(i);
                c.setCellValue(cols.get(i).libelle());
                c.setCellStyle(sEntete);
            }
            boolean[] somme = new boolean[cols.size()];
            for (int i = 0; i < cols.size(); i++) {
                String nomCol = cols.get(i).nom().toLowerCase();
                somme[i] = "decimal".equals(cols.get(i).type()) && !nomCol.contains("taux") && !nomCol.contains("solde") && !nomCol.contains("prix")
                        && !nomCol.contains("pourcentage");
            }
            int[] largeur = new int[cols.size()];
            for (int i = 0; i < cols.size(); i++) {
                largeur[i] = Math.min(Math.max(cols.get(i).libelle().length() + 2, 10), 40);
            }
            int r = hr + 1;
            for (Map<String, Object> l : brutes) {
                Row row = sh.createRow(r);
                int z = (r - hr - 1) % 2;
                for (int i = 0; i < cols.size(); i++) {
                    Colonne col = cols.get(i);
                    Object v = valeur(col, l.get(col.nom()), fks);
                    Cell c = row.createCell(i);
                    if (v == null) {
                        c.setCellStyle(sTexte[z]);
                    } else if (v instanceof java.time.LocalDateTime) {
                        c.setCellValue((java.time.LocalDateTime) v);
                        c.setCellStyle(sDateHeure[z]);
                        largeur[i] = Math.max(largeur[i], 17);
                    } else if (v instanceof LocalDate) {
                        c.setCellValue((LocalDate) v);
                        c.setCellStyle(sDate[z]);
                        largeur[i] = Math.max(largeur[i], 12);
                    } else if (v instanceof Number && col.fk() == null) {
                        c.setCellValue(((Number) v).doubleValue());
                        c.setCellStyle("int".equals(col.type()) ? sEntier[z] : sMontant[z]);
                        largeur[i] = Math.max(largeur[i], 16);
                    } else {
                        String s = String.valueOf(v);
                        c.setCellValue(s);
                        c.setCellStyle(sTexte[z]);
                        largeur[i] = Math.min(Math.max(largeur[i], s.length() + 2), 45);
                    }
                }
                r++;
            }
            boolean totaux = false;
            for (boolean b : somme) {
                totaux |= b;
            }
            if (totaux && !brutes.isEmpty()) {
                Row tr = sh.createRow(r);
                for (int i = 0; i < cols.size(); i++) {
                    Cell c = tr.createCell(i);
                    c.setCellStyle(sTotal);
                    if (i == 0 && !somme[0]) {
                        c.setCellValue("TOTAL");
                    } else if (somme[i]) {
                        String lettre = org.apache.poi.ss.util.CellReference.convertNumToColString(i);
                        c.setCellFormula("SUBTOTAL(9," + lettre + (hr + 2) + ":" + lettre + r + ")");
                    }
                }
            }
            for (int i = 0; i < cols.size(); i++) {
                sh.setColumnWidth(i, largeur[i] * 256 + 512);
            }
            if (!cols.isEmpty() && !brutes.isEmpty()) {
                sh.setAutoFilter(new CellRangeAddress(hr, hr + brutes.size(), 0, cols.size() - 1));
            }
            sh.createFreezePane(0, hr + 1);
            PrintSetup ps = sh.getPrintSetup();
            ps.setLandscape(true);
            ps.setPaperSize(PrintSetup.A4_PAPERSIZE);
            ps.setFitWidth((short) 1);
            ps.setFitHeight((short) 0);
            sh.setFitToPage(true);
            sh.setRepeatingRows(new CellRangeAddress(hr, hr, -1, -1));
            sh.getFooter().setCenter("Page &P / &N");
            wb.write(out);
            return out.toByteArray();
        } catch (Exception e) {
            throw new IllegalStateException("Export Excel impossible", e);
        }
    }

    private static CellStyle zebre(XSSFWorkbook wb, int z) {
        CellStyle s = wb.createCellStyle();
        if (z == 1) {
            s.setFillForegroundColor(IndexedColors.GREY_25_PERCENT.getIndex());
            s.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        }
        bordures(s);
        return s;
    }

    private static void bordures(CellStyle s) {
        s.setBorderBottom(BorderStyle.THIN);
        s.setBorderTop(BorderStyle.THIN);
        s.setBorderLeft(BorderStyle.THIN);
        s.setBorderRight(BorderStyle.THIN);
        s.setBottomBorderColor(IndexedColors.GREY_40_PERCENT.getIndex());
        s.setTopBorderColor(IndexedColors.GREY_40_PERCENT.getIndex());
        s.setLeftBorderColor(IndexedColors.GREY_40_PERCENT.getIndex());
        s.setRightBorderColor(IndexedColors.GREY_40_PERCENT.getIndex());
    }

    public List<Map<String, Object>> enLignes(List<?> rows) {
        List<Map<String, Object>> out = new ArrayList<>();
        for (Object r : rows) {
            if (r instanceof Map) {
                Map<String, Object> m = new LinkedHashMap<>();
                for (Map.Entry<?, ?> e : ((Map<?, ?>) r).entrySet()) {
                    m.put(String.valueOf(e.getKey()), e.getValue());
                }
                out.add(m);
            } else {
                out.add(JsonUtils.mapper().convertValue(r, MAP));
            }
        }
        return out;
    }

    public ResponseEntity<byte[]> reponse(List<?> rows, String format, String nom) {
        List<Map<String, Object>> lignes = enLignes(rows);
        String fichier = nom + "_" + LocalDate.now();
        if ("csv".equalsIgnoreCase(format)) {
            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fichier + ".csv\"")
                    .contentType(MediaType.parseMediaType("text/csv; charset=UTF-8"))
                    .body(csv(lignes));
        }
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fichier + ".xlsx\"")
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(xlsx(lignes, nom));
    }

    public byte[] csv(List<Map<String, Object>> lignes) {
        StringBuilder sb = new StringBuilder("﻿");
        if (!lignes.isEmpty()) {
            List<String> cols = new ArrayList<>(lignes.get(0).keySet());
            sb.append(String.join(";", cols)).append("\r\n");
            for (Map<String, Object> l : lignes) {
                List<String> vals = new ArrayList<>();
                for (String c : cols) {
                    Object v = l.get(c);
                    String s = v == null ? "" : String.valueOf(v);
                    if (s.contains(";") || s.contains("\"") || s.contains("\n")) {
                        s = "\"" + s.replace("\"", "\"\"") + "\"";
                    }
                    vals.add(s);
                }
                sb.append(String.join(";", vals)).append("\r\n");
            }
        }
        return sb.toString().getBytes(StandardCharsets.UTF_8);
    }

    public byte[] xlsx(List<Map<String, Object>> lignes, String titre) {
        try (XSSFWorkbook wb = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            Sheet sh = wb.createSheet(titre.length() > 30 ? titre.substring(0, 30) : titre);
            CellStyle entete = wb.createCellStyle();
            Font f = wb.createFont();
            f.setBold(true);
            f.setColor(IndexedColors.WHITE.getIndex());
            entete.setFont(f);
            entete.setFillForegroundColor(IndexedColors.DARK_TEAL.getIndex());
            entete.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            if (!lignes.isEmpty()) {
                List<String> cols = new ArrayList<>(lignes.get(0).keySet());
                Row h = sh.createRow(0);
                for (int i = 0; i < cols.size(); i++) {
                    Cell c = h.createCell(i);
                    c.setCellValue(cols.get(i));
                    c.setCellStyle(entete);
                }
                int r = 1;
                for (Map<String, Object> l : lignes) {
                    Row row = sh.createRow(r++);
                    for (int i = 0; i < cols.size(); i++) {
                        Object v = l.get(cols.get(i));
                        Cell c = row.createCell(i);
                        if (v instanceof Number) {
                            c.setCellValue(((Number) v).doubleValue());
                        } else if (v instanceof Boolean) {
                            c.setCellValue((Boolean) v ? "Oui" : "Non");
                        } else if (v != null) {
                            c.setCellValue(String.valueOf(v));
                        }
                    }
                }
                for (int i = 0; i < Math.min(cols.size(), 40); i++) {
                    sh.autoSizeColumn(i);
                }
                sh.createFreezePane(0, 1);
            }
            wb.write(out);
            return out.toByteArray();
        } catch (Exception e) {
            throw new IllegalStateException("Export Excel impossible", e);
        }
    }
}
