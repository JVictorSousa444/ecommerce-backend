package dev.joao.api.modules.vendas.repository;

import dev.joao.api.modules.vendas.model.Pedido;
import dev.joao.api.modules.vendas.model.enums.StatusPedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    List<Pedido> findByUsuarioId(Long usuarioId);
    List<Pedido> findByStatusAndDataCriacaoBefore(StatusPedido status, LocalDateTime dataLimite);

    @Query("SELECT p.status, SUM(p.total), COUNT(p) FROM Pedido p " +
            "WHERE (p.status = 'PAGO' AND p.dataPagamento BETWEEN :inicio AND :fim) " +
            "OR (p.status = 'PENDENTE' AND p.dataCriacao BETWEEN :inicio AND :fim) " +
            "OR (p.status = 'CANCELADO' AND p.dataCriacao BETWEEN :inicio AND :fim) " +
            "GROUP BY p.status")
    List<Object[]> buscarResumoVendasAgrupado(@Param("inicio") LocalDateTime inicio, @Param("fim") LocalDateTime fim);

}
