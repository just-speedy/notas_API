package com.api.notas.exception;

/**
 * Excepción de negocio lanzada cuando una nota no cumple las validaciones.
 */
public class NotaInvalidaException extends RuntimeException {

    public NotaInvalidaException(String mensaje) {
        super(mensaje);
    }
}
