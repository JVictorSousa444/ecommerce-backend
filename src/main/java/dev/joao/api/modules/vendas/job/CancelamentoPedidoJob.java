package dev.joao.api.modules.vendas.job;

import dev.joao.api.modules.vendas.model.Pedido;
import dev.joao.api.modules.vendas.model.enums.StatusPedido;
import dev.joao.api.modules.vendas.repository.PedidoRepository;
import dev.joao.api.modules.vendas.service.PedidoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Component
@Slf4j // Para podermos ver o log no console
public class CancelamentoPedidoJob {

    private final PedidoRepository pedidoRepository;
    private final PedidoService pedidoService;

    public CancelamentoPedidoJob(PedidoRepository pedidoRepository, PedidoService pedidoService) {
        this.pedidoRepository = pedidoRepository;
        this.pedidoService = pedidoService;
    }

    // fixedDelay = 60000 (1 minuto entre o fim de uma execução e o início da outra)
    @Scheduled(fixedDelay = 60000)
    public void verificarPedidosExpirados() {
        log.info("Iniciando verificação de pedidos expirados...");

        // Define o limite: 30 minutos atrás
        LocalDateTime limite = LocalDateTime.now().minusMinutes(30);

        // Busca pedidos PENDENTES criados há mais de 30 min
        List<Pedido> expirados = pedidoRepository.findByStatusAndDataCriacaoBefore(
                StatusPedido.PENDENTE,
                limite
        );

        if (!expirados.isEmpty()) {
            log.info("Encontrados {} pedidos expirados. Iniciando cancelamento...", expirados.size());

            for (Pedido pedido : expirados) {
                try {
                    // Reutilizamos a sua lógica que já devolve o estoque!
                    pedidoService.cancelarPedido(pedido.getId());
                    log.info("Pedido #{} cancelado automaticamente.", pedido.getId());
                } catch (Exception e) {
                    log.error("Erro ao cancelar pedido #{}: {}", pedido.getId(), e.getMessage());
                }
            }
        }
    }
}