package com.douglas.presentes;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

// Teste simples da API de lista de presentes (projeto de estudo).
// Roda com: mvn test
// Observação: este teste precisa do MySQL rodando, como a aplicação.
@SpringBootTest
@AutoConfigureMockMvc
class PresenteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void listarPresentesDeveResponderOk() throws Exception {
        mockMvc.perform(get("/presentes"))
                .andExpect(status().isOk());
    }

    @Test
    void criarPresenteSemItemDeveDevolverErro400() throws Exception {
        mockMvc.perform(post("/presentes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"item\": \"\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void criarPresenteComItemDeveSalvar() throws Exception {
        mockMvc.perform(post("/presentes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"item\": \"Jogo de panelas\", \"descricao\": \"Panelas antiaderentes\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.item").value("Jogo de panelas"))
                .andExpect(jsonPath("$.reservado").value(false));
    }

    @Test
    void listarDisponiveisDeveResponderOk() throws Exception {
        mockMvc.perform(get("/presentes/disponiveis"))
                .andExpect(status().isOk());
    }
}
