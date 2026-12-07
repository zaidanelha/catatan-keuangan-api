package com.zaidan.catatankeuanganapi.controller;

import com.zaidan.catatankeuanganapi.dto.RingkasanKeuanganResponse;
import com.zaidan.catatankeuanganapi.dto.TransaksiRequest;
import com.zaidan.catatankeuanganapi.dto.TransaksiResponse;
import com.zaidan.catatankeuanganapi.service.TransaksiService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/transaksi")
@RequiredArgsConstructor
public class TransaksiController {

    private final TransaksiService transaksiService;

    @PostMapping
    public ResponseEntity<TransaksiResponse> tambahTransaksi(@Valid @RequestBody TransaksiRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(transaksiService.tambahTransaksi(request));
    }

    @GetMapping
    public ResponseEntity<List<TransaksiResponse>> ambilSemuaTransaksi(
            @RequestParam(required = false) LocalDate tanggalMulai,
            @RequestParam(required = false) LocalDate tanggalSelesai) {
        return ResponseEntity.ok(transaksiService.ambilSemuaTransaksi(tanggalMulai, tanggalSelesai));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TransaksiResponse> updateTransaksi(
            @PathVariable Long id,
            @Valid @RequestBody TransaksiRequest request) {
        return ResponseEntity.ok(transaksiService.updateTransaksi(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> hapusTransaksi(@PathVariable Long id) {
        transaksiService.hapusTransaksi(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/ringkasan")
    public ResponseEntity<RingkasanKeuanganResponse> ambilRingkasan(
            @RequestParam(required = false) Integer bulan,
            @RequestParam(required = false) Integer tahun) {
        return ResponseEntity.ok(transaksiService.ambilRingkasanKeuangan(bulan, tahun));
    }
}