package com.douglas.encurtador.controller;

import com.douglas.encurtador.model.Link;
import com.douglas.encurtador.repository.LinkRepository;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Random;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

// endpoints do encurtador de links
@RestController
public class LinkController {

    private final LinkRepository repository;

    public LinkController(LinkRepository repository) {
        this.repository = repository;
    }

    // cria um link curto novo
    @PostMapping("/links")
    public Link criar(@Valid @RequestBody Link link) {
        // gera um código curto e garante que ele ainda não existe no banco
        String codigo = gerarCodigo();
        while (repository.findByCodigo(codigo).isPresent()) {
            codigo = gerarCodigo();
        }
        link.setCodigo(codigo);
        return repository.save(link);
    }

    // lista todos os links encurtados
    @GetMapping("/links")
    public List<Link> listar() {
        return repository.findAll();
    }

    // abre o link curto e redireciona para a URL original
    @GetMapping("/{codigo}")
    public ResponseEntity<Void> redirecionar(@PathVariable String codigo) {
        return repository.findByCodigo(codigo)
                .map(link -> ResponseEntity.status(HttpStatus.FOUND)
                        .header(HttpHeaders.LOCATION, link.getUrlOriginal())
                        .build())
                .orElse(ResponseEntity.notFound().build());
    }

    // gera um código curto aleatório de 6 letras e números
    private String gerarCodigo() {
        String letras = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789";
        Random random = new Random();
        StringBuilder codigo = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            codigo.append(letras.charAt(random.nextInt(letras.length())));
        }
        return codigo.toString();
    }
}
