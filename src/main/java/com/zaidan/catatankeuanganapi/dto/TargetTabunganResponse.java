package com.zaidan.catatankeuanganapi.dto;

import java.time.LocalDate;

public record TargetTabunganResponse(
        Long id,
        String namaTarget,
        Double nominalTarget,
        Double nominalTerkumpul,
        Double sisaTarget,
        double persentaseTercapai,
        LocalDate tenggatWaktu,
        boolean tercapai
) {}