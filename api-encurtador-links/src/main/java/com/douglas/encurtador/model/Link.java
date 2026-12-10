package com.douglas.encurtador.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

// um link encurtado - vira a tabela "links" no MySQL
@Entity
@Table(name = "links")
public class Link {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // a URL original tem que começar com http:// ou https://
    @NotBlank(message = "A URL original é obrigatória.")
    @Pattern(regexp = "^(http|https)://.+",
            message = "A URL deve começar com http:// ou https://.")
    @Size(max = 1000, message = "A URL deve ter no máximo 1000 caracteres.")
    private String urlOriginal;

    // o código curto, tipo "aB3x9Q" - é gerado pela API, não precisa mandar
    @Column(unique = true, length = 10)
    private String codigo;

    private LocalDateTime criadoEm = LocalDateTime.now();

    public Link() {
    }

    public Link(String urlOriginal) {
        this.urlOriginal = urlOriginal;
    }

    public Long getId() {
        return id;
    }

    public String getUrlOriginal() {
        return urlOriginal;
    }

    public void setUrlOriginal(String urlOriginal) {
        this.urlOriginal = urlOriginal;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }
}
