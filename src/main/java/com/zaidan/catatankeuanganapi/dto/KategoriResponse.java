package com.zaidan.catatankeuanganapi.dto;

import com.zaidan.catatankeuanganapi.entity.JenisTransaksi;

public record KategoriResponse(
        Long id,
        String namaKategori,
        JenisTransaksi jenis,
        Double batasAnggaranBulanan
) {}