package dev.joao.api.modules.catalogo.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
@Entity
@Table(name = "tab_produtos")
public class Produto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String descricao;
    private BigDecimal preco;

    @Column(name = "estoque_atual")
    private Integer estoqueAtual;

    @ManyToOne // Muitos produtos para uma categoria
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;
}