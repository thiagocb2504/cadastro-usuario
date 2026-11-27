package com.projeto.cadastrousuario.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/** Percorre a API inteira como um cliente faria: criar, buscar, atualizar e excluir. */
@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class UsuarioControllerTest {

    @Autowired
    private MockMvc mvc;

    private static final String ANA = "{\"email\":\"ana@teste.com\",\"nome\":\"Ana\"}";

    @Test
    void cicloCompletoDoUsuario() throws Exception {
        mvc.perform(post("/usuario").contentType(MediaType.APPLICATION_JSON).content(ANA))
                .andExpect(status().isOk());

        mvc.perform(get("/usuario").param("email", "ana@teste.com"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Ana"));

        String id = String.valueOf(com.jayway.jsonpath.JsonPath.<Integer>read(
                mvc.perform(get("/usuario").param("email", "ana@teste.com")).andReturn().getResponse().getContentAsString(),
                "$.id"));

        mvc.perform(put("/usuario").param("id", id).contentType(MediaType.APPLICATION_JSON).content("{\"nome\":\"Ana Souza\"}"))
                .andExpect(status().isOk());

        mvc.perform(get("/usuario").param("email", "ana@teste.com"))
                .andExpect(jsonPath("$.nome").value("Ana Souza"))
                .andExpect(jsonPath("$.email").value("ana@teste.com"));

        mvc.perform(delete("/usuario").param("email", "ana@teste.com"))
                .andExpect(status().isOk());

        mvc.perform(get("/usuario").param("email", "ana@teste.com"))
                .andExpect(status().isNotFound());
    }

    @Test
    void emailInexistenteDevolve404() throws Exception {
        mvc.perform(get("/usuario").param("email", "nao@existe.com"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.erro").value("Email não encontrado"));
    }

    @Test
    void emailRepetidoDevolve409() throws Exception {
        mvc.perform(post("/usuario").contentType(MediaType.APPLICATION_JSON).content(ANA))
                .andExpect(status().isOk());
        mvc.perform(post("/usuario").contentType(MediaType.APPLICATION_JSON).content(ANA))
                .andExpect(status().isConflict());
    }

    @Test
    void atualizarIdInexistenteDevolve404() throws Exception {
        mvc.perform(put("/usuario").param("id", "999").contentType(MediaType.APPLICATION_JSON).content("{\"nome\":\"X\"}"))
                .andExpect(status().isNotFound());
    }

    @Test
    void raizLevaParaODocumentoESwaggerResponde() throws Exception {
        mvc.perform(get("/"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/swagger-ui/index.html"));
        mvc.perform(get("/v3/api-docs"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.info.title").value("Cadastro de Usuário"))
                .andExpect(jsonPath("$.paths['/usuario']").exists());
    }

    @Test
    void consoleDoH2FicaDesligado() throws Exception {
        mvc.perform(get("/h2-console")).andExpect(status().isNotFound());
    }
}
