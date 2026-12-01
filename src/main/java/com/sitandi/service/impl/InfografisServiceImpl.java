package com.sitandi.service.impl;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.sitandi.dto.InfografisSuratDto;
import com.sitandi.dto.SuratMasukResponseDto.SuratDto;
import com.sitandi.exception.TndeLoginException;
import com.sitandi.service.InfografisService;
import com.sitandi.service.SuratMasukService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InfografisServiceImpl implements InfografisService {

    private final SuratMasukService suratMasukService;
@Value("${infografis.dummy-enabled:false}")
private boolean dummyEnabled;

    @Override
    public InfografisSuratDto ambilInfografisSurat(String tndeToken, int tahun) {

        List<SuratDto> daftarSurat;

        /*
         * MODE DEVELOPMENT
         *
         * Jika token TNDE tidak tersedia, gunakan data dummy agar
         * fitur infografis tetap dapat dikembangkan secara lokal.
         *
         * Jika token tersedia, gunakan data asli dari TNDE.
         */
        if (tndeToken == null || tndeToken.isBlank()) {

    if (dummyEnabled) {
        daftarSurat = buatDataDummy();
    } else {
        throw new TndeLoginException(
                "Token TNDE tidak tersedia. Silakan masuk melalui TNDE."
        );
    }

} else {
    daftarSurat = suratMasukService.ambilSuratMasuk(tndeToken, tahun);
}

        // 1. Hitung total surat masuk
        long totalSuratMasuk = daftarSurat.size();
// Hitung total disposisi
long totalDisposisi = daftarSurat.stream()
        .mapToLong(SuratDto::getJumlahDisposisi)
        .sum();
        // 2. Kelompokkan berdasarkan bulan
        Map<String, Long> suratMasukPerBulan =
                hitungSuratPerBulan(daftarSurat);

        // 3. Kelompokkan berdasarkan status
        Map<String, Long> suratMasukPerStatus =
                daftarSurat.stream()
                        .collect(Collectors.groupingBy(
                                surat -> normalisasi(surat.getStatusSurat()),
                                LinkedHashMap::new,
                                Collectors.counting()
                        ));

        // 4. Kelompokkan berdasarkan pengirim
        Map<String, Long> suratMasukPerPengirim =
                daftarSurat.stream()
                        .collect(Collectors.groupingBy(
                                surat -> normalisasi(surat.getInstansi()),
                                Collectors.counting()
                        ))
                        .entrySet()
                        .stream()
                        .sorted(
                                Map.Entry.<String, Long>comparingByValue(
                                        Comparator.reverseOrder()
                                )
                        )
                        .limit(10)
                        .collect(Collectors.toMap(
                                Map.Entry::getKey,
                                Map.Entry::getValue,
                                (lama, baru) -> lama,
                                LinkedHashMap::new
                        ));

        return InfografisSuratDto.builder()
                .tahun(tahun)
                .totalSuratMasuk(totalSuratMasuk)
                .totalDisposisi(totalDisposisi)
                .suratMasukPerBulan(suratMasukPerBulan)
                .suratMasukPerStatus(suratMasukPerStatus)
                .suratMasukPerPengirim(suratMasukPerPengirim)
                .build();
    }

    /**
     * Data sementara untuk development ketika TNDE tidak dapat diakses.
     */
    private List<SuratDto> buatDataDummy() {

        List<SuratDto> daftar = new ArrayList<>();

        daftar.add(buatSurat(
                "2026-01-10",
                "Dinas Pendidikan",
                "Selesai"
        ));

        daftar.add(buatSurat(
                "2026-01-20",
                "Dinas Pendidikan",
                "Selesai"
        ));

        daftar.add(buatSurat(
                "2026-02-05",
                "Bappeda",
                "Diproses"
        ));

        daftar.add(buatSurat(
                "2026-02-17",
                "Dinas Kesehatan",
                "Selesai"
        ));

        daftar.add(buatSurat(
                "2026-03-03",
                "Bappeda",
                "Diproses"
        ));

        daftar.add(buatSurat(
                "2026-03-15",
                "Dinas Pendidikan",
                "Baru"
        ));

        daftar.add(buatSurat(
                "2026-04-07",
                "Dinas Kominfo",
                "Selesai"
        ));

        daftar.add(buatSurat(
                "2026-05-11",
                "Dinas Kesehatan",
                "Baru"
        ));

        daftar.add(buatSurat(
                "2026-06-19",
                "Bappeda",
                "Selesai"
        ));

        daftar.add(buatSurat(
                "2026-07-25",
                "Dinas Kominfo",
                "Diproses"
        ));

        daftar.add(buatSurat(
                "2026-08-08",
                "Dinas Pendidikan",
                "Selesai"
        ));

        daftar.add(buatSurat(
                "2026-09-14",
                "Dinas Kominfo",
                "Baru"
        ));

        return daftar;
    }

    /**
     * Helper untuk membuat data surat dummy.
     */
    private SuratDto buatSurat(
        String tanggal,
        String instansi,
        String status) {

    SuratDto surat = new SuratDto();

    surat.setTanggal(tanggal);
    surat.setInstansi(instansi);
    surat.setStatusSurat(status);

    if ("Diproses".equalsIgnoreCase(status)
            || "Selesai".equalsIgnoreCase(status)) {
        surat.setJumlahDisposisi(1);
    } else {
        surat.setJumlahDisposisi(0);
    }

    return surat;
}

    private Map<String, Long> hitungSuratPerBulan(
            List<SuratDto> daftarSurat) {

        Map<String, Long> hasil = new LinkedHashMap<>();

        // Januari sampai Desember selalu ditampilkan
        for (int bulan = 1; bulan <= 12; bulan++) {

            String namaBulan = java.time.Month.of(bulan)
                    .getDisplayName(
                            TextStyle.FULL,
                            new Locale("id", "ID")
                    );

            hasil.put(namaBulan, 0L);
        }

        for (SuratDto surat : daftarSurat) {

           LocalDate tanggal = parseTanggal(
        surat.getTanggal()
);

            if (tanggal != null) {

                String namaBulan = tanggal.getMonth()
                        .getDisplayName(
                                TextStyle.FULL,
                                new Locale("id", "ID")
                        );

                hasil.put(
                        namaBulan,
                        hasil.getOrDefault(
                                namaBulan,
                                0L
                        ) + 1
                );
            }
        }

        return hasil;
    }

    private LocalDate parseTanggal(String tanggal) {

        if (tanggal == null || tanggal.isBlank()) {
            return null;
        }

        try {
            return LocalDate.parse(
                    tanggal.substring(0, 10),
                    DateTimeFormatter.ISO_LOCAL_DATE
            );
        } catch (
                DateTimeParseException |
                IndexOutOfBoundsException ex) {

            return null;
        }
    }

    private String normalisasi(String nilai) {

        if (nilai == null || nilai.isBlank()) {
            return "Tidak diketahui";
        }

        return nilai.trim();
    }
}