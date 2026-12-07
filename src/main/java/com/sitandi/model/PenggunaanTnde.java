package com.sitandi.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "penggunaan_tnde")
@Getter
@Setter
public class PenggunaanTnde {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "opd_id", nullable = false, unique = true)
    private Opd opd;

    @Column(name = "surat_masuk", nullable = false)
    private Integer suratMasuk;

    @Column(name = "surat_keluar", nullable = false)
    private Integer suratKeluar;

    @Column(name = "disposisi", nullable = false)
    private Integer disposisi;

    @Column(name = "tanggal_data", nullable = false)
    private LocalDate tanggalData;

    @Column(name = "triwulan", length = 10)
    private String triwulan;

    @Column(name = "tahun")
    private Integer tahun;

    public long getTotalPenggunaan() {
        return (suratMasuk != null ? suratMasuk : 0L)
                + (suratKeluar != null ? suratKeluar : 0L)
                + (disposisi != null ? disposisi : 0L);
    }
}