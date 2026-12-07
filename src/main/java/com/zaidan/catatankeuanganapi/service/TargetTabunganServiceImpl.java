package com.zaidan.catatankeuanganapi.service;

import com.zaidan.catatankeuanganapi.dto.SetorTabunganRequest;
import com.zaidan.catatankeuanganapi.dto.TargetTabunganRequest;
import com.zaidan.catatankeuanganapi.dto.TargetTabunganResponse;
import com.zaidan.catatankeuanganapi.entity.TargetTabungan;
import com.zaidan.catatankeuanganapi.entity.User;
import com.zaidan.catatankeuanganapi.exception.ResourceNotFoundException;
import com.zaidan.catatankeuanganapi.repository.TargetTabunganRepository;
import com.zaidan.catatankeuanganapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TargetTabunganServiceImpl implements TargetTabunganService {

    private final TargetTabunganRepository targetTabunganRepository;
    private final UserRepository userRepository;

    private User getUserLogin() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("User tidak ditemukan"));
    }

    private TargetTabunganResponse toResponse(TargetTabungan target) {
        double sisa = Math.max(0.0, target.getNominalTarget() - target.getNominalTerkumpul());
        double persen = (target.getNominalTarget() > 0)
                ? Math.min(100.0, Math.round((target.getNominalTerkumpul() / target.getNominalTarget()) * 1000.0) / 10.0)
                : 0.0;

        return new TargetTabunganResponse(
                target.getId(),
                target.getNamaTarget(),
                target.getNominalTarget(),
                target.getNominalTerkumpul(),
                sisa,
                persen,
                target.getTenggatWaktu(),
                target.isTercapai()
        );
    }

    @Override
    public TargetTabunganResponse buatTarget(TargetTabunganRequest request) {
        User user = getUserLogin();

        TargetTabungan target = new TargetTabungan();
        target.setNamaTarget(request.namaTarget());
        target.setNominalTarget(request.nominalTarget());
        target.setNominalTerkumpul(0.0);
        target.setTenggatWaktu(request.tenggatWaktu());
        target.setTercapai(false);
        target.setUser(user);

        return toResponse(targetTabunganRepository.save(target));
    }

    @Override
    public List<TargetTabunganResponse> ambilSemuaTarget() {
        User user = getUserLogin();
        return targetTabunganRepository.findByUserId(user.getId())
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    public TargetTabunganResponse setorTabungan(Long id, SetorTabunganRequest request) {
        User user = getUserLogin();

        TargetTabungan target = targetTabunganRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Target tabungan dengan ID " + id + " tidak ditemukan"));

        double totalBaru = target.getNominalTerkumpul() + request.nominalSetoran();
        target.setNominalTerkumpul(totalBaru);

        if (totalBaru >= target.getNominalTarget()) {
            target.setTercapai(true);
        }

        return toResponse(targetTabunganRepository.save(target));
    }

    @Override
    public TargetTabunganResponse updateTarget(Long id, TargetTabunganRequest request) {
        User user = getUserLogin();

        TargetTabungan target = targetTabunganRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Target tabungan dengan ID " + id + " tidak ditemukan"));

        target.setNamaTarget(request.namaTarget());
        target.setNominalTarget(request.nominalTarget());
        target.setTenggatWaktu(request.tenggatWaktu());
        target.setTercapai(target.getNominalTerkumpul() >= request.nominalTarget());

        return toResponse(targetTabunganRepository.save(target));
    }

    @Override
    public void hapusTarget(Long id) {
        User user = getUserLogin();

        TargetTabungan target = targetTabunganRepository.findByIdAndUserId(id, user.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Target tabungan dengan ID " + id + " tidak ditemukan"));

        targetTabunganRepository.delete(target);
    }
}