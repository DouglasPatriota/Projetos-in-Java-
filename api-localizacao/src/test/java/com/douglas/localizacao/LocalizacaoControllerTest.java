package com.douglas.localizacao;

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

// Teste simples da API de localização (projeto de estudo).
// Roda com: mvn test
// Observação: este teste precisa do MySQL rodando, como a aplicação.
@SpringBootTest
@AutoConfigureMockMvc
class LocalizacaoControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void registrarLocalizacaoValidaDeveSalvar() throws Exception {
        mockMvc.perform(post("/localizacoes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"latitude\": -15.7939, \"longitude\": -47.8828}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.latitude").value(-15.7939));
    }

    @Test
    void registrarLatitudeInvalidaDeveDevolverErro400() throws Exception {
        // Latitude maior que 90 é inválida.
        mockMvc.perform(post("/localizacoes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"latitude\": 200.0, \"longitude\": -47.8828}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void listarLocalizacoesDeveResponderOk() throws Exception {
        mockMvc.perform(get("/localizacoes"))
                .andExpect(status().isOk());
    }
}
