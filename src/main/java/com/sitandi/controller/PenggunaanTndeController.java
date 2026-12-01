
package com.sitandi.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/penggunaan-tnde")
public class PenggunaanTndeController {

    @GetMapping
    public String index() {
        return "admin/penggunaan-tnde";
    }
}
