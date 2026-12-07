package com.zaidan.catatankeuanganapi.controller;

import com.zaidan.catatankeuanganapi.dto.SetorTabunganRequest;
import com.zaidan.catatankeuanganapi.dto.TargetTabunganRequest;
import com.zaidan.catatankeuanganapi.dto.TargetTabunganResponse;
import com.zaidan.catatankeuanganapi.service.TargetTabunganService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/target-tabungan")
@RequiredArgsConstructor
public class TargetTabunganController {

    private final TargetTabunganService targetTabunganService;

    @PostMapping
    public ResponseEntity<TargetTabunganResponse> buatTarget(@Valid @RequestBody TargetTabunganRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(targetTabunganService.buatTarget(request));
    }

    @GetMapping
    public ResponseEntity<List<TargetTabunganResponse>> ambilSemuaTarget() {
        return ResponseEntity.ok(targetTabunganService.ambilSemuaTarget());
    }

    @PostMapping("/{id}/setor")
    public ResponseEntity<TargetTabunganResponse> setorTabungan(
            @PathVariable Long id,
            @Valid @RequestBody SetorTabunganRequest request) {
        return ResponseEntity.ok(targetTabunganService.setorTabungan(id, request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TargetTabunganResponse> updateTarget(
            @PathVariable Long id,
            @Valid @RequestBody TargetTabunganRequest request) {
        return ResponseEntity.ok(targetTabunganService.updateTarget(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> hapusTarget(@PathVariable Long id) {
        targetTabunganService.hapusTarget(id);
        return ResponseEntity.noContent().build();
    }
}