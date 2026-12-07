
package com.sitandi.dto;

import com.sitandi.model.Role;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO untuk pengelolaan akun pengguna SITANDI-TND.
 *
 * Digunakan untuk:
 * 1. Membuat akun pengguna oleh Admin.
 * 2. Mengubah data akun pengguna.
 * 3. Menampilkan daftar akun pengguna.
 * 4. Menentukan role pengguna.
 * 5. Menentukan instansi yang dapat diakses pengguna.
 *
 * Data instansi mengikuti kode INSTANSI pada TreeView.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PenggunaDto {

    /**
     * ID pengguna.
     */
    private Long id;

    /**
     * Nama lengkap pengguna.
     */
    private String nama;

    /**
     * Username untuk login lokal.
     */
    private String username;

    /**
     * Password untuk proses pembuatan
     * atau perubahan akun.
     *
     * Password harus diproses menggunakan BCrypt
     * sebelum disimpan ke database.
     */
    private String password;

    /**
     * Role pengguna:
     * ADMIN atau USER.
     */
    private Role role;

    /**
     * Email pengguna.
     */
    private String email;

    /**
     * Status akun pengguna.
     *
     * true  = aktif
     * false = nonaktif
     */
    private boolean aktif;

    /**
     * ID OPD lama.
     *
     * Dipertahankan untuk kompatibilitas
     * dengan relasi Opd pada entity Pengguna.
     */
    private Long opdId;

    /**
     * Nama OPD untuk kebutuhan tampilan.
     */
    private String opdNama;

    /**
     * Kode instansi yang ditetapkan Admin.
     *
     * Kode harus berasal dari data INSTANSI
     * pada TreeView (tree.html).
     *
     * Pengguna dengan role USER hanya dapat
     * mengakses instansi yang ditetapkan
     * beserta seluruh turunannya.
     *
     * Pengguna dengan role ADMIN dapat
     * mengakses seluruh data TreeView.
     */
    private String kodeInstansi;

}
