package com.sitandi.service.impl;

import java.util.List;
import java.util.Comparator;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sitandi.dto.InfografisPenggunaanDto;
import com.sitandi.model.Opd;
import com.sitandi.model.Pengguna;
import com.sitandi.model.PenggunaanTnde;
import com.sitandi.model.Role;
import com.sitandi.repository.PenggunaanTndeRepository;
import com.sitandi.service.InfografisPenggunaanService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class InfografisPenggunaanServiceImpl
        implements InfografisPenggunaanService {

    private final PenggunaanTndeRepository repository;

    @Override
    public InfografisPenggunaanDto ambilInfografis(Pengguna pengguna) {

        List<PenggunaanTnde> daftarPenggunaan;

        if (pengguna.getRole() == Role.ADMIN) {

            daftarPenggunaan =
                    repository.findAllByOrderByOpdNamaOpdAsc();

        } else {

            Opd opd = pengguna.getOpd();

            if (opd == null) {
                throw new IllegalStateException(
                        "Akun pengguna belum terhubung dengan OPD."
                );
            }

            daftarPenggunaan = repository.findByOpdId(opd.getId())
                    .map(List::of)
                    .orElse(List.of());
        }

        // Menentukan periode data terbaru
        PenggunaanTnde periodeTerbaru = daftarPenggunaan.stream()
                .max(Comparator
                        .comparing(PenggunaanTnde::getTahun,
                                Comparator.nullsLast(Comparator.naturalOrder()))
                        .thenComparing(PenggunaanTnde::getTriwulan,
                                Comparator.nullsLast(Comparator.naturalOrder()))
                        .thenComparing(PenggunaanTnde::getTanggalData,
                                Comparator.nullsLast(Comparator.naturalOrder())))
                .orElse(null);

        String triwulanTerbaru = periodeTerbaru != null
                ? periodeTerbaru.getTriwulan()
                : null;

        Integer tahunTerbaru = periodeTerbaru != null
                ? periodeTerbaru.getTahun()
                : null;

        long totalSuratMasuk = 0;
        long totalSuratKeluar = 0;
        long totalDisposisi = 0;

        var dataOpd = daftarPenggunaan.stream()
                .map(item -> {

                    long sm = item.getSuratMasuk();
                    long sk = item.getSuratKeluar();
                    long disposisi = item.getDisposisi();

                    return InfografisPenggunaanDto.DataOpd.builder()
                            .opdId(item.getOpd().getId())
                            .kodeOpd(item.getOpd().getKodeOpd())
                            .namaOpd(item.getOpd().getNamaOpd())
                            .suratMasuk(sm)
                            .suratKeluar(sk)
                            .disposisi(disposisi)
                            .total(sm + sk + disposisi)
                            .build();
                })
                .toList();

        for (PenggunaanTnde item : daftarPenggunaan) {
            totalSuratMasuk += item.getSuratMasuk();
            totalSuratKeluar += item.getSuratKeluar();
            totalDisposisi += item.getDisposisi();
        }

        return InfografisPenggunaanDto.builder()
                .totalOpd(daftarPenggunaan.size())
                .totalSuratMasuk(totalSuratMasuk)
                .totalSuratKeluar(totalSuratKeluar)
                .totalDisposisi(totalDisposisi)
                .totalPenggunaan(
                        totalSuratMasuk
                        + totalSuratKeluar
                        + totalDisposisi
                )
                .triwulan(triwulanTerbaru)
                .tahun(tahunTerbaru)
                .data(dataOpd)
                .build();
    }
}