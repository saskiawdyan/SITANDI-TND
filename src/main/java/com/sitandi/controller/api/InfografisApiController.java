
package com.sitandi.controller.api;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sitandi.dto.InfografisPenggunaanDto;
import com.sitandi.model.Pengguna;
import com.sitandi.service.AuthService;
import com.sitandi.service.InfografisPenggunaanService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/infografis")
@RequiredArgsConstructor
public class InfografisApiController {

    private final AuthService authService;
    private final InfografisPenggunaanService infografisPenggunaanService;

    @GetMapping("")
    public ResponseEntity<InfografisPenggunaanDto> ambilInfografis(
            Authentication authentication) {

        Pengguna pengguna = authService.getByUsername(
                authentication.getName()
        );

        InfografisPenggunaanDto infografis =
                infografisPenggunaanService.ambilInfografis(pengguna);

        return ResponseEntity.ok(infografis);
    }
}
