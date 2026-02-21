package com.dietitianapp.controller;

import com.dietitianapp.dto.HedefDTO;
import com.dietitianapp.service.HedefService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/hedefler")
@RequiredArgsConstructor
public class HedefController {

    private final HedefService hedefService;

    @GetMapping("/danisan/{danisanId}")
    public ResponseEntity<List<HedefDTO>> danisanHedefleriGetir(@PathVariable Long danisanId) {
        return ResponseEntity.ok(hedefService.danisanHedefleriGetir(danisanId));
    }

    @PostMapping
    public ResponseEntity<HedefDTO> hedefOlustur(@Valid @RequestBody HedefDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(hedefService.hedefOlustur(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<HedefDTO> hedefGuncelle(@PathVariable Long id, @Valid @RequestBody HedefDTO dto) {
        return ResponseEntity.ok(hedefService.hedefGuncelle(id, dto));
    }
}
