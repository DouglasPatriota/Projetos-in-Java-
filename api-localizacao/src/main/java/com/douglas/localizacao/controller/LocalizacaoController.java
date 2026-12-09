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

// Controlador: aqui ficam os endpoints da API (as "rotas").
// Todos começam com /localizacoes.
@RestController
@RequestMapping("/localizacoes")
public class LocalizacaoController {

    private final LocalizacaoRepository repository;

    // Injeção de dependência pelo construtor (boa prática do Spring).
    public LocalizacaoController(LocalizacaoRepository repository) {
        this.repository = repository;
    }

    // POST /localizacoes — registra uma localização nova.
    // @Valid aplica as validações da classe Localizacao (latitude -90 a 90,
    // longitude -180 a 180). Se o valor for inválido, o Spring devolve 400.
    @PostMapping
    public Localizacao registrar(@Valid @RequestBody Localizacao localizacao) {
        return repository.save(localizacao);
    }

    // GET /localizacoes — lista as localizações, da mais recente para a mais antiga.
    @GetMapping
    public List<Localizacao> listar() {
        return repository.findAll().stream()
                .sorted((a, b) -> b.getRegistradoEm().compareTo(a.getRegistradoEm()))
                .toList();
    }

    // GET /localizacoes/ultima — mostra só a última localização registrada.
    // É este endpoint que a ideia de "tempo real" usa: quem consulta vê a
    // posição mais recente, e cada novo POST atualiza o que aparece aqui.
    // Se ainda não houver nenhum registro, devolve 404.
    @GetMapping("/ultima")
    public ResponseEntity<Localizacao> ultima() {
        return repository.findFirstByOrderByRegistradoEmDesc()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
