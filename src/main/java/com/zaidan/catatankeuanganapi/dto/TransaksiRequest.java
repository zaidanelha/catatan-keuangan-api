package com.zaidan.catatankeuanganapi.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;

public record TransaksiRequest(
        @NotNull(message = "ID kategori wajib diisi")
        Long kategoriId,

        @NotNull(message = "Nominal transaksi wajib diisi")
        @Positive(message = "Nominal harus lebih dari 0")
        Double nominal,

        String catatan,

        // Opsional: jika dikosongkan, otomatis memakai tanggal hari ini
        LocalDate tanggalTransaksi
) {}