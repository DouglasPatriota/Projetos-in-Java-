package com.douglas.tarefas.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

// Uma tarefa da lista (to-do). Esta classe vira a tabela "tarefas" no MySQL.
@Entity
@Table(name = "tarefas")
public class Tarefa {

    // Id gerado pelo banco (AUTO_INCREMENT). Não precisa enviar na criação.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Título obrigatório: se vier vazio, a API devolve erro 400.
    // O limite de 200 caracteres é uma validação simples de entrada.
    @NotBlank(message = "O título é obrigatório.")
    @Size(max = 200, message = "O título deve ter no máximo 200 caracteres.")
    private String titulo;

    // Descrição opcional, com limite de 500 caracteres.
    @Size(max = 500, message = "A descrição deve ter no máximo 500 caracteres.")
    private String descricao;

    // Começa como false (não concluída) e muda para true quando concluir.
    private boolean concluida = false;

    // Data/hora de criação, preenchida automaticamente.
    private LocalDateTime criadoEm = LocalDateTime.now();

    // Construtor vazio: o JPA precisa dele.
    public Tarefa() {
    }

    public Tarefa(String titulo, String descricao) {
        this.titulo = titulo;
        this.descricao = descricao;
    }

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public boolean isConcluida() {
        return concluida;
    }

    public void setConcluida(boolean concluida) {
        this.concluida = concluida;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }
}
