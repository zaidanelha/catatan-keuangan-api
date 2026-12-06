package com.zaidan.catatankeuanganapi.dto;

import com.zaidan.catatankeuanganapi.entity.JenisTransaksi;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record KategoriRequest(
        @NotBlank(message = "Nama kategori wajib diisi")
        String namaKategori,

        @NotNull(message = "Jenis wajib diisi (PEMASUKAN atau PENGELUARAN)")
        JenisTransaksi jenis,

        @Positive(message = "Batas anggaran bulanan harus lebih dari 0")
        Double batasAnggaranBulanan
) {}