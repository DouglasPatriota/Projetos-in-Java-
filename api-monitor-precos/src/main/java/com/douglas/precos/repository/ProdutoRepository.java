package com.douglas.precos.repository;

import com.douglas.precos.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

// Repositório: é ele que conversa com o banco de dados.
// O Spring Data JPA já cria os métodos prontos: findAll, findById, save e
// deleteById. Não precisei escrever SQL aqui.
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
