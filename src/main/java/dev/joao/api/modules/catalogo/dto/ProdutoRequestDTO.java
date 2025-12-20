package dev.joao.api.modules.catalogo.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class ProdutoRequestDTO {

    @NotBlank(message = "Nome do produto é obrigatório")
    private String nome;

    private String descricao;

    @NotNull(message = "Preço é obrigatório")
    @Positive(message = "O preço deve ser um valor positivo")
    private BigDecimal preco;

    @NotNull(message = "Estoque atual é obrigatório")
    @Min(value = 0, message = "O estoque não pode ser negativo")
    private Integer estoqueAtual;

    @NotNull(message = "O ID da categoria é obrigatório")
    private Long categoriaId;
}