package com.dietitianapp.controller;

import com.dietitianapp.dto.VucutOlcumuDTO;
import com.dietitianapp.service.VucutOlcumuService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vucut-olcumleri")
@RequiredArgsConstructor
public class VucutOlcumuController {

    private final VucutOlcumuService vucutOlcumuService;

    @GetMapping("/danisan/{danisanId}")
    public ResponseEntity<List<VucutOlcumuDTO>> danisanOlcumleriGetir(@PathVariable Long danisanId) {
        return ResponseEntity.ok(vucutOlcumuService.danisanOlcumleriGetir(danisanId));
    }

    @PostMapping
    public ResponseEntity<VucutOlcumuDTO> olcumKaydet(@Valid @RequestBody VucutOlcumuDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vucutOlcumuService.olcumKaydet(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> olcumSil(@PathVariable Long id) {
        vucutOlcumuService.olcumSil(id);
        return ResponseEntity.noContent().build();
    }
}
