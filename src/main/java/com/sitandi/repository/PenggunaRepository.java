package com.sitandi.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sitandi.model.Pengguna;
import com.sitandi.model.Role;

@Repository
public interface PenggunaRepository extends JpaRepository<Pengguna, Long> {

    Optional<Pengguna> findByUsername(String username);

    boolean existsByUsername(String username);

    boolean existsByUsernameAndIdNot(String username, Long id);

    Optional<Pengguna> findByEmail(String email);

    List<Pengguna> findAllByOrderByNamaAsc();

    List<Pengguna> findAllByOrderByIdDesc();

    List<Pengguna> findByAktifTrueOrderByNamaAsc();

    List<Pengguna> findByAktifFalseOrderByNamaAsc();

    List<Pengguna> findByAktifFalseOrderByIdDesc();

    List<Pengguna> findByKodeInstansi(String kodeInstansi);

    List<Pengguna> findByKodeInstansiAndAktifTrue(String kodeInstansi);

    long countByRoleAndAktifTrue(Role role);

    List<Pengguna> findByNamaContainingIgnoreCaseOrUsernameContainingIgnoreCase(
            String nama,
            String username
    );
}
