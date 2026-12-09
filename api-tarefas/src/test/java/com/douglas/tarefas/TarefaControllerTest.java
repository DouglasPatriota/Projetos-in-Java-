package com.douglas.tarefas;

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

// Teste simples da API de tarefas (projeto de estudo).
// Roda com: mvn test
// Observação: este teste precisa do MySQL rodando, como a aplicação.
@SpringBootTest
@AutoConfigureMockMvc
class TarefaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void listarTarefasDeveResponderOk() throws Exception {
        mockMvc.perform(get("/tarefas"))
                .andExpect(status().isOk());
    }

    @Test
    void criarTarefaSemTituloDeveDevolverErro400() throws Exception {
        mockMvc.perform(post("/tarefas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"titulo\": \"\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void criarTarefaComTituloDeveSalvar() throws Exception {
        mockMvc.perform(post("/tarefas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"titulo\": \"Comprar pão\", \"descricao\": \"Passar na padaria\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.titulo").value("Comprar pão"));
    }
}
