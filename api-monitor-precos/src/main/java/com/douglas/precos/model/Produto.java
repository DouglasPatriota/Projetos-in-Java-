package com.douglas.precos.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;

// um produto que está sendo monitorado - vira a tabela "produtos" no MySQL
@Entity
@Table(name = "produtos")
public class Produto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // o nome do produto é obrigatório, ex.: "Fone de ouvido"
    @NotBlank(message = "O nome do produto é obrigatório.")
    @Size(max = 200, message = "O nome deve ter no máximo 200 caracteres.")
    private String nome;

    // o preço atual do produto
    @NotNull(message = "O preço atual é obrigatório.")
    @DecimalMin(value = "0.01", message = "O preço deve ser maior que zero.")
    private BigDecimal precoAtual;

    private LocalDateTime criadoEm = LocalDateTime.now();

    public Produto() {
    }

    public Produto(String nome, BigDecimal precoAtual) {
        this.nome = nome;
        this.precoAtual = precoAtual;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public BigDecimal getPrecoAtual() {
        return precoAtual;
    }

    public void setPrecoAtual(BigDecimal precoAtual) {
        this.precoAtual = precoAtual;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }
}
