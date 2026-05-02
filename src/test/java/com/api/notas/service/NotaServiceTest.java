package com.api.notas.service;

import com.api.notas.exception.NotaInvalidaException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class NotaServiceTest {

    private NotaService notaService;

    @BeforeEach
    void setUp() {
        notaService = new NotaService();
    }

    // ── Casos exitosos ────────────────────────────────────────────────────────

    @Test
    @DisplayName("Promedio correcto con tres notas válidas")
    void calcularDefinitiva_notasValidas_retornaPromedio() {
        double resultado = notaService.calcularDefinitiva(3.0, 4.0, 2.5);
        assertThat(resultado).isEqualTo(3.17);
    }

    @Test
    @DisplayName("Promedio con notas en los límites del rango")
    void calcularDefinitiva_limites_retornaPromedio() {
        double resultado = notaService.calcularDefinitiva(0.0, 5.0, 2.5);
        assertThat(resultado).isEqualTo(2.5);
    }

    @Test
    @DisplayName("Promedio cuando todas las notas son iguales")
    void calcularDefinitiva_notasIguales_retornaMismaNote() {
        double resultado = notaService.calcularDefinitiva(4.0, 4.0, 4.0);
        assertThat(resultado).isEqualTo(4.0);
    }

    @Test
    @DisplayName("Redondeo a dos decimales")
    void calcularDefinitiva_redondeo_dosCifras() {
        double resultado = notaService.calcularDefinitiva(1.1, 2.2, 3.3);
        assertThat(resultado).isEqualTo(2.2);
    }

    // ── Casos de error: rango ─────────────────────────────────────────────────

    @Test
    @DisplayName("Error cuando nota1 es mayor a 5")
    void calcularDefinitiva_nota1Mayor5_lanzaExcepcion() {
        assertThatThrownBy(() -> notaService.calcularDefinitiva(5.1, 3.0, 2.0))
            .isInstanceOf(NotaInvalidaException.class)
            .hasMessageContaining("nota1");
    }

    @Test
    @DisplayName("Error cuando nota2 es menor a 0")
    void calcularDefinitiva_nota2Negativa_lanzaExcepcion() {
        assertThatThrownBy(() -> notaService.calcularDefinitiva(3.0, -0.1, 2.0))
            .isInstanceOf(NotaInvalidaException.class)
            .hasMessageContaining("nota2");
    }

    @Test
    @DisplayName("Error cuando nota3 es exactamente 5.01")
    void calcularDefinitiva_nota3FueraBorde_lanzaExcepcion() {
        assertThatThrownBy(() -> notaService.calcularDefinitiva(3.0, 3.0, 5.01))
            .isInstanceOf(NotaInvalidaException.class)
            .hasMessageContaining("nota3");
    }
}
