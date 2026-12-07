package com.zaidan.catatankeuanganapi.dto;

public record RingkasanKeuanganResponse(
        String periode,
        Double totalPemasukan,
        Double totalPengeluaran,
        Double saldoBersih,
        int jumlahTransaksi
) {}