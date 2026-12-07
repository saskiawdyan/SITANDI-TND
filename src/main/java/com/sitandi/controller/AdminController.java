
package com.sitandi.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/** Render halaman area admin. */
@Controller
@RequestMapping("/admin")
public class AdminController {

    @GetMapping("/dashboard")
    public String dashboard() {
        return "admin/dashboard";
    }

    /** Halaman kelola pengguna. */
    @GetMapping("/pengguna")
    public String pengguna() {
        return "admin/pengguna";
    }

    /** Halaman tambah pengguna. */
    @GetMapping("/tambah-pengguna")
    public String tambahPengguna() {
        return "admin/tambah-pengguna";
    }

    /** Halaman activity log. */
    @GetMapping("/activity-log")
    public String activityLog() {
        return "admin/activity-log";
    }
}
