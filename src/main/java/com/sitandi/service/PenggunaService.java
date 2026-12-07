
package com.sitandi.service;

import java.io.IOException;
import java.io.InputStream;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.springframework.core.io.ClassPathResource;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sitandi.dto.PenggunaDto;
import com.sitandi.model.Opd;
import com.sitandi.model.Pengguna;
import com.sitandi.model.Role;
import com.sitandi.repository.ActivityLogRepository;
import com.sitandi.repository.OpdRepository;
import com.sitandi.repository.PenggunaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class PenggunaService {

    private static final String JSON_PATH = "static/data/sotk.json";

    /*
     * Pemetaan kode INSTANSI dari sotk.json
     * ke kode OPD yang tersimpan di database.
     *
     * kodeInstansi tetap menggunakan kode dari JSON.
     * Relasi opd menggunakan data OPD dari database.
     */
    private static final Map<String, String> PEMETAAN_OPD = Map.ofEntries(
            Map.entry("000", "RESTORE_TNDE_01"),
            Map.entry("101", "RESTORE_TNDE_13"),
            Map.entry("102", "RESTORE_TNDE_60"),
            Map.entry("103", "RESTORE_TNDE_09"),
            Map.entry("104", "RESTORE_TNDE_03"),
            Map.entry("105", "RESTORE_TNDE_07"),
            Map.entry("106", "RESTORE_TNDE_26"),
            Map.entry("107", "RESTORE_TNDE_11"),
            Map.entry("108", "RESTORE_TNDE_19"),
            Map.entry("109", "RESTORE_TNDE_27")
    );

    private final PenggunaRepository penggunaRepository;
    private final OpdRepository opdRepository;
    private final ActivityLogRepository activityLogRepository;
    private final PasswordEncoder passwordEncoder;
    private final ObjectMapper objectMapper;

    /**
     * Mengambil daftar instansi langsung dari sotk.json.
     * Hanya node dengan tipe INSTANSI yang ditampilkan.
     */
    @Transactional(readOnly = true)
    public List<Map<String, String>> getDaftarInstansi() {

        JsonNode root = bacaJsonTree();
        JsonNode data = root.path("data");

        Map<String, Map<String, String>> instansiMap =
                new LinkedHashMap<>();

        kumpulkanInstansi(data, instansiMap);

        return new ArrayList<>(instansiMap.values());
    }

    /**
     * Membaca file JSON dari resources/static/data/sotk.json.
     */
    private JsonNode bacaJsonTree() {

        try {
            ClassPathResource resource =
                    new ClassPathResource(JSON_PATH);

            if (!resource.exists()) {
                throw new IllegalStateException(
                        "File sotk.json tidak ditemukan: " + JSON_PATH
                );
            }

            try (InputStream inputStream = resource.getInputStream()) {

                JsonNode root = objectMapper.readTree(inputStream);

                if (root == null
                        || !root.hasNonNull("data")
                        || !root.get("data").isObject()) {

                    throw new IllegalStateException(
                            "Struktur sotk.json tidak valid. "
                            + "Pastikan terdapat objek data."
                    );
                }

                return root;
            }

        } catch (IOException e) {

            throw new IllegalStateException(
                    "Gagal membaca file JSON TreeView.",
                    e
            );
        }
    }

    /**
     * Mengumpulkan seluruh node INSTANSI secara rekursif.
     */
    private void kumpulkanInstansi(
            JsonNode node,
            Map<String, Map<String, String>> instansiMap) {

        if (node == null || !node.isObject()) {
            return;
        }

        String tipe = node.path("tipe")
                .asText("")
                .trim()
                .toUpperCase(Locale.ROOT);

        if ("INSTANSI".equals(tipe)) {

            String kode = node.path("kode")
                    .asText("")
                    .trim();

            String nama = node.path("nama")
                    .asText("")
                    .trim();

            if (!kode.isEmpty() && !nama.isEmpty()) {

                String key = kode + "|" + normalisasiNama(nama);

                instansiMap.putIfAbsent(
                        key,
                        Map.of(
                                "kode", kode,
                                "nama", nama
                        )
                );
            }
        }

        JsonNode children = node.path("children");

        if (children.isArray()) {
            for (JsonNode child : children) {
                kumpulkanInstansi(child, instansiMap);
            }
        }
    }

    /**
     * Normalisasi nama untuk menghindari duplikasi.
     */
    private String normalisasiNama(String nama) {

        String normalized = Normalizer.normalize(
                nama == null ? "" : nama.trim(),
                Normalizer.Form.NFD
        );

        return normalized
                .replaceAll("\\p{M}", "")
                .replaceAll("\\s+", " ")
                .toLowerCase(Locale.ROOT);
    }

    /**
     * Memvalidasi kode instansi berdasarkan sotk.json.
     */
    @Transactional(readOnly = true)
    public boolean validasiKodeInstansi(String kodeInstansi) {

        if (kodeInstansi == null || kodeInstansi.isBlank()) {
            return false;
        }

        return getDaftarInstansi()
                .stream()
                .anyMatch(instansi ->
                        instansi.get("kode").equals(kodeInstansi.trim())
                );
    }

    /**
     * Memvalidasi kode instansi dan ketersediaan pemetaan OPD.
     */
    private void validasiInstansi(String kodeInstansi) {

        if (!validasiKodeInstansi(kodeInstansi)) {
            throw new IllegalArgumentException(
                    "Instansi tidak ditemukan dalam data JSON TreeView."
            );
        }

        if (!PEMETAAN_OPD.containsKey(kodeInstansi)) {
            throw new IllegalArgumentException(
                    "Pemetaan instansi ke OPD database belum tersedia."
            );
        }
    }

    /**
     * Mengambil data OPD berdasarkan kode pemetaan database.
     */
    private Opd cariOpdBerdasarkanInstansi(String kodeInstansi) {

        String kodeOpd = PEMETAAN_OPD.get(kodeInstansi);

        if (kodeOpd == null) {
            throw new IllegalArgumentException(
                    "Pemetaan instansi ke OPD database belum tersedia."
            );
        }

        return opdRepository.findByKodeOpd(kodeOpd)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Data OPD dengan kode "
                                + kodeOpd
                                + " tidak ditemukan dalam database."
                        )
                );
    }

    /**
     * Membuat akun pengguna lokal SITANDI.
     *
     * Semua akun yang dibuat melalui fitur ini
     * otomatis menggunakan role USER.
     */
    public PenggunaDto buatPengguna(PenggunaDto dto) {

        validasiDataPengguna(dto);

        String username = dto.getUsername().trim();

        if (penggunaRepository.existsByUsername(username)) {
            throw new IllegalArgumentException(
                    "Username sudah digunakan."
            );
        }

        if (dto.getPassword() == null
                || dto.getPassword().isBlank()) {

            throw new IllegalArgumentException(
                    "Password wajib diisi."
            );
        }

        if (dto.getPassword().length() < 8) {
            throw new IllegalArgumentException(
                    "Password minimal 8 karakter."
            );
        }

        // Role dipaksa USER, tidak mengambil role dari frontend.
        Role role = Role.USER;

        // Validasi kode instansi dari sotk.json.
        String kodeInstansi = siapkanKodeInstansi(
                role,
                dto.getKodeInstansi()
        );

        // Menghubungkan akun dengan OPD database.
        Opd opd = cariOpdBerdasarkanInstansi(kodeInstansi);

        Pengguna pengguna = Pengguna.builder()
                .nama(dto.getNama().trim())
                .username(username)
                .password(passwordEncoder.encode(dto.getPassword()))
                .role(Role.USER)
                .email(dto.getEmail())
                .aktif(dto.isAktif())
                .kodeInstansi(kodeInstansi)
                .opd(opd)
                .build();

        Pengguna tersimpan = penggunaRepository.save(pengguna);

        return konversiDto(tersimpan);
    }

    /**
     * Mengubah data akun pengguna.
     */
    public PenggunaDto ubahPengguna(Long id, PenggunaDto dto) {

        Pengguna pengguna = cariPengguna(id);

        validasiDataPengguna(dto);

        String username = dto.getUsername().trim();

        if (penggunaRepository.existsByUsernameAndIdNot(
                username, id)) {

            throw new IllegalArgumentException(
                    "Username sudah digunakan oleh pengguna lain."
            );
        }

        validasiRole(dto.getRole());

        String kodeInstansi = siapkanKodeInstansi(
                dto.getRole(),
                dto.getKodeInstansi()
        );

        pengguna.setNama(dto.getNama().trim());
        pengguna.setUsername(username);
        pengguna.setEmail(dto.getEmail());
        pengguna.setRole(dto.getRole());
        pengguna.setKodeInstansi(kodeInstansi);
        pengguna.setAktif(dto.isAktif());

        /*
         * ADMIN tidak memiliki OPD tertentu.
         * USER harus memiliki relasi OPD sesuai instansinya.
         */
        if (dto.getRole() == Role.ADMIN) {
            pengguna.setOpd(null);
        } else {
            Opd opd = cariOpdBerdasarkanInstansi(kodeInstansi);
            pengguna.setOpd(opd);
        }

        if (dto.getPassword() != null
                && !dto.getPassword().isBlank()) {

            if (dto.getPassword().length() < 8) {
                throw new IllegalArgumentException(
                        "Password minimal 8 karakter."
                );
            }

            pengguna.setPassword(
                    passwordEncoder.encode(dto.getPassword())
            );
        }

        return konversiDto(penggunaRepository.save(pengguna));
    }

    /**
     * ADMIN tidak dibatasi instansi.
     * USER wajib mempunyai kode instansi dari JSON.
     */
    private String siapkanKodeInstansi(
            Role role,
            String kodeInstansi) {

        if (role == Role.ADMIN) {
            return null;
        }

        if (kodeInstansi == null || kodeInstansi.isBlank()) {
            throw new IllegalArgumentException(
                    "Pengguna dengan role USER wajib memiliki instansi."
            );
        }

        String kode = kodeInstansi.trim();

        validasiInstansi(kode);

        return kode;
    }

    /**
     * Menghapus akun pengguna.
     */
    public void hapusPengguna(Long id) {

        Pengguna pengguna = cariPengguna(id);

        // Hapus hanya activity log milik pengguna yang akan dihapus.
        activityLogRepository.hapusSemuaByPenggunaId(id);

        // Setelah log miliknya terhapus, akun dapat dihapus.
        penggunaRepository.delete(pengguna);
    }

    /**
     * Mengaktifkan atau menonaktifkan akun.
     */
    public PenggunaDto ubahStatus(Long id, boolean aktif) {

        Pengguna pengguna = cariPengguna(id);

        pengguna.setAktif(aktif);

        return konversiDto(
                penggunaRepository.save(pengguna)
        );
    }

    /**
     * Mengambil seluruh pengguna.
     */
    @Transactional(readOnly = true)
    public List<PenggunaDto> getSemuaPengguna() {

        return penggunaRepository
                .findAllByOrderByNamaAsc()
                .stream()
                .map(this::konversiDto)
                .toList();
    }

    /**
     * Mengambil pengguna berdasarkan ID.
     */
    @Transactional(readOnly = true)
    public PenggunaDto getPenggunaById(Long id) {

        return konversiDto(cariPengguna(id));
    }

    /**
     * Mengambil akun berdasarkan username.
     */
    @Transactional(readOnly = true)
    public Pengguna cariPenggunaByUsername(String username) {

        return penggunaRepository.findByUsername(username)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Pengguna tidak ditemukan."
                        )
                );
    }

    private Pengguna cariPengguna(Long id) {

        return penggunaRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Pengguna dengan ID " + id
                                + " tidak ditemukan."
                        )
                );
    }

    /**
     * Validasi data dasar pengguna.
     */
    private void validasiDataPengguna(PenggunaDto dto) {

        if (dto == null) {
            throw new IllegalArgumentException(
                    "Data pengguna tidak boleh kosong."
            );
        }

        if (dto.getNama() == null || dto.getNama().isBlank()) {
            throw new IllegalArgumentException(
                    "Nama pengguna wajib diisi."
            );
        }

        if (dto.getUsername() == null || dto.getUsername().isBlank()) {
            throw new IllegalArgumentException(
                    "Username wajib diisi."
            );
        }
    }

    /**
     * Validasi role pengguna.
     */
    private void validasiRole(Role role) {

        if (role == null) {
            throw new IllegalArgumentException(
                    "Role pengguna wajib dipilih."
            );
        }

        if (role != Role.ADMIN && role != Role.USER) {
            throw new IllegalArgumentException(
                    "Role pengguna tidak valid."
            );
        }
    }

    /**
     * Entity menjadi DTO.
     * Password tidak dikirim ke frontend.
     * Relasi OPD tidak mengubah kode instansi JSON.
     */
    private PenggunaDto konversiDto(Pengguna pengguna) {

        return PenggunaDto.builder()
                .id(pengguna.getId())
                .nama(pengguna.getNama())
                .username(pengguna.getUsername())
                .password(null)
                .role(pengguna.getRole())
                .email(pengguna.getEmail())
                .aktif(pengguna.isAktif())
                .kodeInstansi(pengguna.getKodeInstansi())
                .build();
    }
}
