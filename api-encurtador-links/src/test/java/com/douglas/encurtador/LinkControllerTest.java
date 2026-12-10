package com.douglas.encurtador;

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

// Teste simples do encurtador de links (projeto de estudo).
// Roda com: mvn test
// Observação: este teste precisa do MySQL rodando, como a aplicação.
@SpringBootTest
@AutoConfigureMockMvc
class LinkControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void listarLinksDeveResponderOk() throws Exception {
        mockMvc.perform(get("/links"))
                .andExpect(status().isOk());
    }

    @Test
    void criarLinkComUrlInvalidaDeveDevolverErro400() throws Exception {
        mockMvc.perform(post("/links")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"urlOriginal\": \"www.sem-http.com\"}"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void criarLinkComUrlValidaDeveSalvarComCodigo() throws Exception {
        mockMvc.perform(post("/links")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"urlOriginal\": \"https://www.exemplo.com/pagina-bem-longa\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.urlOriginal").value("https://www.exemplo.com/pagina-bem-longa"))
                .andExpect(jsonPath("$.codigo").exists());
    }
}
