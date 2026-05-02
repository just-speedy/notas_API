package com.api.notas.controller;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class NotaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    @DisplayName("GET /api/notas con notas válidas retorna 200 y definitiva correcta")
    void getNotas_parametrosValidos_retorna200() throws Exception {
        mockMvc.perform(get("/api/notas")
                .param("nota1", "3.0")
                .param("nota2", "4.0")
                .param("nota3", "2.5"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.estado").value("correcto"))
            .andExpect(jsonPath("$.definitiva").value(3.17));
    }

    @Test
    @DisplayName("GET /api/notas sin nota1 retorna 400 con mensaje de error")
    void getNotas_faltaNota1_retorna400() throws Exception {
        mockMvc.perform(get("/api/notas")
                .param("nota2", "3.0")
                .param("nota3", "4.0"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.estado").value("error"))
            .andExpect(jsonPath("$.mensaje").exists());
    }

    @Test
    @DisplayName("GET /api/notas con valor de texto retorna 400")
    void getNotas_valorTexto_retorna400() throws Exception {
        mockMvc.perform(get("/api/notas")
                .param("nota1", "abc")
                .param("nota2", "3.0")
                .param("nota3", "4.0"))
            .andExpect(status().isBadRequest())
            .andExpect(jsonPath("$.estado").value("error"));
    }

    @Test
    @DisplayName("GET /api/notas con nota fuera de rango retorna 422")
    void getNotas_notaFueraDeRango_retorna422() throws Exception {
        mockMvc.perform(get("/api/notas")
                .param("nota1", "6.0")
                .param("nota2", "3.0")
                .param("nota3", "4.0"))
            .andExpect(status().isUnprocessableEntity())
            .andExpect(jsonPath("$.estado").value("error"))
            .andExpect(jsonPath("$.mensaje").exists());
    }

    @Test
    @DisplayName("GET /api/notas con notas en límites exactos retorna 200")
    void getNotas_limites_retorna200() throws Exception {
        mockMvc.perform(get("/api/notas")
                .param("nota1", "0.0")
                .param("nota2", "5.0")
                .param("nota3", "2.5"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.estado").value("correcto"))
            .andExpect(jsonPath("$.definitiva").value(2.5));
    }
}
