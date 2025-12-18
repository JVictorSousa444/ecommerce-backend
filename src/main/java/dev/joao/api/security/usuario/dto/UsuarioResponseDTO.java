package dev.joao.api.security.usuario.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Set;

@Data
@AllArgsConstructor
public class UsuarioResponseDTO {
    private Integer id;
    private String username;
    private Set<String> roles;
}