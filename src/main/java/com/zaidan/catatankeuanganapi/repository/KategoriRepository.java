package com.zaidan.catatankeuanganapi.repository;

import com.zaidan.catatankeuanganapi.entity.Kategori;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface KategoriRepository extends JpaRepository<Kategori, Long> {
    List<Kategori> findByUserId(Long userId);
    Optional<Kategori> findByIdAndUserId(Long id, Long userId);
    boolean existsByNamaKategoriIgnoreCaseAndUserId(String namaKategori, Long userId);
}