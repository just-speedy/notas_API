package com.api.notas.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * DTO de respuesta unificada para el endpoint de notas.
 * Usa @JsonInclude para omitir campos nulos en la respuesta JSON.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class NotaResponseDTO {

    private String estado;
    private Double definitiva;
    private String mensaje;

    // ── Constructores de fábrica ──────────────────────────────────────────────

    public static NotaResponseDTO correcto(double definitiva) {
        NotaResponseDTO dto = new NotaResponseDTO();
        dto.estado = "correcto";
        dto.definitiva = definitiva;
        return dto;
    }

    public static NotaResponseDTO error(String mensaje) {
        NotaResponseDTO dto = new NotaResponseDTO();
        dto.estado = "error";
        dto.mensaje = mensaje;
        return dto;
    }

    // ── Getters ───────────────────────────────────────────────────────────────

    public String getEstado() { return estado; }
    public Double getDefinitiva() { return definitiva; }
    public String getMensaje() { return mensaje; }
}
