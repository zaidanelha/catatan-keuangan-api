package com.zaidan.catatankeuanganapi.repository;

import com.zaidan.catatankeuanganapi.entity.TargetTabungan;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface TargetTabunganRepository extends JpaRepository<TargetTabungan, Long> {
    List<TargetTabungan> findByUserId(Long userId);
    Optional<TargetTabungan> findByIdAndUserId(Long id, Long userId);
}