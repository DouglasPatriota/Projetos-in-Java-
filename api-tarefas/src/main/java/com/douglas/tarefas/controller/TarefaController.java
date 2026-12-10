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

// endpoints da API de tarefas
@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    private final TarefaRepository repository;

    public TarefaController(TarefaRepository repository) {
        this.repository = repository;
    }

    // lista todas as tarefas
    @GetMapping
    public List<Tarefa> listar() {
        return repository.findAll();
    }

    // busca uma tarefa pelo id
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> buscar(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // cria uma tarefa nova
    @PostMapping
    public Tarefa criar(@Valid @RequestBody Tarefa tarefa) {
        return repository.save(tarefa);
    }

    // atualiza uma tarefa
    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizar(@PathVariable Long id,
                                           @Valid @RequestBody Tarefa dados) {
        return repository.findById(id)
                .map(tarefa -> {
                    tarefa.setTitulo(dados.getTitulo());
                    tarefa.setDescricao(dados.getDescricao());
                    tarefa.setConcluida(dados.isConcluida());
                    tarefa.setConfirmado(dados.isConfirmado());
                    return ResponseEntity.ok(repository.save(tarefa));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // confirma um agendamento (marcado como confirmado = true)
    @PutMapping("/{id}/confirmar")
    public ResponseEntity<Tarefa> confirmar(@PathVariable Long id) {
        return repository.findById(id)
                .map(tarefa -> {
                    tarefa.setConfirmado(true);
                    return ResponseEntity.ok(repository.save(tarefa));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // apaga uma tarefa
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> apagar(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
