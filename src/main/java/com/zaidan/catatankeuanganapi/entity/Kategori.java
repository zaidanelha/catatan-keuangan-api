package com.zaidan.catatankeuanganapi.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "kategori")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Kategori {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String namaKategori;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private JenisTransaksi jenis;

    // Opsional: batas maksimal pengeluaran per bulan untuk kategori ini
    private Double batasAnggaranBulanan;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}