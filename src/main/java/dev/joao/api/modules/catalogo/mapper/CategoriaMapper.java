package dev.joao.api.modules.catalogo.mapper;

import dev.joao.api.modules.catalogo.dto.CategoriaResponseDTO;
import dev.joao.api.modules.catalogo.model.Categoria;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoriaMapper {

    CategoriaResponseDTO toResponse(Categoria categoria);
}
