package com.dietitianapp.controller;

import com.dietitianapp.dto.NotDTO;
import com.dietitianapp.service.NotService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notlar")
@RequiredArgsConstructor
public class NotController {

    private final NotService notService;

    @GetMapping("/danisan/{danisanId}")
    public ResponseEntity<List<NotDTO>> danisanNotlariGetir(@PathVariable Long danisanId) {
        return ResponseEntity.ok(notService.danisanNotlariGetir(danisanId));
    }

    @PostMapping
    public ResponseEntity<NotDTO> notOlustur(@Valid @RequestBody NotDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(notService.notOlustur(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> notSil(@PathVariable Long id) {
        notService.notSil(id);
        return ResponseEntity.noContent().build();
    }
}
