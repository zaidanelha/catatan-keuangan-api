package com.zaidan.catatankeuanganapi.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "target_tabungan")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TargetTabungan {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String namaTarget;

    @Column(nullable = false)
    private Double nominalTarget;

    @Column(nullable = false)
    private Double nominalTerkumpul = 0.0;

    private LocalDate tenggatWaktu;

    private boolean tercapai = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
}