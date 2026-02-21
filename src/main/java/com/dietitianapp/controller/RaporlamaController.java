package com.dietitianapp.controller;

import com.dietitianapp.service.RaporlamaService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Map;

@RestController
@RequestMapping("/api/raporlar")
@RequiredArgsConstructor
public class RaporlamaController {

    private final RaporlamaService raporlamaService;

    @GetMapping("/danisan/{danisanId}/ilerleme")
    public ResponseEntity<Map<String, Object>> ilerlemeRaporu(
            @PathVariable Long danisanId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate baslangicTarihi,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate bitisTarihi) {
        return ResponseEntity.ok(raporlamaService.ilerlemeRaporu(danisanId, baslangicTarihi, bitisTarihi));
    }

    @GetMapping("/danisan/{danisanId}/beslenme-analizi")
    public ResponseEntity<Map<String, Object>> beslenmeAnalizi(
            @PathVariable Long danisanId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate baslangicTarihi,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate bitisTarihi) {
        return ResponseEntity.ok(raporlamaService.beslenmeAnalizi(danisanId, baslangicTarihi, bitisTarihi));
    }
}
