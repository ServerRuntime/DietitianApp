package com.dietitianapp.controller;

import com.dietitianapp.dto.FotoDTO;
import com.dietitianapp.service.FotoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fotolar")
@RequiredArgsConstructor
public class FotoController {

    private final FotoService fotoService;

    @GetMapping("/danisan/{danisanId}")
    public ResponseEntity<List<FotoDTO>> danisanFotolariGetir(@PathVariable Long danisanId) {
        return ResponseEntity.ok(fotoService.danisanFotolariGetir(danisanId));
    }

    @PostMapping
    public ResponseEntity<FotoDTO> fotoKaydet(@Valid @RequestBody FotoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(fotoService.fotoKaydet(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> fotoSil(@PathVariable Long id) {
        fotoService.fotoSil(id);
        return ResponseEntity.noContent().build();
    }
}
