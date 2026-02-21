package com.dietitianapp.controller;

import com.dietitianapp.dto.BesinDTO;
import com.dietitianapp.service.BesinService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/besinler")
@RequiredArgsConstructor
public class BesinController {

    private final BesinService besinService;

    @GetMapping
    public ResponseEntity<List<BesinDTO>> tumBesinleriGetir() {
        return ResponseEntity.ok(besinService.tumBesinleriGetir());
    }

    @GetMapping("/{id}")
    public ResponseEntity<BesinDTO> besinGetir(@PathVariable Long id) {
        return ResponseEntity.ok(besinService.besinGetir(id));
    }

    @GetMapping("/kategori/{kategori}")
    public ResponseEntity<List<BesinDTO>> kategoriyeGoreBesinler(@PathVariable String kategori) {
        return ResponseEntity.ok(besinService.kategoriyeGoreBesinler(kategori));
    }

    @GetMapping("/ara")
    public ResponseEntity<List<BesinDTO>> besinAra(@RequestParam String ad) {
        return ResponseEntity.ok(besinService.besinAra(ad));
    }

    @PostMapping
    public ResponseEntity<BesinDTO> besinOlustur(@Valid @RequestBody BesinDTO besinDTO) {
        BesinDTO olusturulan = besinService.besinOlustur(besinDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(olusturulan);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BesinDTO> besinGuncelle(@PathVariable Long id, @Valid @RequestBody BesinDTO besinDTO) {
        return ResponseEntity.ok(besinService.besinGuncelle(id, besinDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> besinSil(@PathVariable Long id) {
        besinService.besinSil(id);
        return ResponseEntity.noContent().build();
    }
}
