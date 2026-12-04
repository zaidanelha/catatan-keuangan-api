package com.zaidan.catatankeuanganapi.dto;

public record AuthResponse(
        String token,
        String username,
        String namaLengkap,
        String role
) {}