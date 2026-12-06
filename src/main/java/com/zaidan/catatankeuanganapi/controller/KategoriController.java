package com.zaidan.catatankeuanganapi.controller;

import com.zaidan.catatankeuanganapi.dto.KategoriRequest;
import com.zaidan.catatankeuanganapi.dto.KategoriResponse;
import com.zaidan.catatankeuanganapi.service.KategoriService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/kategori")
@RequiredArgsConstructor
public class KategoriController {

    private final KategoriService kategoriService;

    @PostMapping
    public ResponseEntity<KategoriResponse> tambahKategori(@Valid @RequestBody KategoriRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(kategoriService.tambahKategori(request));
    }

    @GetMapping
    public ResponseEntity<List<KategoriResponse>> ambilSemuaKategori() {
        return ResponseEntity.ok(kategoriService.ambilSemuaKategori());
    }

    @PutMapping("/{id}")
    public ResponseEntity<KategoriResponse> updateKategori(
            @PathVariable Long id,
            @Valid @RequestBody KategoriRequest request) {
        return ResponseEntity.ok(kategoriService.updateKategori(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> hapusKategori(@PathVariable Long id) {
        kategoriService.hapusKategori(id);
        return ResponseEntity.noContent().build();
    }
}