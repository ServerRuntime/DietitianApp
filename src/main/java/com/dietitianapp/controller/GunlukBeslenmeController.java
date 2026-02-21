package com.dietitianapp.controller;

import com.dietitianapp.dto.GunlukBeslenmeDTO;
import com.dietitianapp.service.GunlukBeslenmeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/gunluk-beslenmeler")
@RequiredArgsConstructor
public class GunlukBeslenmeController {

    private final GunlukBeslenmeService gunlukBeslenmeService;

    @GetMapping("/danisan/{danisanId}")
    public ResponseEntity<List<GunlukBeslenmeDTO>> danisanGunlukBeslenmeleriGetir(@PathVariable Long danisanId) {
        return ResponseEntity.ok(gunlukBeslenmeService.danisanGunlukBeslenmeleriGetir(danisanId));
    }

    @GetMapping("/danisan/{danisanId}/tarih/{tarih}")
    public ResponseEntity<GunlukBeslenmeDTO> gunlukBeslenmeGetir(
            @PathVariable Long danisanId,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate tarih) {
        return ResponseEntity.ok(gunlukBeslenmeService.gunlukBeslenmeGetir(danisanId, tarih));
    }

    @PostMapping
    public ResponseEntity<GunlukBeslenmeDTO> gunlukBeslenmeKaydet(@Valid @RequestBody GunlukBeslenmeDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(gunlukBeslenmeService.gunlukBeslenmeKaydet(dto));
    }
}
