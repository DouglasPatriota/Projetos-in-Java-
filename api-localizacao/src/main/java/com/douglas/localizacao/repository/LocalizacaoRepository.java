package com.douglas.localizacao.repository;

import com.douglas.localizacao.model.Localizacao;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

// Repositório: é ele que conversa com o banco de dados.
// O método buscarUltima usa o nome do método para montar a consulta:
// pega o registro com o maior registradoEm (o mais recente).
public interface LocalizacaoRepository extends JpaRepository<Localizacao, Long> {

    Optional<Localizacao> findFirstByOrderByRegistradoEmDesc();
}
