package com.sitandi.repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.sitandi.model.ActivityLog;

public interface ActivityLogRepository extends JpaRepository<ActivityLog, Long> {

    List<ActivityLog> findAllByOrderByCreatedAtDesc();

    List<ActivityLog> findByAksiOrderByCreatedAtDesc(String aksi);

    List<ActivityLog> findByCreatedAtBetweenOrderByCreatedAtDesc(
            LocalDateTime start, LocalDateTime end);

    List<ActivityLog> findByAksiAndCreatedAtBetweenOrderByCreatedAtDesc(
            String aksi, LocalDateTime start, LocalDateTime end);

    @Modifying
    @Query("DELETE FROM ActivityLog a WHERE a.pengguna.id = :penggunaId")
    void hapusSemuaByPenggunaId(@Param("penggunaId") Long penggunaId);
}
