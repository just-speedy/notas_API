package com.api.notas.exception;

import com.api.notas.dto.NotaResponseDTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

/**
 * Manejador global de excepciones.
 * Centraliza el manejo de errores para toda la API,
 * devolviendo siempre un JSON con formato consistente.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * Parámetros faltantes en la URL.
     * Ejemplo: falta nota1, nota2 o nota3.
     */
    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<NotaResponseDTO> handleMissingParam(
            MissingServletRequestParameterException ex) {

        String mensaje = String.format(
            "El parámetro '%s' es obligatorio y no fue enviado.", ex.getParameterName()
        );
        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(NotaResponseDTO.error(mensaje));
    }

    /**
     * Tipo de dato incorrecto en los parámetros.
     * Ejemplo: nota1=abc (string en lugar de número).
     */
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<NotaResponseDTO> handleTypeMismatch(
            MethodArgumentTypeMismatchException ex) {

        String mensaje = String.format(
            "El parámetro '%s' debe ser un número decimal válido. Valor recibido: '%s'.",
            ex.getName(), ex.getValue()
        );
        return ResponseEntity
            .status(HttpStatus.BAD_REQUEST)
            .body(NotaResponseDTO.error(mensaje));
    }

    /**
     * Errores de validación de negocio (rango 0-5, etc.).
     */
    @ExceptionHandler(NotaInvalidaException.class)
    public ResponseEntity<NotaResponseDTO> handleNotaInvalida(
            NotaInvalidaException ex) {

        return ResponseEntity
            .status(HttpStatus.UNPROCESSABLE_ENTITY)
            .body(NotaResponseDTO.error(ex.getMessage()));
    }

    /**
     * Captura cualquier otra excepción no controlada.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<NotaResponseDTO> handleGeneral(Exception ex) {
        return ResponseEntity
            .status(HttpStatus.INTERNAL_SERVER_ERROR)
            .body(NotaResponseDTO.error("Error interno del servidor. Intenta de nuevo."));
    }
}
