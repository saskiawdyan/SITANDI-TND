package com.sitandi.controller;

import java.util.Optional;

import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.sitandi.model.Pengguna;
import com.sitandi.repository.PenggunaRepository;

@Controller
@RequestMapping("/organisasi")
public class OrganisasiController {

    private final PenggunaRepository penggunaRepository;

    public OrganisasiController(PenggunaRepository penggunaRepository) {
        this.penggunaRepository = penggunaRepository;
    }

    @GetMapping("/tree")
    public String tree(Authentication authentication, Model model) {

        String kodeInstansiPengguna = null;

        if (authentication != null && authentication.isAuthenticated()) {

            String username = authentication.getName();

            Optional<Pengguna> penggunaOpt =
                    penggunaRepository.findByUsername(username);

            if (penggunaOpt.isPresent()) {
                Pengguna pengguna = penggunaOpt.get();

                if (pengguna.getRole() != null
                        && pengguna.getRole().name().equals("USER")) {
                    kodeInstansiPengguna = pengguna.getKodeInstansi();
                }
            }
        }

        model.addAttribute(
                "kodeInstansiPengguna",
                kodeInstansiPengguna
        );

        return "organisasi/tree";
    }
}
