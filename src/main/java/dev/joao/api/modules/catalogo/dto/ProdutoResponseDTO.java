package dev.joao.api.modules.catalogo.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class ProdutoResponseDTO {
    private Long id;
    private String nome;
    private String descricao;
    private BigDecimal preco;
    private Integer estoqueAtual;
    private String nomeCategoria; // Devolvemos o nome da categoria para o front-end
}