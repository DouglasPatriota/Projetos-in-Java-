package com.douglas.precos.repository;

import com.douglas.precos.model.Preco;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

// Repositório: é ele que conversa com o banco de dados (tabela "precos").
public interface PrecoRepository extends JpaRepository<Preco, Long> {

    // busca o histórico de um produto, do mais recente para o mais antigo
    List<Preco> findByProdutoIdOrderByRegistradoEmDesc(Long produtoId);
}
