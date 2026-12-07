
package com.sitandi.service.impl;

import java.util.Comparator;
import java.util.List;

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

        if (pengguna == null || pengguna.getRole() == null) {
            throw new IllegalArgumentException(
                    "Pengguna tidak valid."
            );
        }

        List<PenggunaanTnde> daftarPenggunaan;

        // ADMIN dapat melihat seluruh data OPD.
        if (pengguna.getRole() == Role.ADMIN) {

            daftarPenggunaan =
                    repository.findAllByOrderByOpdNamaOpdAsc();

        } else {

            // USER wajib memiliki relasi OPD.
            Opd opd = pengguna.getOpd();

            if (opd == null || opd.getId() == null) {
                throw new IllegalStateException(
                        "Akun pengguna belum terhubung dengan OPD. "
                        + "Silakan hubungi administrator."
                );
            }

            // USER hanya mengambil data OPD miliknya.
            daftarPenggunaan =
                    repository.findAllByOpdIdOrderByOpdNamaOpdAsc(
                            opd.getId()
                    );
        }

        // Menentukan periode data terbaru.
        PenggunaanTnde periodeTerbaru = daftarPenggunaan.stream()
                .max(Comparator
                        .comparing(
                                PenggunaanTnde::getTahun,
                                Comparator.nullsLast(
                                        Comparator.naturalOrder()
                                )
                        )
                        .thenComparing(
                                PenggunaanTnde::getTriwulan,
                                Comparator.nullsLast(
                                        Comparator.naturalOrder()
                                )
                        )
                        .thenComparing(
                                PenggunaanTnde::getTanggalData,
                                Comparator.nullsLast(
                                        Comparator.naturalOrder()
                                )
                        ))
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

                    long sm = item.getSuratMasuk() != null
                            ? item.getSuratMasuk() : 0L;

                    long sk = item.getSuratKeluar() != null
                            ? item.getSuratKeluar() : 0L;

                    long disposisi = item.getDisposisi() != null
                            ? item.getDisposisi() : 0L;

                    Opd opd = item.getOpd();

                    return InfografisPenggunaanDto.DataOpd.builder()
                            .opdId(opd != null ? opd.getId() : null)
                            .kodeOpd(opd != null ? opd.getKodeOpd() : null)
                            .namaOpd(opd != null ? opd.getNamaOpd() : null)
                            .suratMasuk(sm)
                            .suratKeluar(sk)
                            .disposisi(disposisi)
                            .total(sm + sk + disposisi)
                            .build();
                })
                .toList();

        // Menghitung total berdasarkan data yang sudah difilter.
        for (PenggunaanTnde item : daftarPenggunaan) {

            totalSuratMasuk += item.getSuratMasuk() != null
                    ? item.getSuratMasuk() : 0L;

            totalSuratKeluar += item.getSuratKeluar() != null
                    ? item.getSuratKeluar() : 0L;

            totalDisposisi += item.getDisposisi() != null
                    ? item.getDisposisi() : 0L;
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
