# API de Clima (Spring Boot)

Esse projeto foi desenvolvido como parte de uma atividade da faculdade com o objetivo de praticar o consumo de APIs em Java.

A aplicação utiliza a API Open-Meteo para obter informações de clima com base em latitude e longitude.

## O que a aplicação faz

- Recebe latitude e longitude através de um formulário
- Consome a API Open-Meteo
- Exibe:
  - Temperatura atual
  - Velocidade do vento
  - Condição do tempo (traduzida a partir do weathercode)

## Tecnologias utilizadas

- Java
- Spring Boot
- Thymeleaf
- Maven

## Como executar

1. Abrir o projeto em uma IDE (como IntelliJ)
2. Rodar a classe `ClimaApplication`
3. Acessar no navegador: http://localhost:8080/clima

## Observações

O projeto foi feito com foco em entender como mapear dados de um JSON mais simples e trabalhar com objetos aninhados no Java.
