package com.seuprojeto.clima.model;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ClimaDados {

    @JsonProperty("current")
    private ClimaAtual climaAtual;

    public ClimaAtual getClimaAtual() {
        return climaAtual;
    }
}