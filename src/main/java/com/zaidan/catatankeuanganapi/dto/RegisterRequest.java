package com.zaidan.catatankeuanganapi.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
        @NotBlank(message = "Username wajib diisi")
        @Size(min = 4, max = 20, message = "Username minimal 4 karakter")
        String username,

        @NotBlank(message = "Nama lengkap wajib diisi")
        String namaLengkap,

        @NotBlank(message = "Password wajib diisi")
        @Size(min = 6, message = "Password minimal 6 karakter")
        String password
) {}