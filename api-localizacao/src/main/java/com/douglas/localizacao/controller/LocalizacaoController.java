package com.douglas.localizacao.controller;

import com.douglas.localizacao.model.Localizacao;
import com.douglas.localizacao.repository.LocalizacaoRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// endpoints da API de localizacao
@RestController
@RequestMapping("/localizacoes")
public class LocalizacaoController {

    private final LocalizacaoRepository repository;

    public LocalizacaoController(LocalizacaoRepository repository) {
        this.repository = repository;
    }

    // registra uma localizacao nova
    @PostMapping
    public Localizacao registrar(@Valid @RequestBody Localizacao localizacao) {
        return repository.save(localizacao);
    }

    // lista as localizacoes, da mais recente para a mais antiga
    @GetMapping
    public List<Localizacao> listar() {
        return repository.findAll().stream()
                .sorted((a, b) -> b.getRegistradoEm().compareTo(a.getRegistradoEm()))
                .toList();
    }

    // mostra so a ultima localizacao registrada
    @GetMapping("/ultima")
    public ResponseEntity<Localizacao> ultima() {
        return repository.findFirstByOrderByRegistradoEmDesc()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
