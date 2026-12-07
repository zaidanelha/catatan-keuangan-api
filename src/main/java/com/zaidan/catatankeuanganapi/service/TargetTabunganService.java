package com.zaidan.catatankeuanganapi.service;

import com.zaidan.catatankeuanganapi.dto.SetorTabunganRequest;
import com.zaidan.catatankeuanganapi.dto.TargetTabunganRequest;
import com.zaidan.catatankeuanganapi.dto.TargetTabunganResponse;

import java.util.List;

public interface TargetTabunganService {
    TargetTabunganResponse buatTarget(TargetTabunganRequest request);
    List<TargetTabunganResponse> ambilSemuaTarget();
    TargetTabunganResponse setorTabungan(Long id, SetorTabunganRequest request);
    TargetTabunganResponse updateTarget(Long id, TargetTabunganRequest request);
    void hapusTarget(Long id);
}