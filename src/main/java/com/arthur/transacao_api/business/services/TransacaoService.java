package com.arthur.transacao_api.business.services;

import com.arthur.transacao_api.controller.dtos.TransacaoRequestDTO;
import com.arthur.transacao_api.infrastructure.exceptions.UnprocessableEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j

public class TransacaoService {

    private final List<TransacaoRequestDTO> listaTransacoes = new ArrayList<>();

    public void adicionarTransacoes(TransacaoRequestDTO dto) {

        log.info("Iniciando o processamento de gravar transações" + dto);

        if (dto.datahora().isAfter(OffsetDateTime.now())) {
            log.error("Data e Horas maiores que a data atual");
            throw new UnprocessableEntity("Data e Hora maiores que a data e hora Atual!");
        }
        if(dto.valor() < 0) {
            log.error("Valor não pode ser menor que 0");
            throw new UnprocessableEntity("Valor não pode ser menor que 0");
        }

        listaTransacoes.add(dto);
        log.info("Transações adicionadas com Sucesso!");
    }

    public void limparTransacoes(){
        log.info("Inicado Processamento para Deletar Transações!");
        listaTransacoes.clear();
        log.info("Transações Deletadas com Sucesso!");
    }

    public List<TransacaoRequestDTO> buscarTransacoes(Integer intervaloBusca){

        log.info("Iniciadas Busca de Transações por Tempo" + intervaloBusca);
        OffsetDateTime dataHoraIntervalo = OffsetDateTime.now().minusSeconds(intervaloBusca);


        log.info("Retorno de Transações com Sucesso!");
        return listaTransacoes.stream().filter(transacao -> transacao.datahora()
                .isAfter(dataHoraIntervalo)).toList();
    }
}
