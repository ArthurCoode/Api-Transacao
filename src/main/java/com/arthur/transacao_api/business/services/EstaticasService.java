package com.arthur.transacao_api.business.services;

import com.arthur.transacao_api.controller.dtos.EstaticasResponseDTO;
import com.arthur.transacao_api.controller.dtos.TransacaoRequestDTO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.DoubleSummaryStatistics;

@Service
@RequiredArgsConstructor
@Slf4j
public class EstaticasService {

    private final TransacaoService transacaoService;

    public EstaticasResponseDTO calcularEstaticasTransacoes(Integer intervaloBusca) {

        log.info("Iniciada busca de estatística de transações! Intervalo: {}", intervaloBusca);

        List<TransacaoRequestDTO> transacoes = transacaoService.buscarTransacoes(intervaloBusca);

        if(transacoes.isEmpty()) {
            return new EstaticasResponseDTO(0L, 0.0, 0.0, 0.0, 0.0);
        }

        DoubleSummaryStatistics estatisticasTransacoes = transacoes.stream()
                .mapToDouble(TransacaoRequestDTO::valor)
                .summaryStatistics();

        log.info("Estatística retornada com sucesso!");

        return new EstaticasResponseDTO(
                estatisticasTransacoes.getCount(),
                estatisticasTransacoes.getSum(),
                estatisticasTransacoes.getAverage(),
                estatisticasTransacoes.getMin(),
                estatisticasTransacoes.getMax()
        );
    }
}
