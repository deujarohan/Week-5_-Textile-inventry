package com.textile.api;

import com.textile.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;

@RestController
@RequestMapping("/api/reports")
@RequiredArgsConstructor
public class ReportRestController {
    private final ReportService reports;
    @GetMapping("/inventory")
    ResponseEntity<byte[]> inventory(@RequestParam(defaultValue = "csv") String format) throws IOException {
        return switch (format.toLowerCase()) {
            case "pdf" -> file(reports.inventoryPdf(), "inventory.pdf", MediaType.APPLICATION_PDF);
            case "xlsx" -> file(reports.inventoryExcel(), "inventory.xlsx",
                    MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"));
            case "csv" -> file(reports.inventoryCsv(), "inventory.csv", MediaType.parseMediaType("text/csv"));
            default -> throw new IllegalArgumentException("Supported formats: csv, xlsx, pdf");
        };
    }
    private ResponseEntity<byte[]> file(byte[] body, String name, MediaType type) {
        return ResponseEntity.ok().contentType(type)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + name + "\"").body(body);
    }
}
