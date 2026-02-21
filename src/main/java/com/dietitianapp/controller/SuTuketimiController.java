package com.dietitianapp.controller;

import com.dietitianapp.dto.SuTuketimiDTO;
import com.dietitianapp.service.SuTuketimiService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/su-tuketimleri")
@RequiredArgsConstructor
public class SuTuketimiController {

    private final SuTuketimiService suTuketimiService;

    @GetMapping("/danisan/{danisanId}/tarih/{tarih}")
    public ResponseEntity<List<SuTuketimiDTO>> gunlukSuTuketimiGetir(
            @PathVariable Long danisanId,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate tarih) {
        return ResponseEntity.ok(suTuketimiService.gunlukSuTuketimiGetir(danisanId, tarih));
    }

    @GetMapping("/danisan/{danisanId}/tarih/{tarih}/toplam")
    public ResponseEntity<Integer> gunlukToplamSuTuketimi(
            @PathVariable Long danisanId,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate tarih) {
        return ResponseEntity.ok(suTuketimiService.gunlukToplamSuTuketimi(danisanId, tarih));
    }

    @PostMapping
    public ResponseEntity<SuTuketimiDTO> suTuketimiKaydet(@Valid @RequestBody SuTuketimiDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(suTuketimiService.suTuketimiKaydet(dto));
    }
}
