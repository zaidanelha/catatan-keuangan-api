package com.zaidan.catatankeuanganapi.repository;

import com.zaidan.catatankeuanganapi.entity.Transaksi;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TransaksiRepository extends JpaRepository<Transaksi, Long> {

    List<Transaksi> findByUserIdOrderByTanggalTransaksiDesc(Long userId);

    List<Transaksi> findByUserIdAndTanggalTransaksiBetweenOrderByTanggalTransaksiDesc(
            Long userId, LocalDate tanggalMulai, LocalDate tanggalSelesai);

    Optional<Transaksi> findByIdAndUserId(Long id, Long userId);

    @Query("SELECT COALESCE(SUM(t.nominal), 0) FROM Transaksi t " +
            "WHERE t.user.id = :userId AND t.kategori.id = :kategoriId " +
            "AND t.tanggalTransaksi BETWEEN :awalBulan AND :akhirBulan")
    Double hitungTotalKategoriPeriode(
            @Param("userId") Long userId,
            @Param("kategoriId") Long kategoriId,
            @Param("awalBulan") LocalDate awalBulan,
            @Param("akhirBulan") LocalDate akhirBulan);
}