package com.zaidan.catatankeuanganapi.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record SetorTabunganRequest(
        @NotNull(message = "Nominal setoran wajib diisi")
        @Positive(message = "Nominal setoran harus lebih dari 0")
        Double nominalSetoran
) {}