package dev.joao.api.modules.catalogo.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class ProdutoRequestDTO {
    private String nome;
    private String descricao;
    private BigDecimal preco;
    private Integer estoqueAtual;
    private Long categoriaId; // O ID da categoria que você criou antes
}