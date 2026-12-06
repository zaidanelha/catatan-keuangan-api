package com.zaidan.catatankeuanganapi.service;

import com.zaidan.catatankeuanganapi.dto.KategoriRequest;
import com.zaidan.catatankeuanganapi.dto.KategoriResponse;
import com.zaidan.catatankeuanganapi.entity.JenisTransaksi;
import com.zaidan.catatankeuanganapi.entity.Kategori;
import com.zaidan.catatankeuanganapi.entity.User;
import com.zaidan.catatankeuanganapi.exception.BadRequestException;
import com.zaidan.catatankeuanganapi.exception.ResourceNotFoundException;
import com.zaidan.catatankeuanganapi.repository.KategoriRepository;
import com.zaidan.catatankeuanganapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class KategoriServiceImpl implements KategoriService {

    private final KategoriRepository kategoriRepository;
    private final UserRepository userRepository;

    private User getUserLogin() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User tidak ditemukan"));
    }

    private KategoriResponse toResponse(Kategori kategori) {
        return new KategoriResponse(
                kategori.getId(),
                kategori.getNamaKategori(),
                kategori.getJenis(),
                kategori.getBatasAnggaranBulanan()
        );
    }

    @Override
    public KategoriResponse tambahKategori(KategoriRequest request) {
        User user = getUserLogin();

        if (kategoriRepository.existsByNamaKategoriIgnoreCaseAndUserId(request.namaKategori(), user.getId())) {
            throw new BadRequestException("Kategori '" + request.namaKategori() + "' sudah ada");
        }

        if (request.jenis() == JenisTransaksi.PEMASUKAN && request.batasAnggaranBulanan() != null) {
            throw new BadRequestException("Batas anggaran bulanan hanya berlaku untuk kategori PENGELUARAN");
        }

        Kategori kategori = new Kategori();
        kategori.setNamaKategori(request.namaKategori());
        kategori.setJenis(request.jenis());
        kategori.setBatasAnggaranBulanan(request.batasAnggaranBulanan());
        kategori.setUser(user);

        return toResponse(kategoriRepository.save(kategori));
    }

    @Override
    public List<KategoriResponse> ambilSemuaKategori() {
        User user = getUserLogin();
        return kategoriRepository.findByUserId(user.getId())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public KategoriResponse updateKategori(Long id, KategoriRequest request) {
        User user = getUserLogin();

        Kategori kategori = kategoriRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Kategori dengan ID " + id + " tidak ditemukan"));

        boolean namaBerubah = !kategori.getNamaKategori().equalsIgnoreCase(request.namaKategori());
        if (namaBerubah && kategoriRepository.existsByNamaKategoriIgnoreCaseAndUserId(request.namaKategori(), user.getId())) {
            throw new BadRequestException("Kategori '" + request.namaKategori() + "' sudah ada");
        }

        if (request.jenis() == JenisTransaksi.PEMASUKAN && request.batasAnggaranBulanan() != null) {
            throw new BadRequestException("Batas anggaran bulanan hanya berlaku untuk kategori PENGELUARAN");
        }

        kategori.setNamaKategori(request.namaKategori());
        kategori.setJenis(request.jenis());
        kategori.setBatasAnggaranBulanan(request.batasAnggaranBulanan());

        return toResponse(kategoriRepository.save(kategori));
    }

    @Override
    public void hapusKategori(Long id) {
        User user = getUserLogin();

        Kategori kategori = kategoriRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Kategori dengan ID " + id + " tidak ditemukan"));

        kategoriRepository.delete(kategori);
    }
}