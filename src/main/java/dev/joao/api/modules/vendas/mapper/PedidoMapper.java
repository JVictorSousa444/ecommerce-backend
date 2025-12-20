package dev.joao.api.modules.vendas.mapper;

import dev.joao.api.modules.vendas.dto.PedidoResponseDTO;
import dev.joao.api.modules.vendas.model.Pedido;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = { ItemMapper.class })
public interface PedidoMapper {

    @Mapping(source = "usuario.username", target = "nomeUsuario")
        // O MapStruct converte o Enum StatusPedido para String automaticamente
    PedidoResponseDTO toResponse(Pedido pedido);
}