package com.douglas.presentes.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

// um presente da lista - vira a tabela "presentes" no MySQL
@Entity
@Table(name = "presentes")
public class Presente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // o item é obrigatório, ex.: "Jogo de panelas"
    @NotBlank(message = "O item é obrigatório.")
    @Size(max = 200, message = "O item deve ter no máximo 200 caracteres.")
    private String item;

    @Size(max = 500, message = "A descrição deve ter no máximo 500 caracteres.")
    private String descricao;

    // quem vai dar o presente - fica vazio até alguém reservar
    @Size(max = 200, message = "O nome de quem vai dar deve ter no máximo 200 caracteres.")
    private String reservadoPor;

    // começa false (disponível) e vira true quando alguém reserva
    private boolean reservado = false;

    private LocalDateTime criadoEm = LocalDateTime.now();

    public Presente() {
    }

    public Presente(String item, String descricao) {
        this.item = item;
        this.descricao = descricao;
    }

    public Long getId() {
        return id;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getReservadoPor() {
        return reservadoPor;
    }

    public void setReservadoPor(String reservadoPor) {
        this.reservadoPor = reservadoPor;
    }

    public boolean isReservado() {
        return reservado;
    }

    public void setReservado(boolean reservado) {
        this.reservado = reservado;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }
}
