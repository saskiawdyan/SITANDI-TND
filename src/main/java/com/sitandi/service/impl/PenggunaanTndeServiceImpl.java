
package com.sitandi.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sitandi.model.Opd;
import com.sitandi.model.PenggunaanTnde;
import com.sitandi.repository.OpdRepository;
import com.sitandi.repository.PenggunaanTndeRepository;
import com.sitandi.service.PenggunaanTndeService;

import jakarta.persistence.EntityNotFoundException;

@Service
@Transactional
public class PenggunaanTndeServiceImpl implements PenggunaanTndeService {

    private final PenggunaanTndeRepository repository;
    private final OpdRepository opdRepository;

    public PenggunaanTndeServiceImpl(
            PenggunaanTndeRepository repository,
            OpdRepository opdRepository) {
        this.repository = repository;
        this.opdRepository = opdRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<PenggunaanTnde> getAll() {
        return repository.findAllByOrderByOpdNamaOpdAsc();
    }

    @Override
    @Transactional(readOnly = true)
    public PenggunaanTnde getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "Data penggunaan TNDE tidak ditemukan."));
    }

    @Override
    public PenggunaanTnde simpan(PenggunaanTnde dataBaru) {

        if (dataBaru.getOpd() == null || dataBaru.getOpd().getId() == null) {
            throw new IllegalArgumentException("OPD wajib dipilih.");
        }

        Long opdId = dataBaru.getOpd().getId();

        Opd opd = opdRepository.findById(opdId)
                .orElseThrow(() ->
                        new EntityNotFoundException("OPD tidak ditemukan."));

        if (repository.findByOpdId(opdId).isPresent()) {
            throw new IllegalArgumentException(
                    "Data penggunaan TNDE untuk OPD ini sudah ada. Gunakan fitur edit untuk memperbarui.");
        }

        validasi(dataBaru);

        dataBaru.setOpd(opd);

        return repository.save(dataBaru);
    }

    @Override
    public PenggunaanTnde update(Long id, PenggunaanTnde dataBaru) {

        PenggunaanTnde dataLama = getById(id);

        validasi(dataBaru);

        dataLama.setSuratMasuk(dataBaru.getSuratMasuk());
        dataLama.setSuratKeluar(dataBaru.getSuratKeluar());
        dataLama.setDisposisi(dataBaru.getDisposisi());
        dataLama.setTanggalData(dataBaru.getTanggalData());
        dataLama.setTriwulan(dataBaru.getTriwulan());
        dataLama.setTahun(dataBaru.getTahun());

        return repository.save(dataLama);
    }

    @Override
    public void hapus(Long id) {
        PenggunaanTnde data = getById(id);
        repository.delete(data);
    }

    private void validasi(PenggunaanTnde data) {

        if (data.getSuratMasuk() == null || data.getSuratMasuk() < 0) {
            throw new IllegalArgumentException(
                    "Jumlah surat masuk tidak boleh kosong atau negatif.");
        }

        if (data.getSuratKeluar() == null || data.getSuratKeluar() < 0) {
            throw new IllegalArgumentException(
                    "Jumlah surat keluar tidak boleh kosong atau negatif.");
        }

        if (data.getDisposisi() == null || data.getDisposisi() < 0) {
            throw new IllegalArgumentException(
                    "Jumlah disposisi tidak boleh kosong atau negatif.");
        }

        if (data.getTanggalData() == null) {
            throw new IllegalArgumentException("Tanggal data wajib diisi.");
        }

        if (data.getTriwulan() == null ||
                !data.getTriwulan().matches("TW [1-4]")) {
            throw new IllegalArgumentException(
                    "Triwulan harus diisi dengan TW 1, TW 2, TW 3, atau TW 4.");
        }

        if (data.getTahun() == null ||
                data.getTahun() < 2000 ||
                data.getTahun() > 2100) {
            throw new IllegalArgumentException("Tahun pelaporan tidak valid.");
        }
    }
}
