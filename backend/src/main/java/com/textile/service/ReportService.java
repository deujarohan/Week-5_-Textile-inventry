package com.textile.service;

import com.textile.domain.FabricItem;
import com.textile.repository.FabricItemRepository;
import lombok.RequiredArgsConstructor;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportService {
    private final FabricItemRepository inventory;
    public byte[] inventoryCsv() {
        StringBuilder csv = new StringBuilder("SKU,Name,Color,Material,Quantity,Reorder Level,Unit Cost\n");
        inventory.findAll().forEach(i -> csv.append(String.join(",", esc(i.getSku()), esc(i.getName()), esc(i.getColor()),
                esc(i.getMaterial()), i.getQuantityMeters().toString(), i.getReorderLevel().toString(), i.getUnitCost().toString())).append('\n'));
        return csv.toString().getBytes(StandardCharsets.UTF_8);
    }
    public byte[] inventoryExcel() throws IOException {
        try (XSSFWorkbook workbook = new XSSFWorkbook(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            var sheet = workbook.createSheet("Inventory");
            String[] headers = {"SKU", "Name", "Color", "Material", "Quantity", "Reorder Level", "Unit Cost"};
            Row header = sheet.createRow(0); for (int i = 0; i < headers.length; i++) header.createCell(i).setCellValue(headers[i]);
            List<FabricItem> items = inventory.findAll();
            for (int r = 0; r < items.size(); r++) {
                FabricItem item = items.get(r); Row row = sheet.createRow(r + 1);
                row.createCell(0).setCellValue(item.getSku()); row.createCell(1).setCellValue(item.getName());
                row.createCell(2).setCellValue(item.getColor()); row.createCell(3).setCellValue(item.getMaterial());
                row.createCell(4).setCellValue(item.getQuantityMeters().doubleValue());
                row.createCell(5).setCellValue(item.getReorderLevel().doubleValue());
                row.createCell(6).setCellValue(item.getUnitCost().doubleValue());
            }
            workbook.write(out); return out.toByteArray();
        }
    }
    public byte[] inventoryPdf() throws IOException {
        try (PDDocument document = new PDDocument(); ByteArrayOutputStream out = new ByteArrayOutputStream()) {
            PDPage page = new PDPage(); document.addPage(page);
            try (PDPageContentStream content = new PDPageContentStream(document, page)) {
                content.beginText(); content.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD), 16);
                content.newLineAtOffset(50, 750); content.showText("Inventory Report"); content.setLeading(18);
                content.setFont(new PDType1Font(Standard14Fonts.FontName.HELVETICA), 9);
                for (FabricItem item : inventory.findAll().stream().limit(35).toList()) {
                    content.newLine(); content.showText(item.getSku() + " | " + item.getName() + " | " + item.getQuantityMeters() + " m");
                }
                content.endText();
            }
            document.save(out); return out.toByteArray();
        }
    }
    private String esc(String value) { return '"' + value.replace("\"", "\"\"") + '"'; }
}
