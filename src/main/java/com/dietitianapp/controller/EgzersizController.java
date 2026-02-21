package com.dietitianapp.controller;

import com.dietitianapp.dto.EgzersizDTO;
import com.dietitianapp.service.EgzersizService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/egzersizler")
@RequiredArgsConstructor
public class EgzersizController {

    private final EgzersizService egzersizService;

    @GetMapping
    public ResponseEntity<List<EgzersizDTO>> tumEgzersizleriGetir() {
        return ResponseEntity.ok(egzersizService.tumEgzersizleriGetir());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EgzersizDTO> egzersizGetir(@PathVariable Long id) {
        return ResponseEntity.ok(egzersizService.egzersizGetir(id));
    }

    @PostMapping
    public ResponseEntity<EgzersizDTO> egzersizOlustur(@Valid @RequestBody EgzersizDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(egzersizService.egzersizOlustur(dto));
    }
}
