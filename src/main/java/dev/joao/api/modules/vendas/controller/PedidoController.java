package dev.joao.api.modules.vendas.controller;

import dev.joao.api.modules.vendas.dto.PedidoRequestDTO;
import dev.joao.api.modules.vendas.dto.PedidoResponseDTO;
import dev.joao.api.modules.vendas.dto.RelatorioVendasDTO;
import dev.joao.api.modules.vendas.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/api/vendas")
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping("/vender")
    public ResponseEntity<PedidoResponseDTO> realizarVenda(@Valid @RequestBody PedidoRequestDTO dto, Authentication auth) {
        String username = auth.getName();
        PedidoResponseDTO pedidoResponse = pedidoService.realizarVenda(dto, username);
        return ResponseEntity.status(HttpStatus.CREATED).body(pedidoResponse);
    }

    @GetMapping("/meus-pedidos")
    public ResponseEntity<List<PedidoResponseDTO>> listarMeusPedidos(Authentication auth) {
        List<PedidoResponseDTO> pedidosResponse = pedidoService.listarMeusPedidos(auth.getName());
        return ResponseEntity.ok(pedidosResponse);
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/todos-pedidos")
    public ResponseEntity<List<PedidoResponseDTO>> listarTodosOsPedidos() {
        List<PedidoResponseDTO> pedidosResponse = pedidoService.listarTodos();
        return ResponseEntity.ok(pedidosResponse);
    }

    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<Void> cancelar(@PathVariable Long id) {
        pedidoService.cancelarPedido(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/faturamento-hoje")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<RelatorioVendasDTO> obterFaturamento(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fim
    ) {
        LocalDateTime dataInicioCompleta = inicio.atStartOfDay();
        LocalDateTime dataFimCompleta = fim.atTime(LocalTime.MAX);

        RelatorioVendasDTO relatorioVendas = pedidoService.obterFaturamentoPorPeriodo(dataInicioCompleta, dataFimCompleta);

        return ResponseEntity.ok(relatorioVendas);
    }
}