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
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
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
