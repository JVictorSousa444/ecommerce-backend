package dev.joao.api.modules.vendas.service;

import dev.joao.api.handler.BusinessException;
import dev.joao.api.handler.InsufficientStockException;
import dev.joao.api.handler.NoRecordsFoundException;
import dev.joao.api.handler.ResourceNotFoundException;
import dev.joao.api.modules.catalogo.model.Produto;
import dev.joao.api.modules.catalogo.repository.ProdutoRepository;
import dev.joao.api.modules.vendas.dto.*;
import dev.joao.api.modules.vendas.mapper.PedidoMapper;
import dev.joao.api.modules.vendas.model.*;
import dev.joao.api.modules.vendas.model.enums.StatusPedido;
import dev.joao.api.modules.vendas.repository.PedidoRepository;
import dev.joao.api.security.usuario.model.Usuario;
import dev.joao.api.security.usuario.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class PedidoService {

    private final PedidoRepository pedidoRepository;
    private final ProdutoRepository produtoRepository;
    private final UsuarioRepository usuarioRepository;
    private final PedidoMapper pedidoMapper; // Injeção automática

    public PedidoService(PedidoRepository pedidoRepository,
                         ProdutoRepository produtoRepository,
                         UsuarioRepository usuarioRepository,
                         PedidoMapper pedidoMapper) {
        this.pedidoRepository = pedidoRepository;
        this.produtoRepository = produtoRepository;
        this.usuarioRepository = usuarioRepository;
        this.pedidoMapper = pedidoMapper;
    }

    @Transactional
    public PedidoResponseDTO realizarVenda(PedidoRequestDTO dto, String username) {
        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário", 0L));

        Pedido pedido = new Pedido();
        pedido.setUsuario(usuario);
        pedido.setStatus(StatusPedido.PENDENTE);
        pedido.setDataCriacao(LocalDateTime.now()); // Usando o novo campo

        List<ItemPedido> itensPedido = new ArrayList<>();
        BigDecimal valorTotalPedido = BigDecimal.ZERO;

        for (ItemPedidoRequestDTO itemDto : dto.getItens()) {
            Produto produto = produtoRepository.findById(itemDto.getProdutoId())
                    .orElseThrow(() -> new ResourceNotFoundException("Produto", itemDto.getProdutoId()));

            if (produto.getEstoqueAtual() < itemDto.getQuantidade()) {
                throw new InsufficientStockException(produto.getNome(), itemDto.getQuantidade(), produto.getEstoqueAtual());
            }

            produto.setEstoqueAtual(produto.getEstoqueAtual() - itemDto.getQuantidade());

            ItemPedido item = new ItemPedido();
            item.setPedido(pedido);
            item.setProduto(produto);
            item.setQuantidade(itemDto.getQuantidade());
            item.setPrecoUnitario(produto.getPreco());
            BigDecimal subtotal = produto.getPreco().multiply(BigDecimal.valueOf(itemDto.getQuantidade()));
            item.setSubtotal(subtotal);

            itensPedido.add(item);
            valorTotalPedido = valorTotalPedido.add(subtotal);
        }

        pedido.setItens(itensPedido);
        pedido.setTotal(valorTotalPedido);

        Pedido salvo = pedidoRepository.save(pedido);
        return pedidoMapper.toResponse(salvo);
    }

    public List<PedidoResponseDTO> listarTodos() {
        List<Pedido> pedidos = pedidoRepository.findAll();

        if (pedidos.isEmpty()) {
            throw new NoRecordsFoundException("pedidos");
        }

        return pedidos.stream()
                .map(pedidoMapper::toResponse)
                .collect(Collectors.toList());
    }


    public List<PedidoResponseDTO> listarMeusPedidos(String username) {
        Usuario usuario = usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário", 0L));

        List<Pedido> pedidos = pedidoRepository.findByUsuarioId(usuario.getId());
        if (pedidos.isEmpty()) {
            throw new NoRecordsFoundException("pedidos para este usuário");
        }

        return pedidos.stream()
                .map(pedidoMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public void cancelarPedido(Long id){
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido", id));

        if(pedido.getStatus() != StatusPedido.PENDENTE){
            throw new BusinessException("Apenas pedidos PENDENTES podem ser cancelados.");
        }

        for (ItemPedido item : pedido.getItens()) {
            Produto produto = item.getProduto();
            produto.setEstoqueAtual(produto.getEstoqueAtual() + item.getQuantidade());
            produtoRepository.save(produto);
        }

        pedido.setStatus(StatusPedido.CANCELADO);
        pedidoRepository.save(pedido);
    }

    public RelatorioVendasDTO obterFaturamentoPorPeriodo(LocalDateTime inicio, LocalDateTime fim) {
        List<Object[]> resultados = pedidoRepository.buscarResumoVendasAgrupado(inicio, fim);

        BigDecimal confirmado = BigDecimal.ZERO;
        BigDecimal pendente = BigDecimal.ZERO;
        long qtdPendente = 0, qtdPago = 0, qtdCancelado = 0, qtdConcluido = 0;

        for (Object[] linha : resultados) {
            StatusPedido status = (StatusPedido) linha[0];
            BigDecimal soma = (linha[1] != null) ? (BigDecimal) linha[1] : BigDecimal.ZERO;
            Long conta = (linha[2] != null) ? (Long) linha[2] : 0L;

            switch (status) {
                case PENDENTE -> {
                    pendente = pendente.add(soma);
                    qtdPendente = conta;
                }
                case PAGO -> {
                    confirmado = confirmado.add(soma);
                    qtdPago = conta;
                }
                case CONCLUIDO -> {
                    confirmado = confirmado.add(soma);
                    qtdConcluido = conta;
                }
                case CANCELADO -> {
                    qtdCancelado = conta;
                }
            }
        }

        return RelatorioVendasDTO.builder()
                .faturamentoConfirmado(confirmado)
                .faturamentoPendente(pendente)
                .totalPedidos(qtdPendente + qtdPago + qtdConcluido + qtdCancelado)
                .qtdPendente(qtdPendente)
                .qtdPago(qtdPago)
                .qtdCancelado(qtdCancelado)
                .qtdConcluido(qtdConcluido)
                .build();
    }

    @Transactional
    public void confirmarPagamento(Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Pedido", id));

        if (pedido.getStatus() != StatusPedido.PENDENTE) {
            throw new BusinessException("Apenas pedidos PENDENTES podem ser confirmados.");
        }

        pedido.setDataPagamento(LocalDateTime.now());
        pedido.setStatus(StatusPedido.PAGO);
    }
}