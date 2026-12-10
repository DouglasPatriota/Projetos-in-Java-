package com.douglas.presentes.controller;

import com.douglas.presentes.model.Presente;
import com.douglas.presentes.repository.PresenteRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// endpoints da API de lista de presentes
@RestController
@RequestMapping("/presentes")
public class PresenteController {

    private final PresenteRepository repository;

    public PresenteController(PresenteRepository repository) {
        this.repository = repository;
    }

    // cadastra um presente novo na lista
    @PostMapping
    public Presente criar(@Valid @RequestBody Presente presente) {
        // se já vier com o nome de quem vai dar, já fica como reservado
        if (presente.getReservadoPor() != null && !presente.getReservadoPor().isBlank()) {
            presente.setReservado(true);
        }
        return repository.save(presente);
    }

    // lista todos os presentes
    @GetMapping
    public List<Presente> listar() {
        return repository.findAll();
    }

    // lista só os presentes que ainda não foram reservados
    @GetMapping("/disponiveis")
    public List<Presente> listarDisponiveis() {
        return repository.findByReservadoFalse();
    }

    // reserva um presente: marca como reservado e guarda quem vai dar
    @PutMapping("/{id}/reservar")
    public ResponseEntity<Presente> reservar(@PathVariable Long id,
                                             @RequestBody Presente dados) {
        return repository.findById(id)
                .map(presente -> {
                    presente.setReservado(true);
                    presente.setReservadoPor(dados.getReservadoPor());
                    return ResponseEntity.ok(repository.save(presente));
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
