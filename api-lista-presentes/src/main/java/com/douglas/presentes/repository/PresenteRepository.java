package com.douglas.presentes.repository;

import com.douglas.presentes.model.Presente;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

// Repositório: é ele que conversa com o banco de dados.
// O Spring Data JPA já cria os métodos prontos: findAll, findById, save e
// deleteById. Não precisei escrever SQL aqui.
public interface PresenteRepository extends JpaRepository<Presente, Long> {

    // lista só os presentes que ainda não foram reservados
    List<Presente> findByReservadoFalse();
}
