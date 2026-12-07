
package com.sitandi.controller.api;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sitandi.dto.PenggunaDto;
import com.sitandi.service.AuthService;
import com.sitandi.service.ExportService;
import com.sitandi.service.PenggunaService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/pengguna")
@RequiredArgsConstructor
public class PenggunaApiController {

    private final AuthService authService;
    private final ExportService exportService;
    private final PenggunaService penggunaService;

    /**
     * Mengambil daftar instansi dari sotk.json.
     *
     * GET /api/v1/pengguna/daftar-instansi
     */
    @GetMapping("/daftar-instansi")
    public ResponseEntity<?> daftarInstansi() {

        Map<String, Object> response = new HashMap<>();

        try {
            response.put("success", true);
            response.put("data", penggunaService.getDaftarInstansi());

            return ResponseEntity.ok(response);

        } catch (Exception e) {

            response.put("success", false);
            response.put("message", e.getMessage());

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(response);
        }
    }

    /**
     * Membuat akun pengguna lokal SITANDI.
     *
     * POST /api/v1/pengguna
     */
    @PostMapping(
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<?> buatPengguna(
            @RequestBody PenggunaDto dto) {

        Map<String, Object> response = new HashMap<>();

        try {
            PenggunaDto pengguna = penggunaService.buatPengguna(dto);

            response.put("success", true);
            response.put("message", "Akun pengguna berhasil dibuat.");
            response.put("data", pengguna);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(response);

        } catch (IllegalArgumentException e) {

            response.put("success", false);
            response.put("message", e.getMessage());

            return ResponseEntity
                    .badRequest()
                    .body(response);

        } catch (Exception e) {

            response.put("success", false);
            response.put("message", "Gagal membuat akun pengguna.");

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(response);
        }
    }

    /**
     * Menghapus akun beserta activity log milik akun tersebut.
     *
     * DELETE /api/v1/pengguna/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> hapusPengguna(
            @PathVariable Long id) {

        Map<String, Object> response = new HashMap<>();

        try {
            penggunaService.hapusPengguna(id);

            response.put("success", true);
            response.put("message",
                    "Akun dan seluruh activity log milik pengguna berhasil dihapus.");

            return ResponseEntity.ok(response);

        } catch (IllegalArgumentException e) {

            response.put("success", false);
            response.put("message", e.getMessage());

            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(response);

        } catch (Exception e) {

            response.put("success", false);
            response.put("message",
                    "Gagal menghapus pengguna. Silakan periksa log server.");

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(response);
        }
    }

    /**
     * Export daftar pengguna ke Excel.
     */
    @GetMapping("/export/excel")
    public ResponseEntity<byte[]> exportExcel() {

        byte[] excel = exportService.penggunaKeExcel(
                authService.daftarSemuaPengguna()
        );

        return ResponseEntity.ok()
                .header(
                    "Content-Disposition",
                    "attachment; filename=\"daftar-pengguna.xlsx\""
                )
                .contentType(MediaType.parseMediaType(
                    "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
                ))
                .body(excel);
    }

    /**
     * Export daftar pengguna ke PDF.
     */
    @GetMapping("/export/pdf")
    public ResponseEntity<byte[]> exportPdf() {

        byte[] pdf = exportService.penggunaKePdf(
                authService.daftarSemuaPengguna(),
                "Daftar Pengguna SITANDI"
        );

        return ResponseEntity.ok()
                .header(
                    "Content-Disposition",
                    "attachment; filename=\"daftar-pengguna.pdf\""
                )
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }
}
