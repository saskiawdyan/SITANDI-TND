package com.sitandi.dto;

import java.util.Map;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InfografisSuratDto {

    private int tahun;

    // Ringkasan
    private long totalSuratMasuk;
    private long totalDisposisi;

    // Data yang sudah diolah backend untuk langsung dirender frontend
    private Map<String, Long> suratMasukPerBulan;
    private Map<String, Long> suratMasukPerStatus;
    private Map<String, Long> suratMasukPerPengirim;
}