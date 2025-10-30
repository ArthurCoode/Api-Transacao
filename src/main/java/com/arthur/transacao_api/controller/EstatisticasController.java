package com.arthur.transacao_api.controller;

import com.arthur.transacao_api.business.services.EstaticasService;
import com.arthur.transacao_api.controller.dtos.EstaticasResponseDTO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/estatistica")
@RequiredArgsConstructor
@Slf4j
public class EstatisticasController {

    private final EstaticasService estaticasService;

    @GetMapping
    public ResponseEntity<EstaticasResponseDTO> buscarEstatisticas(
            @RequestParam(value = "intervaloBusca", required = false, defaultValue = "60") Integer intervaloBusca
    ) {
        return ResponseEntity.ok(
                estaticasService.calcularEstaticasTransacoes(intervaloBusca)
        );
    }
}
