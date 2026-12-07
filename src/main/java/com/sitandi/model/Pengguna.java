
package com.sitandi.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Akun pengguna aplikasi SITANDI-TND.
 *
 * Akun lokal aplikasi memiliki role ADMIN atau USER.
 * Untuk USER, Admin dapat menetapkan instansi yang boleh diakses.
 */
@Entity
@Table(name = "pengguna")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Pengguna {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nama;

    @Column(nullable = false, unique = true)
    private String username;

    /**
     * Password disimpan dalam bentuk hash BCrypt.
     */
    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Role role;

    @Column
    private String email;

    /**
     * Status akun.
     *
     * Akun aktif dapat melakukan login.
     * Akun nonaktif tidak dapat melakukan login.
     *
     * Default TRUE digunakan agar akun lama tetap aktif
     * ketika kolom ini ditambahkan ke database.
     */
    @Column(
        nullable = false,
        columnDefinition = "boolean not null default true"
    )
    private boolean aktif;

    /**
     * Relasi OPD yang sudah digunakan oleh aplikasi.
     *
     * Relasi ini tetap dipertahankan agar tidak mengganggu
     * fitur aplikasi yang sudah berjalan.
     */
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "opd_id")
    private Opd opd;

    /**
     * Kode instansi yang ditetapkan oleh Admin untuk akun USER.
     *
     * Kode ini harus berasal dari daftar INSTANSI pada
     * data TreeView (tree.html).
     *
     * USER hanya boleh melihat instansi yang ditetapkan
     * beserta seluruh turunannya.
     *
     * ADMIN dapat mengakses seluruh data TreeView.
     *
     * NULL diperbolehkan untuk akun lama atau akun ADMIN.
     */
    @Column(name = "kode_instansi", length = 50)
    private String kodeInstansi;
}
