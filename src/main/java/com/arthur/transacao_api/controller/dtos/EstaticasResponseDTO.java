package com.arthur.transacao_api.controller.dtos;


public record EstaticasResponseDTO(Long count,
                                   Double sum,
                                   Double avg,
                                   Double min,
                                   Double max) {
}
