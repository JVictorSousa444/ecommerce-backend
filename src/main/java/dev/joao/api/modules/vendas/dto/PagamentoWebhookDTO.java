package dev.joao.api.modules.vendas.dto;

import lombok.Data;

@Data
public class PagamentoWebhookDTO {
    private Long pedidoId;
    private String status;
}