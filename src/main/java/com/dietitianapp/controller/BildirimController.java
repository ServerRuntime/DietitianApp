package com.dietitianapp.controller;

import com.dietitianapp.service.BildirimService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bildirimler")
@RequiredArgsConstructor
public class BildirimController {

    private final BildirimService bildirimService;

    @GetMapping("/danisan/{danisanId}")
    public ResponseEntity<List<Map<String, Object>>> tumBildirimler(@PathVariable Long danisanId) {
        return ResponseEntity.ok(bildirimService.tumBildirimler(danisanId));
    }

    @GetMapping("/danisan/{danisanId}/randevular")
    public ResponseEntity<List<Map<String, Object>>> yaklasanRandevular(
            @PathVariable Long danisanId,
            @RequestParam(defaultValue = "7") int gunSayisi) {
        return ResponseEntity.ok(bildirimService.yaklasanRandevular(danisanId, gunSayisi));
    }

    @GetMapping("/danisan/{danisanId}/su-icme")
    public ResponseEntity<List<Map<String, Object>>> suIcmeHatirlatmalari(@PathVariable Long danisanId) {
        return ResponseEntity.ok(bildirimService.suIcmeHatirlatmalari(danisanId));
    }
}
