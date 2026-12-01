
package com.sitandi.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sitandi.model.PenggunaanTnde;

@Repository
public interface PenggunaanTndeRepository
        extends JpaRepository<PenggunaanTnde, Long> {

    List<PenggunaanTnde> findAllByOrderByOpdNamaOpdAsc();

    Optional<PenggunaanTnde> findByOpdId(Long opdId);
}
