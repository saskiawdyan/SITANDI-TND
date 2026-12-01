
package com.sitandi.dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class PenggunaanTndeResponseDto {

    private Long id;
    private Long opdId;
    private String namaOpd;
    private Integer suratMasuk;
    private Integer suratKeluar;
    private Integer disposisi;
    private Long totalPenggunaan;
    private String triwulan;
    private Integer tahun;
    private LocalDate tanggalData;
}
