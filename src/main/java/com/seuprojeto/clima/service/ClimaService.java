package com.seuprojeto.clima.service;

import com.seuprojeto.clima.model.ClimaDados;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ClimaService {

    public ClimaDados buscarClima(double lat, double lon) {

        String url = "https://api.open-meteo.com/v1/forecast?latitude=" + lat +
                "&longitude=" + lon +
                "&current=temperature_2m,windspeed_10m,weathercode";

        RestTemplate restTemplate = new RestTemplate();

        return restTemplate.getForObject(url, ClimaDados.class);
    }

    public String traduzirCodigo(int code) {
        if (code == 0) return "Céu limpo";
        if (code <= 3) return "Parcialmente nublado";
        if (code <= 48) return "Neblina";
        if (code <= 67) return "Chuva";
        if (code <= 77) return "Neve";
        if (code <= 82) return "Pancadas de chuva";
        return "Desconhecido";
    }
}