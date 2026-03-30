package com.seuprojeto.clima.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ClimaAtual {

    @JsonProperty("temperature_2m")
    private double temperatura;

    @JsonProperty("windspeed_10m")
    private double vento;

    private int weathercode;

    public double getTemperatura() {
        return temperatura;
    }

    public double getVento() {
        return vento;
    }

    public int getWeathercode() {
        return weathercode;
    }
}