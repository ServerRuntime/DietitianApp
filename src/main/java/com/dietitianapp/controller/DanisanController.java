package com.dietitianapp.controller;

import com.dietitianapp.dto.DanisanDTO;
import com.dietitianapp.service.DanisanService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/danisanlar")
@RequiredArgsConstructor
public class DanisanController {

    private final DanisanService danisanService;

    @GetMapping
    public ResponseEntity<List<DanisanDTO>> tumDanisanlariGetir() {
        return ResponseEntity.ok(danisanService.tumDanisanlariGetir());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DanisanDTO> danisanGetir(@PathVariable Long id) {
        return ResponseEntity.ok(danisanService.danisanGetir(id));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<DanisanDTO> emailIleDanisanGetir(@PathVariable String email) {
        return ResponseEntity.ok(danisanService.emailIleDanisanGetir(email));
    }

    @PostMapping
    public ResponseEntity<DanisanDTO> danisanOlustur(@Valid @RequestBody DanisanDTO danisanDTO) {
        DanisanDTO olusturulan = danisanService.danisanOlustur(danisanDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(olusturulan);
    }

    @PutMapping("/{id}")
    public ResponseEntity<DanisanDTO> danisanGuncelle(@PathVariable Long id, @Valid @RequestBody DanisanDTO danisanDTO) {
        return ResponseEntity.ok(danisanService.danisanGuncelle(id, danisanDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> danisanSil(@PathVariable Long id) {
        danisanService.danisanSil(id);
        return ResponseEntity.noContent().build();
    }
}
