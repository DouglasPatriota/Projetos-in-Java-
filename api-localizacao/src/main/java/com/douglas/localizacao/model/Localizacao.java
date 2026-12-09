package com.douglas.localizacao.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

// Um registro de localização. Esta classe vira a tabela "localizacoes" no MySQL.
// Atenção: são só valores de teste. A API não coleta GPS de ninguém.
@Entity
@Table(name = "localizacoes")
public class Localizacao {

    // Id gerado pelo banco (AUTO_INCREMENT). Não precisa enviar na criação.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Latitude válida vai de -90 a 90. Fora disso, a API devolve erro 400.
    @NotNull(message = "A latitude é obrigatória.")
    @DecimalMin(value = "-90.0", message = "A latitude deve ser maior ou igual a -90.")
    @DecimalMax(value = "90.0", message = "A latitude deve ser menor ou igual a 90.")
    private Double latitude;

    // Longitude válida vai de -180 a 180. Fora disso, a API devolve erro 400.
    @NotNull(message = "A longitude é obrigatória.")
    @DecimalMin(value = "-180.0", message = "A longitude deve ser maior ou igual a -180.")
    @DecimalMax(value = "180.0", message = "A longitude deve ser menor ou igual a 180.")
    private Double longitude;

    // Data/hora do registro, preenchida automaticamente.
    private LocalDateTime registradoEm = LocalDateTime.now();

    // Construtor vazio: o JPA precisa dele.
    public Localizacao() {
    }

    public Localizacao(Double latitude, Double longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public Long getId() {
        return id;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public LocalDateTime getRegistradoEm() {
        return registradoEm;
    }
}
