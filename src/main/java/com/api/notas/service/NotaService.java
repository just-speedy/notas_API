package com.api.notas.service;

import com.api.notas.exception.NotaInvalidaException;
import org.springframework.stereotype.Service;

/**
 * Servicio de negocio para el cálculo y validación de notas.
 *
 * Responsabilidades:
 *   - Validar que cada nota esté en el rango [0.0 – 5.0]
 *   - Calcular el promedio con dos decimales de precisión
 */
@Service
public class NotaService {

    private static final double NOTA_MINIMA = 0.0;
    private static final double NOTA_MAXIMA = 5.0;

    /**
     * Calcula la nota definitiva como el promedio de las tres notas recibidas.
     *
     * @param nota1 Primera nota del estudiante
     * @param nota2 Segunda nota del estudiante
     * @param nota3 Tercera nota del estudiante
     * @return Promedio redondeado a dos decimales
     * @throws NotaInvalidaException si alguna nota está fuera del rango permitido
     */
    public double calcularDefinitiva(double nota1, double nota2, double nota3) {
        validarNota("nota1", nota1);
        validarNota("nota2", nota2);
        validarNota("nota3", nota3);

        double promedio = (nota1 + nota2 + nota3) / 3.0;
        return redondearDosDecimales(promedio);
    }

    // ── Métodos privados ──────────────────────────────────────────────────────

    private void validarNota(String nombreParametro, double valor) {
        if (Double.isNaN(valor) || Double.isInfinite(valor)) {
            throw new NotaInvalidaException(
                String.format("El parámetro '%s' contiene un valor numérico no válido.", nombreParametro)
            );
        }
        if (valor < NOTA_MINIMA || valor > NOTA_MAXIMA) {
            throw new NotaInvalidaException(
                String.format(
                    "El parámetro '%s' debe estar entre %.1f y %.1f. Valor recibido: %.2f.",
                    nombreParametro, NOTA_MINIMA, NOTA_MAXIMA, valor
                )
            );
        }
    }

    private double redondearDosDecimales(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}
