
package com.sitandi.controller.api;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.sitandi.model.Pengguna;
import com.sitandi.model.Role;
import com.sitandi.repository.PenggunaRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/tree")
@RequiredArgsConstructor
public class TreeInstansiApiController {

    private final PenggunaRepository penggunaRepository;
    private final ObjectMapper objectMapper;

    @GetMapping("/instansi")
    public ResponseEntity<JsonNode> getTreeInstansi(Authentication authentication) {

        // Pastikan pengguna sudah login
        if (authentication == null || !authentication.isAuthenticated()) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Pengguna belum login"
            );
        }

        // Ambil akun lokal berdasarkan username
        Pengguna pengguna = penggunaRepository
                .findByUsername(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.FORBIDDEN,
                        "Akun lokal tidak ditemukan"
                ));

        if (!pengguna.isAktif()) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Akun tidak aktif"
            );
        }

        // Baca JSON asli dari tree.html
        JsonNode root = bacaJsonTree();

        JsonNode data = root.get("data");

        if (data == null || data.isNull()) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Data instansi tidak ditemukan dalam JSON"
            );
        }

        JsonNode dataUntukPengguna;

        // ADMIN mendapatkan seluruh pohon instansi
        if (pengguna.getRole() == Role.ADMIN) {
            dataUntukPengguna = data;
        }

        // USER hanya mendapatkan instansi yang ditugaskan
        else {
            String kodeInstansi = pengguna.getKodeInstansi();

            if (kodeInstansi == null || kodeInstansi.isBlank()) {
                throw new ResponseStatusException(
                        HttpStatus.FORBIDDEN,
                        "Akun belum memiliki instansi"
                );
            }

            List<JsonNode> hasilPencarian = new ArrayList<>();

            cariInstansi(data, kodeInstansi, hasilPencarian);

            if (hasilPencarian.isEmpty()) {
                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Instansi dengan kode " + kodeInstansi + " tidak ditemukan"
                );
            }

            // Jika ada duplikasi instansi, pilih subtree yang paling lengkap
            dataUntukPengguna = hasilPencarian.stream()
                    .max((a, b) -> Integer.compare(
                            hitungJumlahNode(a),
                            hitungJumlahNode(b)
                    ))
                    .orElseThrow();
        }

        // Format respons agar dapat diproses oleh tree.html
        ObjectNode response = objectMapper.createObjectNode();

        response.put("success", true);
        response.set("data", dataUntukPengguna);

        return ResponseEntity.ok(response);
    }

    /**
     * Membaca file JSON yang digunakan oleh tree.html.
     */
    private JsonNode bacaJsonTree() {
        try {
            ClassPathResource resource =
                    new ClassPathResource("static/data/sotk.json");

            try (var inputStream = resource.getInputStream()) {
                return objectMapper.readTree(inputStream);
            }

        } catch (IOException e) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Gagal membaca file sotk.json",
                    e
            );
        }
    }

    /**
     * Mencari node INSTANSI berdasarkan kode secara rekursif.
     */
    private void cariInstansi(
            JsonNode node,
            String kodeInstansi,
            List<JsonNode> hasil
    ) {
        if (node == null || node.isNull()) {
            return;
        }

        String tipe = node.path("tipe").asText("");
        String kode = node.path("kode").asText("");

        if ("INSTANSI".equalsIgnoreCase(tipe)
                && kodeInstansi.equals(kode)) {

            hasil.add(node);
        }

        JsonNode children = node.path("children");

        if (children.isArray()) {
            for (JsonNode child : children) {
                cariInstansi(child, kodeInstansi, hasil);
            }
        }
    }

    /**
     * Menghitung jumlah seluruh node dalam sebuah subtree.
     */
    private int hitungJumlahNode(JsonNode node) {
        if (node == null || node.isNull()) {
            return 0;
        }

        int jumlah = 1;

        JsonNode children = node.path("children");

        if (children.isArray()) {
            for (JsonNode child : children) {
                jumlah += hitungJumlahNode(child);
            }
        }

        return jumlah;
    }
}
