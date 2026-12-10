package com.douglas.precos.controller;

import com.douglas.precos.model.Preco;
import com.douglas.precos.model.Produto;
import com.douglas.precos.repository.PrecoRepository;
import com.douglas.precos.repository.ProdutoRepository;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// endpoints do monitor de preços
@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoRepository produtoRepository;
    private final PrecoRepository precoRepository;

    public ProdutoController(ProdutoRepository produtoRepository,
                             PrecoRepository precoRepository) {
        this.produtoRepository = produtoRepository;
        this.precoRepository = precoRepository;
    }

    // cadastra um produto novo para monitorar
    @PostMapping
    public Produto criar(@Valid @RequestBody Produto produto) {
        Produto salvo = produtoRepository.save(produto);
        // o primeiro preço já entra no histórico
        precoRepository.save(new Preco(salvo, salvo.getPrecoAtual()));
        return salvo;
    }

    // lista todos os produtos
    @GetMapping
    public List<Produto> listar() {
        return produtoRepository.findAll();
    }

    // registra um preço novo para um produto
    @PostMapping("/{id}/precos")
    public ResponseEntity<Preco> registrarPreco(@PathVariable Long id,
                                                @Valid @RequestBody Preco preco) {
        return produtoRepository.findById(id)
                .map(produto -> {
                    preco.setProduto(produto);
                    Preco salvo = precoRepository.save(preco);
                    // o preço atual do produto passa a ser o preço novo
                    produto.setPrecoAtual(preco.getValor());
                    produtoRepository.save(produto);
                    return ResponseEntity.ok(salvo);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // mostra o histórico de preços de um produto
    @GetMapping("/{id}/historico")
    public ResponseEntity<List<Preco>> historico(@PathVariable Long id) {
        if (!produtoRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(precoRepository.findByProdutoIdOrderByRegistradoEmDesc(id));
    }
}
