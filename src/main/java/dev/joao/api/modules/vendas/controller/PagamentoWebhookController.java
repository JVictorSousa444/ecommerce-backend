package dev.joao.api.modules.vendas.controller;

import dev.joao.api.modules.vendas.dto.PagamentoWebhookDTO;
import dev.joao.api.modules.vendas.service.PedidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/webhooks/pagamentos")
public class PagamentoWebhookController {

    private final PedidoService pedidoService;

    public PagamentoWebhookController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping("/confirmar")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> receberNotificacao(@RequestBody PagamentoWebhookDTO dto) {
        if ("APPROVED".equalsIgnoreCase(dto.getStatus())) {
            pedidoService.confirmarPagamento(dto.getPedidoId());
        }
        // Webhooks sempre devem retornar 200 OK para o provedor não tentar reenviar
        return ResponseEntity.ok().build();
    }
}