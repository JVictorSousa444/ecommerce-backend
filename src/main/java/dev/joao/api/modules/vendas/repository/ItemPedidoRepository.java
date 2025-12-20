package dev.joao.api.modules.vendas.repository;

import dev.joao.api.modules.vendas.model.ItemPedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemPedidoRepository extends JpaRepository<ItemPedido, Long>{
}
