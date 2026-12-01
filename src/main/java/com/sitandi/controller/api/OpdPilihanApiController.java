
package com.sitandi.controller.api;

import java.util.List;
import java.util.UUID;
import java.util.Locale;
import java.util.Comparator;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import com.sitandi.dto.OpdPilihanDto;
import com.sitandi.dto.OpdAutoCreateRequestDto;
import com.sitandi.dto.WilayahPilihanDto;
import com.sitandi.model.Opd;
import com.sitandi.model.Wilayah;
import com.sitandi.repository.OpdRepository;
import com.sitandi.repository.WilayahRepository;
import com.sitandi.repository.PenggunaanTndeRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/opd")
@RequiredArgsConstructor
public class OpdPilihanApiController {

    private final OpdRepository opdRepository;
    private final WilayahRepository wilayahRepository;
    private final PenggunaanTndeRepository penggunaanTndeRepository;

    // =========================================================
    // GET SELURUH OPD
    // =========================================================
    @GetMapping
    public List<OpdPilihanDto> getAllOpd() {

        return opdRepository.findAllByOrderByNamaOpdAsc()
                .stream()
                .map(opd -> new OpdPilihanDto(
                        opd.getId(),
                        opd.getKodeOpd(),
                        opd.getNamaOpd()
                ))
                .toList();
    }

    // =========================================================
    // SEARCH OPD UNTUK AUTOCOMPLETE
    // =========================================================
    @GetMapping("/search")
    public List<OpdPilihanDto> searchOpd(
            @RequestParam(name = "q", defaultValue = "") String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            return List.of();
        }

        return opdRepository.findByNamaOpdContainingIgnoreCase(keyword.trim())
                .stream()
                .sorted(Comparator.comparing(
                        Opd::getNamaOpd,
                        String.CASE_INSENSITIVE_ORDER
                ))
                .map(opd -> new OpdPilihanDto(
                        opd.getId(),
                        opd.getKodeOpd(),
                        opd.getNamaOpd()
                ))
                .toList();
    }

    // =========================================================
    // GET DAFTAR WILAYAH UNTUK PILIHAN MANUAL
    // =========================================================
    @GetMapping("/wilayah")
    public List<WilayahPilihanDto> getWilayah() {

        return wilayahRepository.findAll()
                .stream()
                .sorted(Comparator.comparing(
                        Wilayah::getNama,
                        String.CASE_INSENSITIVE_ORDER
                ))
                .map(wilayah -> new WilayahPilihanDto(
                        wilayah.getId(),
                        wilayah.getNama(),
                        wilayah.getTipe().name(),
                        wilayah.getParent() != null
                                ? wilayah.getParent().getId()
                                : null
                ))
                .toList();
    }

    // =========================================================
    // CREATE OPD BARU
    // =========================================================
    @PostMapping("/auto-create")
    public ResponseEntity<?> createOpd(
            @RequestBody OpdAutoCreateRequestDto request) {

        if (request.getNamaOpd() == null
                || request.getNamaOpd().trim().isEmpty()) {

            return ResponseEntity.badRequest()
                    .body("Nama OPD tidak boleh kosong.");
        }

        String namaOpd = request.getNamaOpd().trim();

        // Wilayah yang dipilih manual memiliki prioritas
        Wilayah wilayah = null;

        if (request.getWilayahId() != null) {

            wilayah = wilayahRepository.findById(request.getWilayahId())
                    .orElse(null);

            if (wilayah == null) {
                return ResponseEntity.badRequest()
                        .body("Wilayah yang dipilih tidak ditemukan.");
            }

        } else {

            // Deteksi wilayah berdasarkan nama OPD
            wilayah = detectWilayah(namaOpd);
        }

        // Jika wilayah tidak berhasil dideteksi
        if (wilayah == null) {

            return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY)
                    .body("Wilayah tidak dapat dikenali. Silakan pilih wilayah secara manual.");
        }

        // Validasi duplikasi OPD dalam wilayah yang sama
        boolean duplicate = opdRepository
                .existsByNamaOpdIgnoreCaseAndWilayahId(
                        namaOpd,
                        wilayah.getId()
                );

        if (duplicate) {

            Opd existingOpd = opdRepository
                    .findByNamaOpdIgnoreCaseAndWilayahId(
                            namaOpd,
                            wilayah.getId()
                    )
                    .orElse(null);

            if (existingOpd != null) {

                return ResponseEntity.status(HttpStatus.CONFLICT)
                        .body(new OpdPilihanDto(
                                existingOpd.getId(),
                                existingOpd.getKodeOpd(),
                                existingOpd.getNamaOpd()
                        ));
            }
        }

        // Membuat kode OPD unik
        String kodeOpd = generateKodeOpd(wilayah.getId());

        Opd opd = Opd.builder()
                .namaOpd(namaOpd)
                .kodeOpd(kodeOpd)
                .wilayah(wilayah)
                .build();

        Opd savedOpd = opdRepository.save(opd);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new OpdPilihanDto(
                        savedOpd.getId(),
                        savedOpd.getKodeOpd(),
                        savedOpd.getNamaOpd()
                ));
    }

    // =========================================================
    // HAPUS OPD SEMENTARA
    // Hanya jika belum digunakan dalam Penggunaan TNDE
    // =========================================================
    @DeleteMapping("/{id}/temporary")
    @Transactional
    public ResponseEntity<?> deleteTemporaryOpd(@PathVariable Long id) {

        Opd opd = opdRepository.findById(id)
                .orElse(null);

        // OPD tidak ditemukan
        if (opd == null) {
            return ResponseEntity.notFound().build();
        }

        // OPD sudah digunakan dalam Penggunaan TNDE
        if (penggunaanTndeRepository.findByOpdId(id).isPresent()) {

            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("OPD tidak dapat dihapus karena sudah digunakan dalam data Penggunaan TNDE.");
        }

        // Hapus OPD
        opdRepository.delete(opd);

        return ResponseEntity.ok(
                "OPD sementara berhasil dihapus."
        );
    }

    // =========================================================
    // DETEKSI WILAYAH BERDASARKAN NAMA OPD
    // =========================================================
    private Wilayah detectWilayah(String namaOpd) {

        String input = normalize(namaOpd);

        List<Wilayah> seluruhWilayah = wilayahRepository.findAll();

        return seluruhWilayah.stream()
                .filter(wilayah -> {

                    String namaWilayah = normalize(wilayah.getNama());

                    return !namaWilayah.isEmpty()
                            && input.contains(namaWilayah);
                })
                .sorted((a, b) -> Integer.compare(
                        normalize(b.getNama()).length(),
                        normalize(a.getNama()).length()
                ))
                .findFirst()
                .orElse(null);
    }

    // =========================================================
    // NORMALISASI TEKS
    // =========================================================
    private String normalize(String text) {

        if (text == null) {
            return "";
        }

        return text.toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9 ]", " ")
                .replaceAll("\\s+", " ")
                .trim();
    }

    // =========================================================
    // GENERATE KODE OPD
    // =========================================================
    private String generateKodeOpd(Long wilayahId) {

        String kode;

        do {

            kode = "OPD-" + wilayahId + "-"
                    + UUID.randomUUID()
                            .toString()
                            .substring(0, 8)
                            .toUpperCase(Locale.ROOT);

        } while (opdRepository.findByKodeOpd(kode).isPresent());

        return kode;
    }
}
