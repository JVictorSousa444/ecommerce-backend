package dev.joao.api.modules.catalogo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoriaResponseDTO {
    private Long id; // Este campo é o que o Postman vai mostrar agora
    private String nome;

}