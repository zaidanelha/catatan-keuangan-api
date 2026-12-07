package com.zaidan.catatankeuanganapi.service;

import com.zaidan.catatankeuanganapi.dto.RingkasanKeuanganResponse;
import com.zaidan.catatankeuanganapi.dto.TransaksiRequest;
import com.zaidan.catatankeuanganapi.dto.TransaksiResponse;
import com.zaidan.catatankeuanganapi.entity.JenisTransaksi;
import com.zaidan.catatankeuanganapi.entity.Kategori;
import com.zaidan.catatankeuanganapi.entity.Transaksi;
import com.zaidan.catatankeuanganapi.entity.User;
import com.zaidan.catatankeuanganapi.exception.BadRequestException;
import com.zaidan.catatankeuanganapi.exception.ResourceNotFoundException;
import com.zaidan.catatankeuanganapi.repository.KategoriRepository;
import com.zaidan.catatankeuanganapi.repository.TransaksiRepository;
import com.zaidan.catatankeuanganapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransaksiServiceImpl implements TransaksiService {

    private final TransaksiRepository transaksiRepository;
    private final KategoriRepository kategoriRepository;
    private final UserRepository userRepository;

    private User getUserLogin() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User tidak ditemukan"));
    }

    private String cekPeringatanAnggaran(User user, Kategori kategori, LocalDate tanggal) {
        if (kategori.getJenis() != JenisTransaksi.PENGELUARAN || kategori.getBatasAnggaranBulanan() == null) {
            return null;
        }

        LocalDate awalBulan = tanggal.withDayOfMonth(1);
        LocalDate akhirBulan = tanggal.withDayOfMonth(tanggal.lengthOfMonth());

        Double totalBulanIni = transaksiRepository.hitungTotalKategoriPeriode(
                user.getId(), kategori.getId(), awalBulan, akhirBulan
        );

        double batas = kategori.getBatasAnggaranBulanan();
        if (totalBulanIni > batas) {
            return String.format(
                    "PERINGATAN: Total pengeluaran '%s' bulan ini (Rp %,.0f) sudah melebihi batas anggaran (Rp %,.0f)!",
                    kategori.getNamaKategori(), totalBulanIni, batas
            );
        } else if (totalBulanIni >= 0.8 * batas) {
            long persen = Math.round((totalBulanIni / batas) * 100);
            return String.format(
                    "PERHATIAN: Pengeluaran '%s' bulan ini sudah mencapai %d%% dari batas anggaran (Rp %,.0f / Rp %,.0f).",
                    kategori.getNamaKategori(), persen, totalBulanIni, batas
            );
        }

        return null;
    }

    private TransaksiResponse toResponse(Transaksi transaksi, String peringatan) {
        return new TransaksiResponse(
                transaksi.getId(),
                transaksi.getNominal(),
                transaksi.getCatatan(),
                transaksi.getTanggalTransaksi(),
                transaksi.getKategori().getId(),
                transaksi.getKategori().getNamaKategori(),
                transaksi.getKategori().getJenis(),
                peringatan
        );
    }

    @Override
    public TransaksiResponse tambahTransaksi(TransaksiRequest request) {
        User user = getUserLogin();

        Kategori kategori = kategoriRepository.findByIdAndUserId(request.kategoriId(), user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Kategori dengan ID " + request.kategoriId() + " tidak ditemukan"));

        LocalDate tanggal = (request.tanggalTransaksi() != null) ? request.tanggalTransaksi() : LocalDate.now();

        Transaksi transaksi = new Transaksi();
        transaksi.setNominal(request.nominal());
        transaksi.setCatatan(request.catatan());
        transaksi.setTanggalTransaksi(tanggal);
        transaksi.setKategori(kategori);
        transaksi.setUser(user);

        Transaksi tersimpan = transaksiRepository.save(transaksi);
        String peringatan = cekPeringatanAnggaran(user, kategori, tanggal);

        return toResponse(tersimpan, peringatan);
    }

    @Override
    public List<TransaksiResponse> ambilSemuaTransaksi(LocalDate tanggalMulai, LocalDate tanggalSelesai) {
        User user = getUserLogin();
        List<Transaksi> daftarTransaksi;

        if (tanggalMulai != null && tanggalSelesai != null) {
            if (tanggalMulai.isAfter(tanggalSelesai)) {
                throw new BadRequestException("tanggalMulai tidak boleh lebih besar dari tanggalSelesai");
            }
            daftarTransaksi = transaksiRepository.findByUserIdAndTanggalTransaksiBetweenOrderByTanggalTransaksiDesc(
                    user.getId(), tanggalMulai, tanggalSelesai
            );
        } else if (tanggalMulai != null || tanggalSelesai != null) {
            throw new BadRequestException("Harap isi kedua parameter tanggalMulai dan tanggalSelesai");
        } else {
            daftarTransaksi = transaksiRepository.findByUserIdOrderByTanggalTransaksiDesc(user.getId());
        }

        return daftarTransaksi.stream()
                .map(t -> toResponse(t, null))
                .toList();
    }

    @Override
    public TransaksiResponse updateTransaksi(Long id, TransaksiRequest request) {
        User user = getUserLogin();

        Transaksi transaksi = transaksiRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Transaksi dengan ID " + id + " tidak ditemukan"));

        Kategori kategori = kategoriRepository.findByIdAndUserId(request.kategoriId(), user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Kategori dengan ID " + request.kategoriId() + " tidak ditemukan"));

        LocalDate tanggal = (request.tanggalTransaksi() != null) ? request.tanggalTransaksi() : transaksi.getTanggalTransaksi();

        transaksi.setNominal(request.nominal());
        transaksi.setCatatan(request.catatan());
        transaksi.setTanggalTransaksi(tanggal);
        transaksi.setKategori(kategori);

        Transaksi tersimpan = transaksiRepository.save(transaksi);
        String peringatan = cekPeringatanAnggaran(user, kategori, tanggal);

        return toResponse(tersimpan, peringatan);
    }

    @Override
    public void hapusTransaksi(Long id) {
        User user = getUserLogin();

        Transaksi transaksi = transaksiRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Transaksi dengan ID " + id + " tidak ditemukan"));

        transaksiRepository.delete(transaksi);
    }

    @Override
    public RingkasanKeuanganResponse ambilRingkasanKeuangan(Integer bulan, Integer tahun) {
        User user = getUserLogin();
        LocalDate sekarang = LocalDate.now();

        int targetBulan = (bulan != null) ? bulan : sekarang.getMonthValue();
        int targetTahun = (tahun != null) ? tahun : sekarang.getYear();

        if (targetBulan < 1 || targetBulan > 12) {
            throw new BadRequestException("Parameter bulan harus bernilai antara 1 sampai 12");
        }

        LocalDate awalBulan = LocalDate.of(targetTahun, targetBulan, 1);
        LocalDate akhirBulan = awalBulan.withDayOfMonth(awalBulan.lengthOfMonth());

        List<Transaksi> daftarTransaksi = transaksiRepository.findByUserIdAndTanggalTransaksiBetweenOrderByTanggalTransaksiDesc(
                user.getId(), awalBulan, akhirBulan
        );

        double totalPemasukan = daftarTransaksi.stream()
                .filter(t -> t.getKategori().getJenis() == JenisTransaksi.PEMASUKAN)
                .mapToDouble(Transaksi::getNominal)
                .sum();

        double totalPengeluaran = daftarTransaksi.stream()
                .filter(t -> t.getKategori().getJenis() == JenisTransaksi.PENGELUARAN)
                .mapToDouble(Transaksi::getNominal)
                .sum();

        String periode = String.format("%04d-%02d", targetTahun, targetBulan);

        return new RingkasanKeuanganResponse(
                periode,
                totalPemasukan,
                totalPengeluaran,
                totalPemasukan - totalPengeluaran,
                daftarTransaksi.size()
        );
    }
}