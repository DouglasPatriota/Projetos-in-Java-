package com.douglas.precos;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

// Teste simples do monitor de preços (projeto de estudo).
// Roda com: mvn test
// Observação: este teste precisa do MySQL rodando, como a aplicação.
@SpringBootTest
@AutoConfigureMockMvc
class ProdutoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void listarProdutosDeveResponderOk() throws Exception {
        mockMvc.perform(get("/produtos"))
                .andExpect(status().isOk());
    }

    @Test
    void criarProdutoSemNomeDeveDevolverErro400() throws Exception {
        mockMvc.perform(post("/produtos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nome\": \"\", \"precoAtual\": 199.90}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void criarProdutoComNomeEPrecoDeveSalvar() throws Exception {
        mockMvc.perform(post("/produtos")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nome\": \"Fone de ouvido\", \"precoAtual\": 199.90}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Fone de ouvido"))
                .andExpect(jsonPath("$.precoAtual").value(199.90));
    }

    @Test
    void historicoDeProdutoQueNaoExisteDeveDevolver404() throws Exception {
        mockMvc.perform(get("/produtos/999999/historico"))
                .andExpect(status().isNotFound());
    }
}
