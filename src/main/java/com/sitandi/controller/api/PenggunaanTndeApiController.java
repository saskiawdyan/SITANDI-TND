
package com.sitandi.controller.api;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sitandi.dto.PenggunaanTndeResponseDto;
import com.sitandi.model.PenggunaanTnde;
import com.sitandi.service.PenggunaanTndeService;

@RestController
@RequestMapping("/api/v1/penggunaan-tnde")
@PreAuthorize("hasRole('ADMIN')")
public class PenggunaanTndeApiController {

    private final PenggunaanTndeService service;

    public PenggunaanTndeApiController(PenggunaanTndeService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<PenggunaanTndeResponseDto>> getAll() {

        List<PenggunaanTndeResponseDto> hasil = service.getAll()
                .stream()
                .map(this::convertToDto)
                .toList();

        return ResponseEntity.ok(hasil);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PenggunaanTndeResponseDto> getById(
            @PathVariable Long id) {

        PenggunaanTnde data = service.getById(id);

        return ResponseEntity.ok(convertToDto(data));
    }

    @PostMapping
    public ResponseEntity<PenggunaanTndeResponseDto> simpan(
            @RequestBody PenggunaanTnde data) {

        PenggunaanTnde hasil = service.simpan(data);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(convertToDto(hasil));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PenggunaanTndeResponseDto> update(
            @PathVariable Long id,
            @RequestBody PenggunaanTnde data) {

        PenggunaanTnde hasil = service.update(id, data);

        return ResponseEntity.ok(convertToDto(hasil));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> hapus(@PathVariable Long id) {

        service.hapus(id);

        return ResponseEntity.noContent().build();
    }

    private PenggunaanTndeResponseDto convertToDto(
            PenggunaanTnde data) {

        return new PenggunaanTndeResponseDto(
                data.getId(),
                data.getOpd() != null ? data.getOpd().getId() : null,
                data.getOpd() != null ? data.getOpd().getNamaOpd() : null,
                data.getSuratMasuk(),
                data.getSuratKeluar(),
                data.getDisposisi(),
                data.getTotalPenggunaan(),
                data.getTriwulan(),
                data.getTahun(),
                data.getTanggalData()
        );
    }
}

