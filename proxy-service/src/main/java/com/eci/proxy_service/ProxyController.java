package com.eci.proxy_service;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProxyController {

    @GetMapping("/compute")
    public String compute(@RequestParam double value) {
        // aquí va la lógica
        return "";
    }
}