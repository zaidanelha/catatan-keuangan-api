package com.zaidan.catatankeuanganapi.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.zaidan.catatankeuanganapi.entity.JenisTransaksi;
import java.time.LocalDate;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record TransaksiResponse(
        Long id,
        Double nominal,
        String catatan,
        LocalDate tanggalTransaksi,
        Long kategoriId,
        String namaKategori,
        JenisTransaksi jenis,
        String peringatanAnggaran
) {}