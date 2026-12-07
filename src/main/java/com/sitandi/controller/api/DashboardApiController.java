
package com.sitandi.controller.api;

import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sitandi.model.Pengguna;
import com.sitandi.model.Role;
import com.sitandi.repository.BidangRepository;
import com.sitandi.repository.JabatanStrukturRepository;
import com.sitandi.repository.OpdRepository;
import com.sitandi.repository.PenggunaRepository;
import com.sitandi.repository.WilayahRepository;
import com.sitandi.service.AuthService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/dashboard")
@RequiredArgsConstructor
public class DashboardApiController {

    private final WilayahRepository wilayahRepository;
    private final OpdRepository opdRepository;
    private final BidangRepository bidangRepository;
    private final JabatanStrukturRepository jabatanStrukturRepository;
    private final PenggunaRepository penggunaRepository;
    private final AuthService authService;

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStats(
            Authentication authentication) {

        Pengguna pengguna = authService.getByUsername(
                authentication.getName()
        );

        Map<String, Object> stats = new LinkedHashMap<>();

        // Statistik global hanya untuk ADMIN.
        if (pengguna.getRole() == Role.ADMIN) {
            stats.put("totalWilayah", wilayahRepository.count());
            stats.put("totalOpd", opdRepository.count());
            stats.put("totalBidang", bidangRepository.count());
            stats.put("totalPersonal", jabatanStrukturRepository.count());
            stats.put("totalPengguna", penggunaRepository.count());
        }

        return ResponseEntity.ok(stats);
    }
}
