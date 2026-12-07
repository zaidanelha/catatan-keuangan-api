package com.zaidan.catatankeuanganapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.time.LocalDate;

public record TargetTabunganRequest(
        @NotBlank(message = "Nama target tabungan wajib diisi")
        String namaTarget,

        @NotNull(message = "Nominal target wajib diisi")
        @Positive(message = "Nominal target harus lebih dari 0")
        Double nominalTarget,

        LocalDate tenggatWaktu
) {}