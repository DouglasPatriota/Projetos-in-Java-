package com.douglas.encurtador.repository;

import com.douglas.encurtador.model.Link;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

// Repositório: é ele que conversa com o banco de dados.
// O Spring Data JPA já cria os métodos prontos: findAll, findById, save e
// deleteById. Não precisei escrever SQL aqui.
public interface LinkRepository extends JpaRepository<Link, Long> {

    // busca um link pelo código curto
    Optional<Link> findByCodigo(String codigo);
}
