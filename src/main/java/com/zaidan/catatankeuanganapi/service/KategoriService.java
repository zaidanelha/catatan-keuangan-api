package com.zaidan.catatankeuanganapi.service;

import com.zaidan.catatankeuanganapi.dto.KategoriRequest;
import com.zaidan.catatankeuanganapi.dto.KategoriResponse;

import java.util.List;

public interface KategoriService {
    KategoriResponse tambahKategori(KategoriRequest request);
    List<KategoriResponse> ambilSemuaKategori();
    KategoriResponse updateKategori(Long id, KategoriRequest request);
    void hapusKategori(Long id);
}