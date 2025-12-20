package dev.joao.api.modules.vendas.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class PedidoResponseDTO {
    private Long id;
    private String nomeUsuario;
    private LocalDateTime dataCriacao;
    private LocalDateTime dataPagamento;
    private BigDecimal total;
    private String status;
    private List<ItemResponseDTO> itens;
}