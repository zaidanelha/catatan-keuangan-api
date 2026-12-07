package com.zaidan.catatankeuanganapi.service;

import com.zaidan.catatankeuanganapi.dto.RingkasanKeuanganResponse;
import com.zaidan.catatankeuanganapi.dto.TransaksiRequest;
import com.zaidan.catatankeuanganapi.dto.TransaksiResponse;

import java.time.LocalDate;
import java.util.List;

public interface TransaksiService {
    TransaksiResponse tambahTransaksi(TransaksiRequest request);
    List<TransaksiResponse> ambilSemuaTransaksi(LocalDate tanggalMulai, LocalDate tanggalSelesai);
    TransaksiResponse updateTransaksi(Long id, TransaksiRequest request);
    void hapusTransaksi(Long id);
    RingkasanKeuanganResponse ambilRingkasanKeuangan(Integer bulan, Integer tahun);
}