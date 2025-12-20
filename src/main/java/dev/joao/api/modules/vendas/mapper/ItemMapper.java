package dev.joao.api.modules.vendas.mapper;

import dev.joao.api.modules.vendas.dto.ItemResponseDTO;
import dev.joao.api.modules.vendas.model.ItemPedido;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ItemMapper {

    @Mapping(source = "produto.nome", target = "nomeProduto")
    ItemResponseDTO toResponse(ItemPedido item);
}