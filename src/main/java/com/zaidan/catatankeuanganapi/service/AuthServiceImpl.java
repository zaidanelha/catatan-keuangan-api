package com.zaidan.catatankeuanganapi.service;

import com.zaidan.catatankeuanganapi.dto.AuthResponse;
import com.zaidan.catatankeuanganapi.dto.LoginRequest;
import com.zaidan.catatankeuanganapi.dto.RegisterRequest;
import com.zaidan.catatankeuanganapi.entity.Role;
import com.zaidan.catatankeuanganapi.entity.User;
import com.zaidan.catatankeuanganapi.repository.UserRepository;
import com.zaidan.catatankeuanganapi.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    private final AuthenticationManager authenticationManager;

    @Override
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByUsername(request.username())) {
            throw new RuntimeException("Username sudah dipakai, silakan pilih yang lain");
        }

        User userBaru = new User();
        userBaru.setUsername(request.username());
        userBaru.setNamaLengkap(request.namaLengkap());
        userBaru.setPassword(passwordEncoder.encode(request.password()));
        userBaru.setRole(Role.ROLE_USER);

        User tersimpan = userRepository.save(userBaru);
        String token = jwtUtil.generateToken(tersimpan.getUsername(), tersimpan.getRole().name());

        return new AuthResponse(
                token,
                tersimpan.getUsername(),
                tersimpan.getNamaLengkap(),
                tersimpan.getRole().name()
        );
    }

    @Override
    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.username(), request.password())
        );

        User user = userRepository.findByUsername(request.username())
                .orElseThrow(() -> new RuntimeException("User tidak ditemukan"));

        String token = jwtUtil.generateToken(user.getUsername(), user.getRole().name());

        return new AuthResponse(
                token,
                user.getUsername(),
                user.getNamaLengkap(),
                user.getRole().name()
        );
    }
}