package dev.joao.api.modules.vendas.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class ItemResponseDTO {
    private String nomeProduto;
    private Integer quantidade;
    private BigDecimal precoUnitario;
    private BigDecimal subtotal;
}