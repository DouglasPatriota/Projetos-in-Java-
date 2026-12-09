package com.douglas.tarefas.controller;

import com.douglas.tarefas.model.Tarefa;
import com.douglas.tarefas.repository.TarefaRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Controlador: aqui ficam os endpoints da API (as "rotas").
// Todos começam com /tarefas.
@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    private final TarefaRepository repository;

    // Injeção de dependência pelo construtor (boa prática do Spring).
    public TarefaController(TarefaRepository repository) {
        this.repository = repository;
    }

    // GET /tarefas — lista todas as tarefas.
    @GetMapping
    public List<Tarefa> listar() {
        return repository.findAll();
    }

    // GET /tarefas/{id} — busca uma tarefa. Se não existir, devolve 404.
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> buscar(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /tarefas — cria uma tarefa.
    // @Valid aplica as validações da classe Tarefa (título obrigatório).
    // Se o título vier vazio, o Spring devolve 400 automaticamente.
    @PostMapping
    public Tarefa criar(@Valid @RequestBody Tarefa tarefa) {
        return repository.save(tarefa);
    }

    // PUT /tarefas/{id} — atualiza título, descrição e conclusão.
    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizar(@PathVariable Long id,
                                           @Valid @RequestBody Tarefa dados) {
        return repository.findById(id)
                .map(tarefa -> {
                    tarefa.setTitulo(dados.getTitulo());
                    tarefa.setDescricao(dados.getDescricao());
                    tarefa.setConcluida(dados.isConcluida());
                    return ResponseEntity.ok(repository.save(tarefa));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE /tarefas/{id} — apaga uma tarefa. Se não existir, devolve 404.
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagar(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
