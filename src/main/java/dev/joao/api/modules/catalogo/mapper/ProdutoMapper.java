package dev.joao.api.modules.catalogo.mapper;

import dev.joao.api.modules.catalogo.dto.ProdutoResponseDTO;
import dev.joao.api.modules.catalogo.model.Produto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = { CategoriaMapper.class })
public interface ProdutoMapper {

    @Mapping(source = "categoria.nome", target = "nomeCategoria")
    ProdutoResponseDTO toResponse(Produto produto);
}
