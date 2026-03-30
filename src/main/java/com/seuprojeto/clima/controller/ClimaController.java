package com.seuprojeto.clima.controller;

import com.seuprojeto.clima.service.ClimaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ClimaController {

    @Autowired
    private ClimaService service;

    @GetMapping("/clima")
    public String formClima() {
        return "clima";
    }

    @PostMapping("/clima")
    public String resultado(@RequestParam double lat,
                            @RequestParam double lon,
                            Model model) {

        var dados = service.buscarClima(lat, lon);

        model.addAttribute("clima", dados.getClimaAtual());
        model.addAttribute("descricao",
                service.traduzirCodigo(dados.getClimaAtual().getWeathercode()));

        return "climaResultado";
    }
}