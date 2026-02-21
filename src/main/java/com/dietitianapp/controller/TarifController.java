package com.dietitianapp.controller;

import com.dietitianapp.dto.TarifDTO;
import com.dietitianapp.service.TarifService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tarifler")
@RequiredArgsConstructor
public class TarifController {

    private final TarifService tarifService;

    @GetMapping
    public ResponseEntity<List<TarifDTO>> tumTarifleriGetir() {
        return ResponseEntity.ok(tarifService.tumTarifleriGetir());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TarifDTO> tarifGetir(@PathVariable Long id) {
        return ResponseEntity.ok(tarifService.tarifGetir(id));
    }

    @PostMapping
    public ResponseEntity<TarifDTO> tarifOlustur(@Valid @RequestBody TarifDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(tarifService.tarifOlustur(dto));
    }
}
