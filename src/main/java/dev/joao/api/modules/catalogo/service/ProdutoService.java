package dev.joao.api.modules.catalogo.service;

import dev.joao.api.handler.BusinessException;
import dev.joao.api.handler.NoRecordsFoundException;
import dev.joao.api.handler.ResourceNotFoundException;
import dev.joao.api.modules.catalogo.dto.ProdutoRequestDTO;
import dev.joao.api.modules.catalogo.dto.ProdutoResponseDTO;
import dev.joao.api.modules.catalogo.mapper.ProdutoMapper;
import dev.joao.api.modules.catalogo.model.Categoria;
import dev.joao.api.modules.catalogo.model.Produto;
import dev.joao.api.modules.catalogo.repository.CategoriaRepository;
import dev.joao.api.modules.catalogo.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;
    private final CategoriaRepository categoriaRepository;
    private final ProdutoMapper produtoMapper;

    public ProdutoService(ProdutoRepository produtoRepository, CategoriaRepository categoriaRepository, ProdutoMapper produtoMapper) {
        this.produtoRepository = produtoRepository;
        this.categoriaRepository = categoriaRepository;
        this.produtoMapper = produtoMapper;
    }

    public ProdutoResponseDTO criar(ProdutoRequestDTO dto) {

        if (dto.getPreco() == null || dto.getPreco().compareTo(BigDecimal.ZERO) <= 0) {
            throw new BusinessException("O preço do produto deve ser maior que zero.");
        }

        // Busca a categoria no banco (Regra de negócio: produto precisa de categoria)
        Categoria categoria = categoriaRepository.findById(dto.getCategoriaId())
                .orElseThrow(() -> new ResourceNotFoundException("Categoria", dto.getCategoriaId()));

        Produto produto = new Produto();
        produto.setNome(dto.getNome());
        produto.setDescricao(dto.getDescricao());
        produto.setPreco(dto.getPreco());
        produto.setEstoqueAtual(dto.getEstoqueAtual());
        produto.setCategoria(categoria); // Associa a entidade completa

        Produto salvo = produtoRepository.save(produto);

        // Converte para Response
        ProdutoResponseDTO response = new ProdutoResponseDTO();
        response.setId(salvo.getId());
        response.setNome(salvo.getNome());
        response.setDescricao(salvo.getDescricao());
        response.setPreco(salvo.getPreco());
        response.setEstoqueAtual(salvo.getEstoqueAtual());
        response.setNomeCategoria(salvo.getCategoria().getNome());

        return response;
    }

    public List<ProdutoResponseDTO> listarTodosProdutos() {
        List<Produto> produtos = produtoRepository.findAll();

        if (produtos.isEmpty()) {
            throw new NoRecordsFoundException("Produtos");
        }

        return produtos.stream()
                .map(produtoMapper::toResponse)
                .collect(Collectors.toList());
    }
}