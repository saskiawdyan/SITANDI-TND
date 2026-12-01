package com.sitandi.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InfografisPenggunaanDto {

    private long totalOpd;

    private long totalSuratMasuk;

    private long totalSuratKeluar;

    private long totalDisposisi;

    private long totalPenggunaan;

    // Informasi periode data terbaru
    private String triwulan;

    private Integer tahun;

    private List<DataOpd> data;

    @Getter
    @Setter
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DataOpd {

        private Long opdId;

        private String kodeOpd;

        private String namaOpd;

        private long suratMasuk;

        private long suratKeluar;

        private long disposisi;

        private long total;
    }
}