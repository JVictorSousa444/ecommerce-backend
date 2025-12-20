package dev.joao.api.modules.vendas.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
@Builder
public class RelatorioVendasDTO {
    private BigDecimal faturamentoConfirmado;
    private BigDecimal faturamentoPendente;
    private Long totalPedidos;
    private Long qtdPendente;
    private Long qtdPago;
    private Long qtdCancelado;
    private Long qtdConcluido;
}