package com.api.notas.controller;

import com.api.notas.dto.NotaResponseDTO;
import com.api.notas.service.NotaService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * Controlador REST para el cálculo de nota definitiva.
 *
 * Endpoint:
 *   GET /api/notas?nota1={n1}&nota2={n2}&nota3={n3}
 *
 * El controlador solo orquesta: delega toda la lógica al NotaService.
 */
@RestController
@RequestMapping("/api")
public class NotaController {

    private final NotaService notaService;

    public NotaController(NotaService notaService) {
        this.notaService = notaService;
    }

    /**
     * Calcula la nota definitiva de un estudiante.
     *
     * @param nota1 Primera nota  (requerida, rango 0-5)
     * @param nota2 Segunda nota  (requerida, rango 0-5)
     * @param nota3 Tercera nota  (requerida, rango 0-5)
     * @return JSON con estado "correcto" y el promedio, o estado "error" con descripción
     */
    @GetMapping("/notas")
    public ResponseEntity<NotaResponseDTO> calcularNota(
            @RequestParam Double nota1,
            @RequestParam Double nota2,
            @RequestParam Double nota3) {

        double definitiva = notaService.calcularDefinitiva(nota1, nota2, nota3);
        return ResponseEntity.ok(NotaResponseDTO.correcto(definitiva));
    }
}
